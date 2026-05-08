package com.stock.financial.plugin.xq;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.TypeReference;
import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.futu.BalanceSheetDTO;
import com.stock.financial.dto.xq.XQBalanceSheetDTO;
import com.stock.financial.dto.xq.XQResponseDTO;
import com.stock.financial.transfer.BalanceSheetDataTransfer;
import com.stock.financial.utils.FastJsonUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * @ClassName: xueQiu balance sheet
 * @description: from Xue Qiu balance sheet
 * @author: gary
 * @date: Created in 2024/10/15
 * @Version: 1.0
 **/
@Slf4j
@Service("xqBalanceSheetPlugin")
public class XQBalanceSheetPlugin extends XQPlugin<BalanceSheetDTO, XQBalanceSheetDTO> {

    public XQBalanceSheetPlugin(final RestTemplate restTemplate){
        super(restTemplate);
    }

    @Override
    protected BalanceSheetDTO mapToData(XQBalanceSheetDTO dto, ResponseDTO<?> responseDTO) {
        return BalanceSheetDataTransfer.INSTANCE.mapToData(dto);
    }

    @Override
    protected String getURI(StockQuery query) {
        String code = getMarket(query.getCode()) + query.getCode();
        String url = "https://stock.xueqiu.com/v5/stock/finance/cn/balance.json?symbol=%s&type=%s&is_detail=true&count=5&timestamp=";
        return String.format(url, code, query.getQuarterType().getCode(), "");
    }

    @Override
    protected List<XQBalanceSheetDTO> convert(String jsonStr) {
        XQResponseDTO<XQBalanceSheetDTO> response = FastJsonUtils.convertJSONString2Object(jsonStr, getTypeReference());
        return response.getData().getList();
    }

    protected TypeReference<XQResponseDTO<XQBalanceSheetDTO>> getTypeReference() {
        return new TypeReference<XQResponseDTO<XQBalanceSheetDTO>>() {
        };
    }

}
