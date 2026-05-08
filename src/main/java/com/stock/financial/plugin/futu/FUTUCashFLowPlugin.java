package com.stock.financial.plugin.futu;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.JSONArray;
import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.futu.CashFlowDTO;
import com.stock.financial.dto.futu.DataDTO;
import com.stock.financial.model.news.CashFlowData;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("futuCashFLowPlugin")
public class FUTUCashFLowPlugin extends FUTUPlugin<CashFlowData, CashFlowDTO> {

    public FUTUCashFLowPlugin(final RestTemplate restTemplate){
        super(restTemplate);
    }

    @Override
    public ResponseDTO<List<CashFlowData>> onSubscribe(StockQuery query) {

        String url = "https://www.futunn.com/quote-api/quote-v2/get-reports-data?fetchType=4&code=%s&market=%s&quarter=%s";
        url = String.format(url, query.getCode(), getMarket(query.getCode()), query.getQuarterType().getCode());
        DataDTO<JSONArray> data = httpRequest(url);

        List<CashFlowData> cashFlows = new ArrayList<>();
        JSONArray array = data.getList().getValues();
        while (!CollectionUtils.isEmpty(array)) {
            Long date = null;
            for (int i = 0; i < array.size(); i++) {
                CashFlowData cashFlow = new CashFlowData();
                JSONArray jsonArray = array.getJSONArray(i);
                handleValues(data.getList().getKeys(), jsonArray, cashFlow);
                cashFlows.add(cashFlow);
                date = cashFlow.getEndDate().getRawValue().getMillis();
            }
            data = httpRequest(url, date);
            array = getJsonArray(data);
        }
        return new ResponseDTO<>(cashFlows);
    }

    @Override
    protected ResponseDTO<List<CashFlowData>> getData(StockQuery query) {
        return null;
    }

    @Override
    protected CashFlowData mapToData(CashFlowDTO dto, ResponseDTO<?> responseDTO) {
        return null;
    }
}
