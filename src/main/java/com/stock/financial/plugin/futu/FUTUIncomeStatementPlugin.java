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
import com.stock.financial.dto.futu.IncomeStatementDTO;
import com.stock.financial.model.news.IncomeStatementData;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("futuIncomeStatementPlugin")
public class FUTUIncomeStatementPlugin extends FUTUPlugin<IncomeStatementData, IncomeStatementDTO> {

    public FUTUIncomeStatementPlugin(final RestTemplate restTemplate){
        super(restTemplate);
    }

    @Override
    public ResponseDTO<List<IncomeStatementData>> onSubscribe(StockQuery query) {
        String url = "https://www.futunn.com/quote-api/quote-v2/get-reports-data?fetchType=2&code=%s&market=%s&quarter=%s";
        url = String.format(url, query.getCode(), getMarket(query.getCode()), query.getQuarterType().getCode());
        DataDTO<JSONArray> data = httpRequest(url);

        List<IncomeStatementData> incomeStatements = new ArrayList<>();
        JSONArray array = data.getList().getValues();
        while (!CollectionUtils.isEmpty(array)) {
            Long date = null;
            for (int i = 0; i < data.getList().getValues().size(); i++) {
                IncomeStatementData incomeStatement = new IncomeStatementData();
                JSONArray jsonArray = array.getJSONArray(i);
                handleValues(data.getList().getKeys(), jsonArray, incomeStatement);
                incomeStatements.add(incomeStatement);
                date = incomeStatement.getEndDate().getRawValue().getMillis();
            }
            data = httpRequest(url, date);
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            array = getJsonArray(data);
        }
        return new ResponseDTO<>(incomeStatements);
    }

    @Override
    protected ResponseDTO<List<IncomeStatementData>> getData(StockQuery query) {
        return null;
    }

    @Override
    protected IncomeStatementData mapToData(IncomeStatementDTO dto, ResponseDTO<?> responseDTO) {
        return null;
    }
}
