package com.stock.financial.cache;

import com.stock.financial.model.news.CashFlowData;
import com.stock.financial.model.news.IncomeStatementData;
import com.stock.financial.model.news.KeyIndicatorsData;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashFlowDataCache extends BaseDataCache<CashFlowData> {

    private static final CashFlowDataCache INSTANCE = new CashFlowDataCache();

    private CashFlowDataCache() {

    }

    public static CashFlowDataCache getInstance() {
        return INSTANCE;
    }

    public CashFlowData obtainCashFLowData(String key, String dateKey) {
        return obtainMap(key).get(dateKey);
    }

    public Map<String, CashFlowData> obtainMap(String key) {
        return ALL_MAP.get(key);
    }


    public void cacheData(CashFlowData data) {
        String key = data.getCode();
        synchronized (ALL_MAP) {
            if (ALL_MAP.containsKey(key)) {
                Map<String, CashFlowData> map = ALL_MAP.get(key);
                map.put(data.getDataKey().getDate(), data);
            } else {
                Map<String, CashFlowData> map = new HashMap<>();
                map.put(data.getDataKey().getDate(), data);
                ALL_MAP.put(key, map);
            }
        }
        cacheQuarter(key, data.getDataKey().getMonth(), data);
    }

    public List<CashFlowData> obtainAnnuals(String key) {
        return ANNUAL_MAP.get(key);
    }
}
