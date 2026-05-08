package com.stock.financial.model.enums;

import lombok.Getter;

/**
 * @ClassName: RptF10FinanceType
 * @description: TODO
 * @author: gary
 * @date: Created in 2026/4/1
 * @Version: 1.0
 **/
@Getter
public enum F10ReportType {

                           INCOME("RPT_F10_FINANCE_GINCOME"),

                           BALANCE("RPT_F10_FINANCE_GBALANCE"),

                           CASH_FLOW("RPT_F10_FINANCE_GCASHFLOW");

    private final String type;

    F10ReportType(String type){
        this.type = type;
    }

}
