package com.stock.financial.cache;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.stock.financial.model.news.Title;

public class BaseDataCache<T> {

    protected final ConcurrentMap<String, Map<String, T>> ALL_MAP             = Maps.newConcurrentMap();
    protected final ConcurrentMap<String, List<T>>        ANNUAL_MAP          = Maps.newConcurrentMap();
    protected final ConcurrentMap<String, List<T>>        INTERIM_MAP         = Maps.newConcurrentMap();
    protected final ConcurrentMap<String, List<T>>        Q1_MAP              = Maps.newConcurrentMap();
    protected final ConcurrentMap<String, List<T>>        THIRD_QUARTERLY_MAP = Maps.newConcurrentMap();
    protected final ConcurrentMap<String, List<Title>>    TITLE_MAP           = Maps.newConcurrentMap();

    public void cacheQuarter(String key, int month, final T data) {
        switch (month) {
            case 3:
                cacheQ1Map(key, data);
                break;
            case 6:
                cacheInterimMap(key, data);
                break;
            case 9:
                cacheThirdQuarterlyMap(key, data);
                break;
            default:
                cacheAnnualMap(key, data);
                break;
        }
    }

    public void clear(String key) {
        ALL_MAP.remove(key);
        ANNUAL_MAP.remove(key);
        INTERIM_MAP.remove(key);
        Q1_MAP.remove(key);
        THIRD_QUARTERLY_MAP.remove(key);
        TITLE_MAP.remove(key);
    }

    private void cacheAnnualMap(final String key, final T data) {
        synchronized (ANNUAL_MAP) {
            if (ANNUAL_MAP.containsKey(key)) {
                List<T> list = ANNUAL_MAP.get(key);
                list.add(data);
            } else {
                ANNUAL_MAP.put(key, Lists.newArrayList(data));
            }
        }
    }

    private void cacheThirdQuarterlyMap(final String key, final T data) {
        synchronized (THIRD_QUARTERLY_MAP) {
            if (THIRD_QUARTERLY_MAP.containsKey(key)) {
                List<T> list = THIRD_QUARTERLY_MAP.get(key);
                list.add(data);
            } else {
                THIRD_QUARTERLY_MAP.put(key, Lists.newArrayList(data));
            }
        }
    }

    private void cacheInterimMap(final String key, final T data) {
        synchronized (INTERIM_MAP) {
            if (INTERIM_MAP.containsKey(key)) {
                List<T> list = INTERIM_MAP.get(key);
                list.add(data);
            } else {
                INTERIM_MAP.put(key, Lists.newArrayList(data));
            }
        }
    }

    private void cacheQ1Map(final String key, final T data) {
        synchronized (Q1_MAP) {
            if (Q1_MAP.containsKey(key)) {
                List<T> list = Q1_MAP.get(key);
                list.add(data);
            } else {
                Q1_MAP.put(key, Lists.newArrayList(data));
            }
        }
    }

}
