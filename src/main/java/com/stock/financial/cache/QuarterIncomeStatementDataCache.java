package com.stock.financial.cache;

import com.stock.financial.model.news.IncomeStatementData;

import java.util.List;
import java.util.Map;

/**
 * 单季度
 */
public final class QuarterIncomeStatementDataCache extends BaseDataCache<IncomeStatementData> {

    private static final QuarterIncomeStatementDataCache INSTANCE = new QuarterIncomeStatementDataCache();

    private QuarterIncomeStatementDataCache() {

    }

    public static QuarterIncomeStatementDataCache getInstance() {
        return INSTANCE;
    }

    public Map<String, IncomeStatementData> obtainIncomeStatement(String key) {
        return ALL_MAP.get(key);
    }


    public void cacheQuarter(final IncomeStatementData source) {
        cacheQuarter(source.getCode(), source.getEndDate().getMonth(), source);
    }

    public List<IncomeStatementData> obtainQ1s(String key) {
        return Q1_MAP.get(key);
    }

    public List<IncomeStatementData> obtainInterims(String key) {
        return INTERIM_MAP.get(key);
    }

    public List<IncomeStatementData> obtainThirdQuarterlies(String key) {
        return THIRD_QUARTERLY_MAP.get(key);
    }

    public List<IncomeStatementData> obtainAnnuals(String key) {
        return ANNUAL_MAP.get(key);
    }
}
