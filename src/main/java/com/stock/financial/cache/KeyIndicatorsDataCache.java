package com.stock.financial.cache;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.stock.financial.model.news.KeyIndicatorsData;
import com.stock.financial.model.news.Title;

public final class KeyIndicatorsDataCache extends BaseDataCache<KeyIndicatorsData> {

    private static final KeyIndicatorsDataCache INSTANCE = new KeyIndicatorsDataCache();

    private KeyIndicatorsDataCache(){

    }

    public KeyIndicatorsData obtainData(String key, String dateKey) {
        Map<String, KeyIndicatorsData> map = ALL_MAP.get(key);
        if (map == null) {
            return null;
        }
        return map.get(dateKey);
    }

    public Map<String, KeyIndicatorsData> obtainData(String key) {
        return ALL_MAP.get(key);
    }

    public KeyIndicatorsData obtainNextQuarter(String code, String key) {
        Map<String, KeyIndicatorsData> all = ALL_MAP.get(code);
        return all.get(key);
    }

    public void cacheTitle(String key, List<Title> list) {
        TITLE_MAP.put(key, list);
    }

    public List<Title> obtainTitles(String key) {
        return TITLE_MAP.get(key);
    }

    public static KeyIndicatorsDataCache getInstance() {
        return INSTANCE;
    }

    public List<KeyIndicatorsData> obtainAnnuals(String key) {
        return ANNUAL_MAP.get(key);
    }

    public void cacheData(KeyIndicatorsData data) {
        String key = data.getCode();
        synchronized (ALL_MAP) {
            if (ALL_MAP.containsKey(key)) {
                Map<String, KeyIndicatorsData> map = ALL_MAP.get(key);
                map.put(data.getDataKey().getDate(), data);
            } else {
                Map<String, KeyIndicatorsData> map = new HashMap<>();
                map.put(data.getDataKey().getDate(), data);
                ALL_MAP.put(key, map);
            }
        }
        cacheQuarter(key, data.getDataKey().getMonth(), data);
    }

}
