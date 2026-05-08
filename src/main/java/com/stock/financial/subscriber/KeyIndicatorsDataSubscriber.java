package com.stock.financial.subscriber;

import org.springframework.stereotype.Service;
import org.springframework.core.annotation.Order;

import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.model.news.KeyIndicatorsData;
import com.stock.financial.service.PluginService;

@Service
@Order(4)
public class KeyIndicatorsDataSubscriber extends FinancialDataSubscriber<KeyIndicatorsData> {

    @Override
    public void onSubscribe(StockQuery query) {
        getPlugin(query.getPluginType().getKeyIndicatorsPlugin()).onSubscribe(query);

    }

    protected KeyIndicatorsDataSubscriber(PluginService<KeyIndicatorsData> pluginService){
        super(pluginService);
    }

}
