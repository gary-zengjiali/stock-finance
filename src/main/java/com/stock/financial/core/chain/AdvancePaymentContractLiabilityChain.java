package com.stock.financial.core.chain;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;

import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.model.news.BalanceSheetData;
import com.stock.financial.model.news.IncomeStatementData;

/**
 * 合同负债+预收款项占比收入计算
 */
@Service
public class AdvancePaymentContractLiabilityChain extends AbstractGrowthChain {

    @Override
    public void execute(CalculateContext context) {
        // 获取利润表
        BalanceSheetData balanceSheet = context.getBalanceSheet();
        if (balanceSheet == null) {
            return;
        }
        BigDecimal amount = BigDecimal.ZERO;
        // 预收款项
        if (balanceSheet.getAdvancePayment().getRawValue() != null) {
            amount = amount.add(balanceSheet.getAdvancePayment().getRawValue());
        }
        // 合同负债
        if (balanceSheet.getContractLiability().getRawValue() != null) {
            amount = amount.add(balanceSheet.getContractLiability().getRawValue());
        }
        // 获取营业总收入
        IncomeStatementData incomeStatement = context.getIncomeStatement();
        if (incomeStatement == null) {
            return;
        }
        BigDecimal operatingRevenue = incomeStatement.getOperatingRevenue().getRawValue();
        if (operatingRevenue == null) {
            return;
        }
        if (amount.compareTo(BigDecimal.ZERO) == 0) {
            return;
        }
        if (operatingRevenue.compareTo(BigDecimal.ZERO) == 0) {
            return;
        }
        BigDecimal value = amount.divide(operatingRevenue, 7, RoundingMode.HALF_DOWN);
        balanceSheet.setContractLiabilityOperatingRevenueRatio(BigDecimalValue.ofPercentRatio(value));
    }
}
