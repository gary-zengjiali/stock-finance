package com.stock.financial.plugin.futu;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.JSONArray;
import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.futu.BalanceSheetDTO;
import com.stock.financial.dto.futu.DataDTO;
import com.stock.financial.model.news.BalanceSheetData;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("futuBalanceSheetPlugin")
public class FUTUBalanceSheetPlugin extends FUTUPlugin<BalanceSheetData, BalanceSheetDTO> {

    public FUTUBalanceSheetPlugin(final RestTemplate restTemplate){
        super(restTemplate);
    }

    @Override
    public ResponseDTO<List<BalanceSheetData>> onSubscribe(StockQuery query) {
        String url = "https://www.futunn.com/quote-api/quote-v2/get-reports-data?fetchType=3&code=%s&market=%s&quarter=%s";
        url = String.format(url, query.getCode(), getMarket(query.getCode()), query.getQuarterType().getCode());

        DataDTO<JSONArray> data = httpRequest(url);

        List<BalanceSheetData> balanceSheets = new ArrayList<>();
        JSONArray array = data.getList().getValues();
        while (!CollectionUtils.isEmpty(array)) {
            Long date = null;
            for (int i = 0; i < array.size(); i++) {
                BalanceSheetData balanceSheet = new BalanceSheetData();
                JSONArray jsonArray = array.getJSONArray(i);
                handleValues(data.getList().getKeys(), jsonArray, balanceSheet);
                balanceSheets.add(balanceSheet);
                date = balanceSheet.getEndDate().getRawValue().getMillis();
            }
            data = httpRequest(url, date);
            array = getJsonArray(data);
        }
        return new ResponseDTO<>(balanceSheets);
    }

    @Override
    protected ResponseDTO<List<BalanceSheetData>> getData(StockQuery query) {
        return null;
    }

    @Override
    protected BalanceSheetData mapToData(BalanceSheetDTO dto, ResponseDTO<?> responseDTO) {
        return null;
    }

}
