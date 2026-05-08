package com.stock.financial.plugin.xq;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.TypeReference;
import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.futu.IncomeStatementDTO;
import com.stock.financial.dto.xq.XQIncomeStatementDTO;
import com.stock.financial.dto.xq.XQResponseDTO;
import com.stock.financial.plugin.BasePlugin;
import com.stock.financial.transfer.IncomeStatementDataTransfer;
import com.stock.financial.utils.FastJsonUtils;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("xqIncomeStatementPlugin")
public class XQIncomeStatementPlugin extends XQPlugin<IncomeStatementDTO, XQIncomeStatementDTO> {

    public XQIncomeStatementPlugin(final RestTemplate restTemplate){
        super(restTemplate);
    }

    @Override
    protected IncomeStatementDTO mapToData(XQIncomeStatementDTO dto, ResponseDTO<?> responseDTO) {
        return IncomeStatementDataTransfer.INSTANCE.mapToData(dto);
    }

    @Override
    protected String getURI(StockQuery query) {
        String code = getMarket(query.getCode()) + query.getCode();
        String url = "https://stock.xueqiu.com/v5/stock/finance/cn/income.json?symbol=%s&type=%s&is_detail=true&count=5&timestamp=";
        return String.format(url, code, query.getQuarterType().getCode(), "");
    }

    @Override
    protected List<XQIncomeStatementDTO> convert(String jsonStr) {
        XQResponseDTO<XQIncomeStatementDTO> response = FastJsonUtils.convertJSONString2Object(jsonStr,
                                                                                              getTypeReference());
        return response.getData().getList();
    }

    protected TypeReference<XQResponseDTO<XQIncomeStatementDTO>> getTypeReference() {
        return new TypeReference<XQResponseDTO<XQIncomeStatementDTO>>() {
        };
    }

}
