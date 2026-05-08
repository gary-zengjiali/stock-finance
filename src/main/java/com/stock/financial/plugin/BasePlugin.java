package com.stock.financial.plugin;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.client.RestTemplate;

import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.BaseDTO;

public abstract class BasePlugin<K, V extends BaseDTO> implements Plugin<K> {

    protected final Logger       log = LoggerFactory.getLogger(getClass());

    protected final RestTemplate restTemplate;

    @Override
    public ResponseDTO<List<K>> onSubscribe(StockQuery query) {
        ResponseDTO<List<K>> data = getData(query);
        postProcessList(query, data);
        return data;
    }

    protected abstract ResponseDTO<List<K>> getData(StockQuery query);

    /**
     * 整批数据后处理，默认空实现
     */
    protected void postProcessList(StockQuery query, ResponseDTO<List<K>> responseDTO) {
        // default do nothing
    }

    /**
     * map to data
     *
     * @param dto the xq Key dto
     * @param responseDTO the response dto
     * @return KeyIndicatorsDTO
     */
    protected abstract K mapToData(V dto, ResponseDTO<?> responseDTO);

    protected BasePlugin(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    /**
     * get market
     *
     * @param code stock code
     * @return market
     */
    protected String getMarket(String code) {
        if (code.startsWith("6")) {
            return "SH";
        }
        return "SZ";
    }

    protected String getCode(String code) {
        if (code.startsWith("6")) {
            return code + ".SH";
        }
        return code + ".SZ";
    }

}
