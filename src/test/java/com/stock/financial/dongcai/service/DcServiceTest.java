package com.stock.financial.dongcai.service;

import com.stock.financial.StockFinanceApplication;
import com.stock.financial.dto.dc.BalanceSheetDetailDTO;
import com.stock.financial.dto.dc.FinanceAnalysisDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.model.FinanceAnalysis;
import com.stock.financial.utils.FinancialAnalysisExcelUtils;
import com.stock.financial.utils.MimeTypeUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @ClassName: DongcaiServiceTest
 * @description: 测试
 * @author: gary
 * @date: Created in 12:40 2021-01-14
 * @Version: 1.0
 **/
@RunWith(SpringRunner.class)
@SpringBootTest(classes = StockFinanceApplication.class)
public class DcServiceTest {

    /**
     * 核心线程池大小
     */
    public static final int  CORE_POOL_SIZE  = 5;
    /**
     * 最大线程池大小
     */
    public static final int  MAX_POOL_SIZE   = 10;
    /**
     * 阻塞任务队列大小
     */
    public static final int  QUEUE_CAPACITY  = 100;
    /**
     * 空闲线程存活时间
     */
    public static final Long KEEP_ALIVE_TIME = 1L;

    ThreadPoolExecutor executor = new ThreadPoolExecutor(
            CORE_POOL_SIZE,
            MAX_POOL_SIZE,
            KEEP_ALIVE_TIME,
            TimeUnit.SECONDS,
            new ArrayBlockingQueue<>(QUEUE_CAPACITY),
            new ThreadPoolExecutor.CallerRunsPolicy());

    @Resource
    private DcService dcService;

    @Test
    public void test() throws Exception {
        List<StockQuery> queries = init();
        for (StockQuery query : queries) {
            FinanceAnalysis vo   = dcService.findAll(query.getCode());
            File            file = FinancialAnalysisExcelUtils.generateExcel(vo, "FinanceAnalysis.xlsx");
            // 获取文件的扩展名
            String extName = FilenameUtils.getExtension("FinanceAnalysis.xlsx");
            // 获取文件类型
            String contentType = MimeTypeUtils.getMimeType(extName);
            FileUtils.copyFile(file, new File("/Users/gary/Documents/finance/" + query.getName() + ".xlsx"));
            FileUtils.deleteQuietly(file);
            Thread.sleep(3000);
        }

    }

    private List<StockQuery> init() {
        List<StockQuery> list = new ArrayList<>();
        // 新股
        list.add(new StockQuery("SH688265", "南模申购"));
//        list.add(new StockQuery("SZ301189", "奥尼电子"));
//        list.add(new StockQuery("SZ301166", "优宁维"));
//        list.add(new StockQuery("SH688210", "统联申购"));
//        list.add(new StockQuery("SH688206", "概论申购"));
//        list.add(new StockQuery("SH603230", "新华申购"));
//        list.add(new StockQuery("SZ301190", "善水科技"));
//        list.add(new StockQuery("SZ001296", "长江材料"));
//        list.add(new StockQuery("SZ301113", "雅艺科技"));
//        list.add(new StockQuery("SZ301211", "亨迪药业"));
//        list.add(new StockQuery("SH688248", "南网申购"));
//        list.add(new StockQuery("SZ301096", "百城医药"));
//        list.add(new StockQuery("SH688032", "禾迈申购"));
//        list.add(new StockQuery("SH600927", "永安申购"));
//        list.add(new StockQuery("SZ301100", "风光股份"));
//        list.add(new StockQuery("SZ301138", "华研精机"));
//        list.add(new StockQuery("SZ301177", "迪阿股份"));
//        list.add(new StockQuery("SH603071", "物产申购"));
//        list.add(new StockQuery("SZ301101", "明月镜片"));

        // 热点/爆炒

        // 值得跟踪的
        // list.add(new StockQuery("SZ300972", "万辰生物"));
        // list.add(new StockQuery("SZ300983", "尤安设计"));
        // list.add(new StockQuery("SH605086", "龙高股份"));
        // list.add(new StockQuery("SH605089", "味知香"));
        // list.add(new StockQuery("SH603983", "丸美股份"));
        // list.add(new StockQuery("SH688677", "海泰新光"));
        // list.add(new StockQuery("SH688131", "皓元医药"));
        // list.add(new StockQuery("SH603529", "艾玛申购"));
        // list.add(new StockQuery("SZ301007", "德迈士"));
        // list.add(new StockQuery("SZ301006", "迈拓股份"));
        // list.add(new StockQuery("SH688198", "佰仁医疗"));
        // list.add(new StockQuery("SZ300982", "苏文电能"));
        // list.add(new StockQuery("SZ300981", "中红医疗"));
        // list.add(new StockQuery("SZ300978", "东箭科技"));
        // list.add(new StockQuery("SZ300979", "华立集团"));
        // list.add(new StockQuery("SZ300975", "商洛电子"));
        // list.add(new StockQuery("SZ300980", "祥源新材"));
        // list.add(new StockQuery("SZ001202", "炬申股份"));
        // list.add(new StockQuery("SZ001201", "东瑞股份"));
        // list.add(new StockQuery("SH600906", "财达证券"));
        // list.add(new StockQuery("SH605089", "味知香"));
        // list.add(new StockQuery("SH605098", "行动教育"));
        // list.add(new StockQuery("SH605289", "罗曼股份"));
        // list.add(new StockQuery("SH605180", "华生科技"));
        // 好公司
         list.add(new StockQuery("SZ002821", "凯莱英"));
        // list.add(new StockQuery("SZ300529", "健帆生物"));
        // list.add(new StockQuery("SZ300976", "达瑞电子"));
        // list.add(new StockQuery("SZ300973", "立高食品"));
        // list.add(new StockQuery("SZ300980", "祥源新材"));
        // list.add(new StockQuery("SZ300983", "尤安设计"));
        // list.add(new StockQuery("SH605009", "豪悦护理"));
        // list.add(new StockQuery("SH688008", "澜起科技"));
        // list.add(new StockQuery("SH600009", "上海机场"));
        // list.add(new StockQuery("SZ002643", "万润股份"));
        // 极品公司
        // list.add(new StockQuery("SH600519", "茅台"));
        // list.add(new StockQuery("SZ300595", "欧普康视"));
        // list.add(new StockQuery("SH688198", "佰仁医疗"));
        // list.add(new StockQuery("SH688016", "心脉医疗"));
        // list.add(new StockQuery("SZ300347", "泰格医药"));
        // list.add(new StockQuery("SZ300896", "爱美客"));
        return list;
    }

    private FinanceAnalysisDTO initVO() {
        FinanceAnalysisDTO          vo      = new FinanceAnalysisDTO();
        List<BalanceSheetDetailDTO> details = new ArrayList<>();
        BalanceSheetDetailDTO       detail  = new BalanceSheetDetailDTO();
        detail.setMONETARYFUNDS(new BigDecimal(1));
        detail.setACCOUNTS_RECE(new BigDecimal(1));
        detail.setPREPAYMENT(new BigDecimal(1));
        detail.setINVENTORY(new BigDecimal(1));
        detail.setTOTAL_ASSETS(new BigDecimal(1));
        detail.setTOTAL_LIABILITIES(new BigDecimal(1));
        details.add(detail);
        BalanceSheetDetailDTO detail1 = new BalanceSheetDetailDTO();
        detail1.setMONETARYFUNDS(new BigDecimal(2));
        detail1.setACCOUNTS_RECE(new BigDecimal(2));
        detail1.setPREPAYMENT(new BigDecimal(2));
        detail1.setINVENTORY(new BigDecimal(2));
        detail1.setTOTAL_ASSETS(new BigDecimal(2));
        detail1.setTOTAL_LIABILITIES(new BigDecimal(2));
        details.add(detail1);
        vo.setBalanceSheetDetails(details);
        return vo;
    }

    @Test
    public void calculate() {
        BigDecimal a = new BigDecimal(5198);
        BigDecimal b = new BigDecimal(4052);

        System.out.println(a.subtract(b).divide(b, 7, RoundingMode.HALF_UP));
        System.out.println(a.divide(b, 7, RoundingMode.HALF_UP));
    }

}
