package com.stock.financial.subscriber;

import org.springframework.stereotype.Service;
import org.springframework.core.annotation.Order;

import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.model.news.IncomeStatementData;
import com.stock.financial.service.PluginService;

@Service
@Order(1)
public class IncomeStatementDataSubscriber extends FinancialDataSubscriber<IncomeStatementData> {

    protected IncomeStatementDataSubscriber(PluginService<IncomeStatementData> pluginService){
        super(pluginService);
    }

    @Override
    public void onSubscribe(StockQuery query) {
        getPlugin(query.getPluginType().getIncomeStatementPlugin()).onSubscribe(query);
    }

}
