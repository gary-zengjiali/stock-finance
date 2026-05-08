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
public enum IncomeQueryType {

                             /**
                              * 利润表-单季度
                              */
                             SINGLE_QUARTER("RPT_F10_FINANCE_GINCOMEQC", "PC_F10_GINCOMEQC"),

                             /**
                              * 利润表-报告期
                              */
                             REPORT("RPT_F10_FINANCE_GINCOME", "APP_F10_GINCOME");

    private final String type;
    private final String sty;

    IncomeQueryType(String type, String sty){
        this.type = type;
        this.sty = sty;
    }

}
