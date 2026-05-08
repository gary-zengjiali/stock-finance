package com.stock.financial.model.enums;

/**
 * @description: report type
 * @author: gary
 * @date: Created in 10:23 2021-01-22
 * @Version: 1.0
 **/
public enum FetchType {

                       /** defined */
                       KEY_INDICATORS(1, "key indicators"),

                       INCOME_STATEMENT(2, "income statement"),

                       BALANCE_SHEET(3, "balance sheet"),

                       CASH_FLOW(3, "cash flow");

    private final int    val;

    private final String desc;

    FetchType(int val, String desc){
        this.val = val;
        this.desc = desc;
    }

    public int getVal() {
        return val;
    }

    public String getDesc() {
        return desc;
    }
}
