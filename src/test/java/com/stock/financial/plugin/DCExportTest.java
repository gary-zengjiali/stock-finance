package com.stock.financial.plugin;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.alibaba.excel.enums.WriteDirectionEnum;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.fill.FillConfig;
import com.alibaba.excel.write.metadata.fill.FillWrapper;
import com.stock.financial.StockFinanceApplication;
import com.stock.financial.cache.*;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.excel.EasyExcel;
import com.stock.financial.excel.ExcelWriter;
import com.stock.financial.model.enums.PluginType;
import com.stock.financial.model.enums.XQQuarterType;
import com.stock.financial.model.news.KeyIndicatorsData;
import com.stock.financial.subscriber.service.SubscriberService;
import com.stock.financial.test.TestFileUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest(classes = StockFinanceApplication.class)
public class DCExportTest {

    @Resource
    private SubscriberService subscriberService;

    @Test
    public void exportTest() {
        List<StockQuery> queries = init();
        for (StockQuery query : queries) {
            clearCaches(query);
            try {
                subscriberService.onSubscribers(query);
            } catch (Exception e) {
                log.error("on subscribers occurred Exception.query:{}", query, e);
                throw new RuntimeException(e);
            }
            // 每隔2行会合并 把eachColumn 设置成 3 也就是我们数据的长度，所以就第一列会合并。当然其他合并策略也可以自己写
            String templateFileName = TestFileUtil.getPath() + "tmp" + File.separator
                                      + "xlsx/complexFillWithTable.xlsx";
            String fileName = "/Users/gary/Documents/finance/" + query.getName() + "2.xlsx";
            ExcelWriter w = EasyExcel.write(fileName).withTemplate(templateFileName).build();
            try {
                WriteSheet s = EasyExcel.writerSheet().build();
                FillConfig c = FillConfig.builder().direction(WriteDirectionEnum.HORIZONTAL).build();
                // w.fill(new FillWrapper("title", KeyIndicatorsDataCache.getInstance().obtainTitles(query.getCode())), c,
                // s);

                fillKeyIndicator(w, c, s, query);

                w.fill(new FillWrapper("incomeStatement",
                                       IncomeStatementDataCache.getInstance().obtainAnnuals(query.getCode())),
                       c, s);
                w.fill(new FillWrapper("balanceSheet", BalanceSheetDataCache.getInstance().obtainAnnuals(query.getCode())),
                       c, s);
                w.fill(new FillWrapper("cashFlow", CashFlowDataCache.getInstance().obtainAnnuals(query.getCode())), c, s);
                w.fill(new FillWrapper("q1", QuarterIncomeStatementDataCache.getInstance().obtainQ1s(query.getCode())), c,
                       s);
                w.fill(new FillWrapper("interim",
                                       QuarterIncomeStatementDataCache.getInstance().obtainInterims(query.getCode())),
                       c, s);
                w.fill(new FillWrapper("thirdQuarter",
                                       QuarterIncomeStatementDataCache.getInstance().obtainThirdQuarterlies(query.getCode())),
                       c, s);
                w.fill(new FillWrapper("annual",
                                       QuarterIncomeStatementDataCache.getInstance().obtainAnnuals(query.getCode())),
                       c, s);
            } finally {
                w.finish();
            }
        }
    }

    private void clearCaches(StockQuery query) {
        String code = query.getCode();
        KeyIndicatorsDataCache.getInstance().clear(code);
        IncomeStatementDataCache.getInstance().clear(code);
        BalanceSheetDataCache.getInstance().clear(code);
        CashFlowDataCache.getInstance().clear(code);
        QuarterIncomeStatementDataCache.getInstance().clear(code);
    }

    private void fillKeyIndicator(ExcelWriter writer, FillConfig config, WriteSheet sheet, StockQuery query) {
        KeyIndicatorsDataCache cache = KeyIndicatorsDataCache.getInstance();
        List<KeyIndicatorsData> keyIndicatorsDataList = cache.obtainAnnuals(query.getCode());
        // KeyIndicatorsData data = keyIndicatorsDataList.get(0);
        // KeyIndicatorsData nextQuarter = cache.obtainNextQuarter(query.getCode(), data.getEndDate().getNextQuarter());
        // writer.fill(new FillWrapper("keyIndicatorQ1", Collections.singleton(nextQuarter)), config, sheet);
        writer.fill(new FillWrapper("keyIndicator", keyIndicatorsDataList), config, sheet);
    }

    private List<StockQuery> init() {
        List<StockQuery> list = new ArrayList<>();
//         list.add(new StockQuery("600808", "马钢股份", XQQuarterType.ALL, PluginType.DC));
//         list.add(new StockQuery("300590", "移为通信", XQQuarterType.ALL, PluginType.DC));
        // list.add(new StockQuery("300782", "卓胜微", XQQuarterType.ALL, PluginType.XQ));
        // 新股

        // list.add(new StockQuery("603885", "吉祥航空", FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300601", "康泰生物", FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("301183", "东田微", FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("000661", "长春高新", FUTUQuarterType, PluginType.XQ));

        // 热点/爆炒

        // 值得跟踪的
        // list.add(new StockQuery("301080", "百普赛斯1", FUTUQuarterType.ALL, PluginType.XQ));
        // list.add(new StockQuery("301206", "三元生物", FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300972", "万辰生物" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("605086", "龙高股份" , FUTUQuarterType, PluginType.XQ));
//        list.add(new StockQuery("603983", "丸美股份", XQQuarterType.ALL, PluginType.DC));
//        list.add(new StockQuery("603605", "珀莱雅", XQQuarterType.ALL, PluginType.DC));
        // list.add(new StockQuery("688677", "海泰新光" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("688131", "皓元医药" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("603529", "艾玛申购" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("301007", "德迈士" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("301006", "迈拓股份" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300982", "苏文电能" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300981", "中红医疗" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300978", "东箭科技" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300979", "华立集团" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300975", "商洛电子" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300980", "祥源新材" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("001202", "炬申股份" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("001201", "东瑞股份" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("600906", "财达证券" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("605089", "味知香" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("605098", "行动教育" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("605289", "罗曼股份" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("605180", "华生科技" , FUTUQuarterType, PluginType.XQ));
        // 好公司
        // list.add(new StockQuery("002821", "凯莱英", FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300529", "健帆生物", FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300976", "达瑞电子" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300973", "立高食品" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300980", "祥源新材" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300983", "尤安设计" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("688008", "澜起科技", FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("600009", "上海机场", FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("002643", "万润股份", FUTUQuarterType, PluginType.XQ));
        // 极品公司
//         list.add(new StockQuery("600036", "招商银行" , XQQuarterType.ALL, PluginType.DC));
         list.add(new StockQuery("600519", "茅台" , XQQuarterType.ALL, PluginType.DC));
        // list.add(new StockQuery("300595", "欧普康视" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("688198", "佰仁医疗", FUTUQuarterType.ALL, PluginType.XQ));
//        list.add(new StockQuery("688016", "心脉医疗", XQQuarterType.ALL, PluginType.DC));
        // list.add(new StockQuery("300347", "泰格医药" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("300896", "爱美客" , FUTUQuarterType, PluginType.XQ));
        // list.add(new StockQuery("603288", "海天味业" , FUTUQuarterType, PluginType.XQ));
        return list;
    }
}
