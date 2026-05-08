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
public enum F10IncomeStyle {

                            /**
                             * 报告期（累计口径）
                             */
                            REPORT("APP_F10_GINCOME", "0"),

                            /**
                             * 单季度口径
                             */
                            SINGLE_QUARTER("PC_F10_GINCOMEQC", "1");

    private final String sty;

    private final String code;

    F10IncomeStyle(String sty, String code){
        this.sty = sty;
        this.code = code;
    }

    public String getSty() {
        return sty;
    }
}
