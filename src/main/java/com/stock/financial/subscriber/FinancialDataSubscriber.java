package com.stock.financial.subscriber;

import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.plugin.Plugin;
import com.stock.financial.service.PluginService;

public abstract class FinancialDataSubscriber<T> {

    private final PluginService<T> pluginService;

    abstract public void onSubscribe(StockQuery query);

    protected Plugin<T> getPlugin(String pluginId) {
        if (pluginId == null) {
            throw new IllegalArgumentException("pluginType is null.");
        }
        return pluginService.getPlugin(pluginId);
    }

    protected FinancialDataSubscriber(PluginService<T> pluginService){
        this.pluginService = pluginService;
    }

}
