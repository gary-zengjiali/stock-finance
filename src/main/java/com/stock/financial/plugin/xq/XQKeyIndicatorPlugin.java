package com.stock.financial.plugin.xq;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.TypeReference;
import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.futu.KeyIndicators;
import com.stock.financial.dto.xq.XQKeyIndicatorsDTO;
import com.stock.financial.dto.xq.XQResponseDTO;
import com.stock.financial.model.news.Title;
import com.stock.financial.transfer.KeyIndicatorsDataTransfer;
import com.stock.financial.utils.FastJsonUtils;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("xqKeyIndicatorPlugin")
public class XQKeyIndicatorPlugin extends XQPlugin<KeyIndicators, XQKeyIndicatorsDTO> {

    public XQKeyIndicatorPlugin(final RestTemplate restTemplate){
        super(restTemplate);
    }

    @Override
    protected String getURI(StockQuery query) {
        String code = getMarket(query.getCode()) + query.getCode();
        String url = "https://stock.xueqiu.com/v5/stock/finance/cn/indicator.json?symbol=%s&type=%s&is_detail=true&count=5&timestamp=";
        return String.format(url, code, query.getQuarterType().getCode(), "");
    }

    @Override
    protected List<XQKeyIndicatorsDTO> convert(String jsonStr) {
        XQResponseDTO<XQKeyIndicatorsDTO> response = FastJsonUtils.convertJSONString2Object(jsonStr,
                                                                                            getTypeReference());
        return response.getData().getList();
    }

    protected TypeReference<XQResponseDTO<XQKeyIndicatorsDTO>> getTypeReference() {
        return new TypeReference<XQResponseDTO<XQKeyIndicatorsDTO>>() {
        };
    }

    /**
     * map to data
     * 
     * @param dto the xq Key indicators dto
     * @param responseDTO the response dto
     * @return KeyIndicatorsDTO
     */
    @Override
    public KeyIndicators mapToData(XQKeyIndicatorsDTO dto, ResponseDTO<?> responseDTO) {
        responseDTO.getTitles().add(new Title(dto.getReportName()));
        return KeyIndicatorsDataTransfer.INSTANCE.mapToData(dto);
    }

}
