package com.stock.financial.plugin.xq;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.TypeReference;
import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.futu.CashFlowDTO;
import com.stock.financial.dto.xq.XQCashFlowDTO;
import com.stock.financial.dto.xq.XQResponseDTO;
import com.stock.financial.plugin.BasePlugin;
import com.stock.financial.transfer.CashFlowDataTransfer;
import com.stock.financial.utils.FastJsonUtils;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("xqCashFlowPlugin")
public class XqCashFlowPlugin extends XQPlugin<CashFlowDTO, XQCashFlowDTO> {

    public XqCashFlowPlugin(final RestTemplate restTemplate){
        super(restTemplate);
    }

    @Override
    protected CashFlowDTO mapToData(XQCashFlowDTO dto, ResponseDTO<?> responseDTO) {
        return CashFlowDataTransfer.INSTANCE.mapToData(dto);
    }

    @Override
    protected String getURI(StockQuery query) {
        String code = getMarket(query.getCode()) + query.getCode();
        String url = "https://stock.xueqiu.com/v5/stock/finance/cn/cash_flow.json?symbol=%s&type=%s&is_detail=true&count=5&timestamp=";
        return String.format(url, code, query.getQuarterType().getCode(), "");
    }

    @Override
    protected List<XQCashFlowDTO> convert(String jsonStr) {
        XQResponseDTO<XQCashFlowDTO> response = FastJsonUtils.convertJSONString2Object(jsonStr, getTypeReference());
        return response.getData().getList();
    }

    protected TypeReference<XQResponseDTO<XQCashFlowDTO>> getTypeReference() {
        return new TypeReference<XQResponseDTO<XQCashFlowDTO>>() {
        };
    }

}
