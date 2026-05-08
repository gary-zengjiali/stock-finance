package com.stock.financial.plugin.futu;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.JSONArray;
import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.futu.DataDTO;
import com.stock.financial.dto.futu.KeyIndicators;
import com.stock.financial.model.news.KeyIndicatorsData;
import com.stock.financial.model.news.Title;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("futuKeyIndicatorPlugin")
public class FUTUKeyIndicatorPlugin extends FUTUPlugin<KeyIndicatorsData, KeyIndicators> {

    public FUTUKeyIndicatorPlugin(final RestTemplate restTemplate){
        super(restTemplate);
    }

    @Override
    public ResponseDTO<List<KeyIndicatorsData>> onSubscribe(StockQuery query) {
        String url = "https://www.futunn.com/quote-api/quote-v2/get-reports-data?fetchType=1&code=%s&market=%s&quarter=%s";
        url = String.format(url, query.getCode(), getMarket(query.getCode()), query.getQuarterType().getCode());

        ResponseDTO<List<KeyIndicatorsData>> responseDTO = new ResponseDTO<>();
        DataDTO<JSONArray> data = httpRequest(url);

        List<KeyIndicatorsData> indicatores = new ArrayList<>();
        JSONArray values = data.getList().getValues();
        while (!CollectionUtils.isEmpty(values)) {
            Long date = null;
            for (int i = 0; i < values.size(); i++) {
                KeyIndicatorsData indicators = new KeyIndicatorsData();
                JSONArray jsonArray = values.getJSONArray(i);
                handleValues(data.getList().getKeys(), jsonArray, indicators);
                indicatores.add(indicators);
                date = indicators.getEndDate().getRawValue().getMillis();
            }
            setTitles(responseDTO, data.getList().getTitle());
            data = httpRequest(url, date);
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            values = getJsonArray(data);
        }
        responseDTO.setData(indicatores);
        return responseDTO;
    }

    @Override
    protected ResponseDTO<List<KeyIndicatorsData>> getData(StockQuery query) {
        return null;
    }

    @Override
    protected KeyIndicatorsData mapToData(KeyIndicators dto, ResponseDTO<?> responseDTO) {
        return null;
    }

    private <T> void setTitles(ResponseDTO<T> responseDTO, String[] titles) {
        if (titles == null) {
            return;
        }
        for (String title : titles) {
            responseDTO.getTitles().add(new Title(title));
        }
    }
}
