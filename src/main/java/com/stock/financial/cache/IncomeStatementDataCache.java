package com.stock.financial.cache;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.stock.financial.model.news.IncomeStatementData;

/**
 * 单季度
 */
public final class IncomeStatementDataCache extends BaseDataCache<IncomeStatementData> {

    private static final IncomeStatementDataCache INSTANCE = new IncomeStatementDataCache();

    private IncomeStatementDataCache(){

    }

    public static IncomeStatementDataCache getInstance() {
        return INSTANCE;
    }

    public IncomeStatementData obtain(String key, String dateKey) {
        return obtainMap(key).get(dateKey);
    }

    public Map<String, IncomeStatementData> obtainMap(String key) {
        return ALL_MAP.get(key);
    }

    public void cacheData(IncomeStatementData data) {
        String key = data.getCode();
        synchronized (ALL_MAP) {
            if (ALL_MAP.containsKey(key)) {
                Map<String, IncomeStatementData> map = ALL_MAP.get(key);
                map.put(data.getDataKey().getDate(), data);
            } else {
                Map<String, IncomeStatementData> map = new HashMap<>();
                map.put(data.getDataKey().getDate(), data);
                ALL_MAP.put(key, map);
            }
        }
        cacheQuarter(key, data.getDataKey().getMonth(), data);
    }

    public List<IncomeStatementData> obtainAnnuals(String key) {
        return ANNUAL_MAP.get(key);
    }
}
