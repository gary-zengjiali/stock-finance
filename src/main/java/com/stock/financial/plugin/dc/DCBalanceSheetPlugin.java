package com.stock.financial.plugin.dc;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.stock.financial.cache.BalanceSheetDataCache;
import com.stock.financial.dongcai.service.DcService;
import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.dto.dc.BalanceSheetDetailDTO;
import com.stock.financial.dto.dc.DateDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.model.enums.DateReportType;
import com.stock.financial.model.enums.ReportDateType;
import com.stock.financial.model.enums.ReportType;
import com.stock.financial.model.news.BalanceSheetData;
import com.stock.financial.plugin.BasePlugin;
import com.stock.financial.transfer.BalanceSheetDataTransfer;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("dcBalanceSheetPlugin")
public class DCBalanceSheetPlugin extends BasePlugin<BalanceSheetData, BalanceSheetDetailDTO> {

    private final DcService dcService;

    @Override
    protected ResponseDTO<List<BalanceSheetData>> getData(StockQuery query) {
        ResponseDTO<List<BalanceSheetData>> responseDTO = new ResponseDTO<>();
        List<BalanceSheetData> all = new ArrayList<>();
        // 按年度
        String code = getMarket(query.getCode()) + query.getCode();
        DateDTO annualDate = dcService.getDates(DateReportType.ANNUAL, code);
        List<BalanceSheetDetailDTO> list = dcService.findZcfz(annualDate, ReportDateType.ANNUAL, ReportType.DEFAULT,
                                                              code);
        for (BalanceSheetDetailDTO v : list) {
            BalanceSheetData data = mapToData(v, responseDTO);
            all.add(data);
            BalanceSheetDataCache.getInstance().cacheData(data);
        }
        responseDTO.setData(all);
        return responseDTO;
    }

    @Override
    protected BalanceSheetData mapToData(BalanceSheetDetailDTO dto, ResponseDTO<?> responseDTO) {
        return BalanceSheetDataTransfer.INSTANCE.mapToData(dto);
    }

    public DCBalanceSheetPlugin(DcService dcService, RestTemplate restTemplate){
        super(restTemplate);
        this.dcService = dcService;
    }
}
