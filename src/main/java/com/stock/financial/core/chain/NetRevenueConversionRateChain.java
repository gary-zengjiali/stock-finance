package com.stock.financial.core.chain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.stock.financial.cache.IncomeStatementDataCache;
import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.model.news.IncomeStatementData;

/**
 * <p>
 * 获取当前年度/季度总收入 减去 上个年度/季度总收入
 * </p>
 * 净收入转化率
 */
@Service
public class NetRevenueConversionRateChain extends AbstractCalculateChain {

    @Override
    public void execute(CalculateContext context) {
        IncomeStatementData incomeStatement = context.getIncomeStatement();
        if (incomeStatement == null) {
            return;
        }
        String key = incomeStatement.getEndDate().getLastDate();
        Map<String, IncomeStatementData> map = IncomeStatementDataCache.getInstance().obtainMap(incomeStatement.getCode());
        IncomeStatementData last = map.get(key);
        if (last == null) {
            log.warn("last income statement is null.code:{},key:{}", incomeStatement.getCode(), key);
            return;
        }
        // 获取当前净利润
        BigDecimal currentNetProfit = incomeStatement.getNetProfit().getRawValue();
        // 获取上个季度/年度的净利润
        BigDecimal lastNetProfit = last.getNetProfit().getRawValue();
        if (lastNetProfit == null) {
            return;
        }
        // 当前净利润减去上个季度或者上年度的净利润
        BigDecimal netProfit = currentNetProfit.subtract(lastNetProfit);

        // 获取当前营业总收入
        BigDecimal currentTotalOperatingRevenue = incomeStatement.getTotalOperatingRevenue().getRawValue();
        if (currentTotalOperatingRevenue == null) {
            return;
        }
        // 获取上个季度或者上个年度的营业总收入
        BigDecimal lastTotalOperatingRevenue = last.getTotalOperatingRevenue().getRawValue();
        if (lastTotalOperatingRevenue == null) {
            return;
        }
        // 当前营业总收入减去上个季度或者上个年度的营业总收入
        BigDecimal totalOperatingRevenue = currentTotalOperatingRevenue.subtract(lastTotalOperatingRevenue);

        if (BigDecimal.ZERO.compareTo(netProfit) == 0) {
            return;
        }
        // 净利润除以营业总收入
        BigDecimal amount = netProfit.divide(totalOperatingRevenue, 7, RoundingMode.HALF_DOWN);
        incomeStatement.setRevenueConversionRatio(BigDecimalValue.ofPercentRatioRounded(amount));
    }
}
