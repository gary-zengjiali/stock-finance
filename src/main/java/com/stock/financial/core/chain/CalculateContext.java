package com.stock.financial.core.chain;

import com.stock.financial.model.news.BalanceSheetData;
import com.stock.financial.model.news.IncomeStatementData;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CalculateContext {
    private IncomeStatementData incomeStatement;
    private BalanceSheetData    balanceSheet;

    public CalculateContext(IncomeStatementData incomeStatement, BalanceSheetData balanceSheet) {
        this.incomeStatement = incomeStatement;
        this.balanceSheet = balanceSheet;
    }
}
