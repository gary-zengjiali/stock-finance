package com.stock.financial.core.chain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.stock.financial.cache.BalanceSheetDataCache;
import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.model.news.BalanceSheetData;
import com.stock.financial.model.news.IncomeStatementData;

/**
 * <p>
 * 净利润/(资产-货币）（货币外资产收益率)
 * </p>
 * 货币外资产收益率
 */
@Service
public class ReturnOnNonMonetaryAssetsChain extends AbstractCalculateChain {

    @Override
    public void execute(CalculateContext context) {
        // 获取利润表
        IncomeStatementData incomeStatement = context.getIncomeStatement();
        if (incomeStatement == null) {
            return;
        }
        // 获取资产负债表
        Map<String, BalanceSheetData> map = BalanceSheetDataCache.getInstance().obtainMap(incomeStatement.getCode());
        BalanceSheetData balanceSheet = map.get(incomeStatement.getEndDate().getDate());
        if (balanceSheet == null) {
            return;
        }
        // 获取净利润
        BigDecimal netProfit = incomeStatement.getNetProfit().getRawValue();
        // 获取资产总计
        BigDecimal totalAssets = balanceSheet.getTotalAssets().getRawValue();

        // 获取货币资金
        BigDecimal cashEquivalents = BigDecimal.ZERO;
        if (balanceSheet.getCashEquivalents().getRawValue() != null) {
            cashEquivalents = balanceSheet.getCashEquivalents().getRawValue();
        }
        // 净利润/(资产-货币）（货币外资产收益率)
        if (netProfit == null) {
            return;
        }
        if (totalAssets == null) {
            return;
        }
        if (cashEquivalents == null) {
            return;
        }
        BigDecimal amount = netProfit.divide(totalAssets.subtract(cashEquivalents), 7, RoundingMode.HALF_DOWN);
        incomeStatement.setReturnAssets(BigDecimalValue.ofPercentRatioRounded(amount));
    }
}
