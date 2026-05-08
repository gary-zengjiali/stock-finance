package com.stock.financial.plugin;

import java.io.File;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.client.RestTemplate;

import com.alibaba.excel.enums.WriteDirectionEnum;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.fill.FillConfig;
import com.alibaba.excel.write.metadata.fill.FillWrapper;
import com.stock.financial.StockFinanceApplication;
import com.stock.financial.excel.EasyExcel;
import com.stock.financial.excel.ExcelWriter;
import com.stock.financial.subscriber.service.SubscriberService;
import com.stock.financial.test.TestFileUtil;
import com.stock.financial.utils.FastJsonUtils;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest(classes = StockFinanceApplication.class)
public class ExportTest1 {

    @Resource
    private SubscriberService subscriberService;

    @Resource
    protected RestTemplate    restTemplate;

    @Test
    public void exportTest() {
        String url = "http://192.168.100.108:8888/service/StockQryServlet";
        ResponseEntity<String> responseEntity = restTemplate.exchange(url, HttpMethod.POST, headers(), String.class);
        MATResult result = FastJsonUtils.convertJSONString2Object(responseEntity.getBody(), MATResult.class);

        // 每隔2行会合并 把eachColumn 设置成 3 也就是我们数据的长度，所以就第一列会合并。当然其他合并策略也可以自己写
        String templateFileName = TestFileUtil.getPath() + "tmp" + File.separator + "xlsx/t.xlsx";
        String fileName = "/Users/gary/Documents/finance/t.xlsx";
        ExcelWriter w = EasyExcel.write(fileName).withTemplate(templateFileName).build();
        WriteSheet s = EasyExcel.writerSheet().build();
        FillConfig c = FillConfig.builder().direction(WriteDirectionEnum.VERTICAL).build();
        // w.fill(new FillWrapper("title", KeyIndicatorsDataCache.getInstance().obtainTitles(query.getCode())), c,
        // s);

        w.fill(new FillWrapper("mat", result.getData()), c, s);
        w.finish();
    }

    protected HttpEntity<String> headers() {
        HttpHeaders headers = new HttpHeaders();
        headers.add("user-agent",
                    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/54.0.2840.99 Safari/537.36");
        headers.add(HttpHeaders.COOKIE,
                    "cipher_device_id=1631767140798722; FUTU_TOOL_STAT_UNIQUE_ID=16317794907678139; UM_distinctid=17beda30d785dd-09532a0048bd2-113f6757-13c680-17beda30d7991f; device_id=1631767140798722; _gcl_au=1.1.1902586608.1639226693; _ga=GA1.2.929162528.1631767506; _uetvid=234935905a8011ec8468e1b0cb36f37d; uid=7229510; _ga_EJJJZFNPTW=GS1.1.1639226692.2.1.1639226757.0; _ga_K1RSSMGBHL=GS1.1.1639226693.1.1.1639226757.0; channel=d52d52de0104b228; subchannel=53e4064741fc7c2f; CNZZDATA1256186977=1045635897-1631778175-https%253A%252F%252Fwww.baidu.com%252F%7C1639224623; locale=zh-cn; quote-csrf=iwigqdOUkLQLcH1cARYx+52TiKw=; futunn_lang=zh-CN;");
        headers.add("futu-x-csrf-token", "w12ATKiXCIpcfSNv93xI7w==-5Ij8fzlIjuOgehpdf7/gBNxq7zA=");

        String json = "{\"page\":1,\"pagesize\":50000,\"mode\":\"IC\",\"period\":\"2023-08\",\"pk_org\":\"A001,A002,A003,A004,A005,A006,A007\"}";
        FastJsonUtils.convertJSONString2Object(json, Map.class);
        return new HttpEntity<>("{\"page\":1,\"pagesize\":50000,\"mode\":\"IA\",\"period\":\"2023-08\",\"pk_org\":\"A001,A002,A003,A004,A005,A006,A007\"}",
                                headers);
    }

    @Getter
    @Setter
    public static class MATVO {

        private String pk_measdoc;
        private String pagecount;
        private String name;
        private String pk_marbasclass;
        private String nnum;
        private String code;
    }

    @Getter
    @Setter
    public static class MATResult {

        private String      code;

        private List<MATVO> data;
    }
}
