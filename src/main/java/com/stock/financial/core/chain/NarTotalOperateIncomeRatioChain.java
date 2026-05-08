package com.stock.financial.core.chain;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;

import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.model.news.BalanceSheetData;
import com.stock.financial.model.news.IncomeStatementData;

/**
 * 应收票据/应收账款占收入比值
 */
@Service
public class NarTotalOperateIncomeRatioChain extends AbstractCalculateChain {

    @Override
    public void execute(CalculateContext context) {

        BalanceSheetData balanceSheet = context.getBalanceSheet();
        if (balanceSheet == null) {
            return;
        }

        // 获取应收账款/应收票据
        BigDecimal billAccReceivable;
        BigDecimalValue billAccReceivableValue = balanceSheet.getBillAccReceivable();
        if (billAccReceivableValue != null) {
            billAccReceivable = billAccReceivableValue.getRawValue();
        } else {
            billAccReceivable = balanceSheet.getBillReceivable().getRawValue();
        }
        IncomeStatementData incomeStatement = context.getIncomeStatement();
        if (incomeStatement == null) {
            return;
        }
        // 获取营业收入
        BigDecimal operatingRevenue = incomeStatement.getOperatingRevenue().getRawValue();
        BigDecimal amount;
        if (billAccReceivable != null && operatingRevenue != null) {
            if (operatingRevenue.compareTo(BigDecimal.ZERO) == 0) {
                balanceSheet.setBillAccOperatingRevenueRatio(BigDecimalValue.ofPercentRatioRounded(operatingRevenue));
                return;
            }
            // 应收账款/应收票据除以营业总收入
            amount = billAccReceivable.divide(operatingRevenue, 7, RoundingMode.HALF_DOWN);
            balanceSheet.setBillAccOperatingRevenueRatio(BigDecimalValue.ofPercentRatioRounded(amount));
        }
    }

}
