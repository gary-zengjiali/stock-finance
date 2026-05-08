package com.stock.financial.subscriber;

import org.springframework.stereotype.Service;
import org.springframework.core.annotation.Order;

import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.model.news.CashFlowData;
import com.stock.financial.service.PluginService;

@Service
@Order(3)
public class CashFlowDataSubscriber extends FinancialDataSubscriber<CashFlowData> {

    protected CashFlowDataSubscriber(PluginService<CashFlowData> pluginService){
        super(pluginService);
    }

    @Override
    public void onSubscribe(StockQuery query) {
        getPlugin(query.getPluginType().getCashFlowPlugin()).onSubscribe(query);
    }

}
