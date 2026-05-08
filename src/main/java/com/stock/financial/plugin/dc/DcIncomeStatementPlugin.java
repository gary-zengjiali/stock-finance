package com.stock.financial.plugin.dc;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.stock.financial.cache.IncomeStatementDataCache;
import com.stock.financial.cache.QuarterIncomeStatementDataCache;
import com.stock.financial.dongcai.service.DcHttpClientService;
import com.stock.financial.dongcai.service.DcService;
import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.dto.dc.OperateProfitDetailDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.model.enums.IncomeQueryType;
import com.stock.financial.model.news.IncomeStatementData;
import com.stock.financial.plugin.BasePlugin;
import com.stock.financial.transfer.IncomeStatementDataTransfer;

@Service("dcIncomeStatementPlugin")
public class DcIncomeStatementPlugin extends BasePlugin<IncomeStatementData, OperateProfitDetailDTO> {

    private final DcService           dcService;

    private final DcHttpClientService clientService;

    @Override
    protected ResponseDTO<List<IncomeStatementData>> getData(StockQuery query) {
        ResponseDTO<List<IncomeStatementData>> responseDTO = new ResponseDTO<>();
        List<IncomeStatementData> all = new ArrayList<>();
        String mt = getMarket(query.getCode());
        List<OperateProfitDetailDTO> list = clientService.findLrReport(getCode(query.getCode()),
                                                                       IncomeQueryType.REPORT);
        for (OperateProfitDetailDTO v : list) {
            IncomeStatementData data = mapToData(v, responseDTO);
            all.add(data);
            IncomeStatementDataCache.getInstance().cacheData(data);
        }
        responseDTO.setData(all);
        calculateQoQ(query);
        return responseDTO;
    }

    /**
     * 整批数据后处理，默认空实现
     */
    protected void calculateQoQ(StockQuery query) {
        String mt = getMarket(query.getCode());
        List<OperateProfitDetailDTO> list = clientService.findLrReport(getCode(query.getCode()),
                                                                       IncomeQueryType.SINGLE_QUARTER);
        for (OperateProfitDetailDTO dto : list) {
            IncomeStatementData data = IncomeStatementDataTransfer.INSTANCE.mapToData(dto);
            // calculate poa
            calculatePoa(data);
            QuarterIncomeStatementDataCache.getInstance().cacheQuarter(data);
        }
    }

    @Override
    protected IncomeStatementData mapToData(OperateProfitDetailDTO dto, ResponseDTO<?> responseDTO) {
        return IncomeStatementDataTransfer.INSTANCE.mapToData(dto);
    }

    private void calculatePoa(IncomeStatementData source) {
        IncomeStatementData annualData = getAnnualData(source);
        if (annualData == null) {
            return;
        }
        BigDecimalValue currentValue = source.getTotalOperatingRevenue();
        BigDecimalValue annualValue = annualData.getTotalOperatingRevenue();
        // 总收入占比年度计算
        BigDecimal amount = BigDecimal.ZERO;
        if (currentValue.getRawValue() != null) {
            if (annualValue.getRawValue() != null) {
                amount = safeDivide(currentValue.getRawValue(), annualValue.getRawValue());
            }
        }
        source.setTotalOperatingRevenuePoa(BigDecimalValue.ofPercentRatioRounded(amount));

        // 净收入占比年度计算
        BigDecimal netProfit = source.getNetProfit().getRawValue();
        if (netProfit == null) {
            netProfit = source.getNPParentCompanyOwners().getRawValue();
        }

        BigDecimal annualNetProfit = annualData.getNetProfit().getRawValue();
        if (annualNetProfit == null) {
            annualNetProfit = annualData.getNPParentCompanyOwners().getRawValue();
        }

        amount = safeDivide(netProfit, annualNetProfit);
        source.setNetProfitPoa(BigDecimalValue.ofPercentRatioRounded(amount));
    }

    private BigDecimal safeDivide(BigDecimal numerator, BigDecimal denominator) {
        if (numerator == null || denominator == null || BigDecimal.ZERO.compareTo(denominator) == 0) {
            return null;
        }
        return numerator.divide(denominator, 7, RoundingMode.HALF_DOWN);
    }

    /**
     * get annual data
     *
     * @param source the source
     * @return incomeStatement
     */
    private IncomeStatementData getAnnualData(IncomeStatementData source) {
        DateTime dateTime = source.getEndDate().getRawValue();
        LocalDate localDate = dateTime.toLocalDate().monthOfYear().withMaximumValue().dayOfMonth().withMaximumValue();
        // 先取当前最后一个季度，如果存在就往前推直到获取
        Map<String, IncomeStatementData> map = IncomeStatementDataCache.getInstance().obtainMap(source.getCode());
        if (map == null) {
            return null;
        }
        IncomeStatementData incomeStatement = map.get(localDate.toString("yyyyMMdd"));
        if (incomeStatement != null) {
            return incomeStatement;
        }
        // 统计2-3年度或者季度的增长速度
        int count = 3;
        for (int i = 1; i <= count; i++) {
            // 新增三个季度：20191231、20190930、20190630
            String key = localDate.plusMonths((1 + 2) * i * -1).toString("yyyyMMdd");
            incomeStatement = map.get(key);
            if (incomeStatement != null) {
                break;
            }
        }
        return incomeStatement;
    }

    protected DcIncomeStatementPlugin(RestTemplate restTemplate, DcService dcService,
                                      DcHttpClientService clientService){
        super(restTemplate);
        this.dcService = dcService;
        this.clientService = clientService;
    }

}
