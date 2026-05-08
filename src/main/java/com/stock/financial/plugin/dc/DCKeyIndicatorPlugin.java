package com.stock.financial.plugin.dc;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.stock.financial.cache.BalanceSheetDataCache;
import com.stock.financial.cache.IncomeStatementDataCache;
import com.stock.financial.cache.KeyIndicatorsDataCache;
import com.stock.financial.core.chain.CalculateContext;
import com.stock.financial.dongcai.service.DcService;
import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.dto.dc.KeyIndicatorsDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.handler.DefaultCalculatePluginChain;
import com.stock.financial.model.enums.KeyIndicatorType;
import com.stock.financial.model.news.BalanceSheetData;
import com.stock.financial.model.news.IncomeStatementData;
import com.stock.financial.model.news.KeyIndicatorsData;
import com.stock.financial.model.news.Title;
import com.stock.financial.plugin.BasePlugin;
import com.stock.financial.transfer.KeyIndicatorsDataTransfer;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("dcKeyIndicatorsPlugin")
public class DCKeyIndicatorPlugin extends BasePlugin<KeyIndicatorsData, KeyIndicatorsDTO> {

    /**
     * 核心线程池大小
     */
    public static final int                   CORE_POOL_SIZE  = 5;
    /**
     * 最大线程池大小
     */
    public static final int                   MAX_POOL_SIZE   = 10;
    /**
     * 阻塞任务队列大小
     */
    public static final int                   QUEUE_CAPACITY  = 100;
    /**
     * 空闲线程存活时间
     */
    public static final Long                  KEEP_ALIVE_TIME = 1L;

    ThreadPoolExecutor                        executor        = new ThreadPoolExecutor(CORE_POOL_SIZE, MAX_POOL_SIZE,
                                                                                       KEEP_ALIVE_TIME,
                                                                                       TimeUnit.SECONDS,
                                                                                       new ArrayBlockingQueue<>(QUEUE_CAPACITY),
                                                                                       new ThreadPoolExecutor.CallerRunsPolicy());

    private final DefaultCalculatePluginChain calculatePluginChain;

    private final DcService                   dcService;

    @Override
    protected KeyIndicatorsData mapToData(KeyIndicatorsDTO dto, ResponseDTO<?> responseDTO) {
        responseDTO.getTitles().add(new Title(dto.getREPORT_DATE_NAME()));
        return KeyIndicatorsDataTransfer.INSTANCE.mapToData(dto);
    }

    @Override
    protected ResponseDTO<List<KeyIndicatorsData>> getData(StockQuery query) {
        ResponseDTO<List<KeyIndicatorsData>> responseDTO = new ResponseDTO<>();
        List<KeyIndicatorsData> all = new ArrayList<>();
        List<Future<?>> tasks = new ArrayList<>();
        String mt = getMarket(query.getCode());
        List<KeyIndicatorsDTO> list = dcService.findKeyIndicators(mt + query.getCode(), KeyIndicatorType.ANNUAL);
        for (KeyIndicatorsDTO v : list) {
            KeyIndicatorsData data = mapToData(v, responseDTO);
            String cacheKey = data.getEndDate().getDate();
            IncomeStatementData i = IncomeStatementDataCache.getInstance().obtain(query.getCode(), cacheKey);

            all.add(data);
            KeyIndicatorsDataCache.getInstance().cacheData(data);

            BalanceSheetData b = BalanceSheetDataCache.getInstance().obtain(query.getCode(), cacheKey);
            if (i != null && b != null) {
                tasks.add(executor.submit(() -> calculatePluginChain.execute(new CalculateContext(i, b))));
            }
        }
        waitForTasks(tasks);
        responseDTO.setData(all);
        postProcessList(query, responseDTO);
        return responseDTO;
    }

    private void waitForTasks(List<Future<?>> tasks) {
        for (Future<?> task : tasks) {
            try {
                task.get();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Interrupted while calculating key indicators", e);
            } catch (ExecutionException e) {
                throw new IllegalStateException("Failed to calculate key indicators", e);
            }
        }
    }

    /**
     * 整批数据后处理，默认空实现
     */
    protected void postProcessList(StockQuery query, ResponseDTO<List<KeyIndicatorsData>> responseDTO) {
        // 计算营业净利率增长：(当前 - 上期) / 上期
        calcGrowthRate(query);
    }

    /**
     * 计算营业净利率增长：(当前 - 上期) / 上期
     */
    public static void calcGrowthRate(StockQuery stockQuery) {
        Map<String, KeyIndicatorsData> map = KeyIndicatorsDataCache.getInstance().obtainData(stockQuery.getCode());
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, KeyIndicatorsData> entry : map.entrySet()) {
            KeyIndicatorsData value = entry.getValue();
            calcGrowthRate(value);
        }
    }

    /**
     * 计算营业净利率增长：(当前 - 上期) / 上期
     */
    public static void calcGrowthRate(KeyIndicatorsData current) {
        KeyIndicatorsData last = KeyIndicatorsDataCache.getInstance().obtainData(current.getCode(),
                                                                                 current.getDataKey().getLastDate());
        if (last == null) {
            return;
        }
        if (current.getNetProfitRatio() == null || last.getNetProfitRatio() == null) {
            return;
        }

        BigDecimal lastValue = last.getNetProfitRatio().getRawValue();
        BigDecimal currentValue = current.getNetProfitRatio().getRawValue();
        if (lastValue == null || currentValue == null) {
            return;
        }

        if (lastValue.compareTo(BigDecimal.ZERO) == 0) {
            return;
        }

        BigDecimal growth = currentValue.subtract(lastValue).divide(lastValue, 4, RoundingMode.HALF_UP);

        current.setNetProfitRatio(BigDecimalValue.ofAmount(currentValue, growth));

    }

    protected DCKeyIndicatorPlugin(RestTemplate restTemplate, DefaultCalculatePluginChain calculatePluginChain,
                                   DcService dcService){
        super(restTemplate);
        this.calculatePluginChain = calculatePluginChain;
        this.dcService = dcService;
    }
}
