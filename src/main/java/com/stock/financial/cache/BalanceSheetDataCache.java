package com.stock.financial.cache;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.stock.financial.model.news.BalanceSheetData;

public final class BalanceSheetDataCache extends BaseDataCache<BalanceSheetData> {

    private static final BalanceSheetDataCache INSTANCE = new BalanceSheetDataCache();

    private BalanceSheetDataCache(){

    }

    public static BalanceSheetDataCache getInstance() {
        return INSTANCE;
    }

    public BalanceSheetData obtain(String key, String dateKey) {
        return obtainMap(key).get(dateKey);
    }

    public Map<String, BalanceSheetData> obtainMap(String key) {
        return ALL_MAP.get(key);
    }

    public void cacheData(BalanceSheetData data) {
        String key = data.getCode();
        synchronized (ALL_MAP) {
            if (ALL_MAP.containsKey(key)) {
                Map<String, BalanceSheetData> map = ALL_MAP.get(key);
                map.put(data.getDataKey().getDate(), data);
            } else {
                Map<String, BalanceSheetData> map = new HashMap<>();
                map.put(data.getDataKey().getDate(), data);
                ALL_MAP.put(key, map);
            }
        }
        cacheQuarter(key, data.getDataKey().getMonth(), data);
    }

    public List<BalanceSheetData> obtainAnnuals(String key) {
        return ANNUAL_MAP.get(key);
    }
}
