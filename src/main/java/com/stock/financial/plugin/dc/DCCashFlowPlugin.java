package com.stock.financial.plugin.dc;

import java.util.ArrayList;
import java.util.List;

import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.stock.financial.cache.CashFlowDataCache;
import com.stock.financial.dongcai.service.DcService;
import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.dto.dc.CashFlowDetailDTO;
import com.stock.financial.dto.dc.DateDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.dto.futu.CashFlowDTO;
import com.stock.financial.dto.futu.DateTimeValue;
import com.stock.financial.dto.futu.LongValue;
import com.stock.financial.model.enums.DateReportType;
import com.stock.financial.model.enums.ReportDateType;
import com.stock.financial.model.enums.ReportType;
import com.stock.financial.model.news.CashFlowData;
import com.stock.financial.plugin.BasePlugin;
import com.stock.financial.transfer.CashFlowDataTransfer;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("dcCashFlowPlugin")
public class DCCashFlowPlugin extends BasePlugin<CashFlowData, CashFlowDetailDTO> {

    private final DcService dcService;

    @Override
    protected ResponseDTO<List<CashFlowData>> getData(StockQuery query) {
        ResponseDTO<List<CashFlowData>> responseDTO = new ResponseDTO<>();
        List<CashFlowData> all = new ArrayList<>();
        // 按年度
        String code = getMarket(query.getCode()) + query.getCode();
        DateDTO annualDate = dcService.getDates(DateReportType.ANNUAL, code);
        List<CashFlowDetailDTO> list = dcService.findXjll(annualDate, ReportDateType.ANNUAL, ReportType.DEFAULT, code);
        for (CashFlowDetailDTO v : list) {
            CashFlowData data = mapToData(v, responseDTO);
            all.add(data);
            CashFlowDataCache.getInstance().cacheData(data);
        }
        responseDTO.setData(all);
        return responseDTO;
    }

    @Override
    protected CashFlowData mapToData(CashFlowDetailDTO dto, ResponseDTO<?> responseDTO) {
        return CashFlowDataTransfer.INSTANCE.mapToData(dto);
    }

    private void copyProperties(CashFlowDTO target, CashFlowDetailDTO source) {
        // target.setAAdjustmentItems(null);
        DateTimeFormatter df = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss");
        DateTime dateTime = new DateTime(df.parseDateTime(source.getREPORT_DATE()));
        target.setEndDate(new LongValue(new DateTimeValue(dateTime).getRawValue().getMillis()));
        // 销售商品收到现金
        target.setGoodsSaleServiceRenderCash(BigDecimalValue.ofAmountWithPercentDirect(source.getSALES_SERVICES(),
                                                                                       source.getSALES_SERVICES_YOY()));
        // 经营活动现金流入
        target.setSubtotalOperateCashInflow(BigDecimalValue.ofAmountWithPercentDirect(source.getTOTAL_OPERATE_INFLOW(),
                                                                                      source.getTOTAL_OPERATE_INFLOW_YOY()));
        // 经营活动现金流出
        target.setSubtotalOperateCashOutflow(BigDecimalValue.ofAmountWithPercentDirect(source.getTOTAL_OPERATE_OUTFLOW(),
                                                                                       source.getTOTAL_OPERATE_OUTFLOW_YOY()));
        // 经营活动净现金
        target.setNetOperateCashFlow(BigDecimalValue.ofAmountWithPercentDirect(source.getNETCASH_OPERATE(),
                                                                               source.getNETCASH_OPERATE_YOY()));
    }

    public DCCashFlowPlugin(DcService dcService, RestTemplate restTemplate){
        super(restTemplate);
        this.dcService = dcService;
    }

}
