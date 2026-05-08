package com.stock.financial.subscriber;

import org.springframework.stereotype.Service;
import org.springframework.core.annotation.Order;

import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.model.news.BalanceSheetData;
import com.stock.financial.service.PluginService;

@Service
@Order(2)
public class BalanceSheetDataSubscriber extends FinancialDataSubscriber<BalanceSheetData> {

    protected BalanceSheetDataSubscriber(PluginService<BalanceSheetData> pluginService){
        super(pluginService);
    }

    @Override
    public void onSubscribe(StockQuery query) {
        getPlugin(query.getPluginType().getBalanceSheetPlugin()).onSubscribe(query);
    }

}
