package com.stock.financial.service;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.stock.financial.plugin.Plugin;

/**
 * @ClassName: BalanceSheetPluginService
 * @description: TODO
 * @author: gary
 * @date: Created in 2024/10/15
 * @Version: 1.0
 **/
@Service
public class PluginService<T> {

    @Resource
    private Map<String, Plugin<T>> pluginMap = new HashMap<>();

    /**
     * get plugin by pluginId
     * 
     * @param pluginId the pluginId
     * @return Plugin
     */
    public Plugin<T> getPlugin(String pluginId) {
        return pluginMap.get(pluginId);
    }
}
