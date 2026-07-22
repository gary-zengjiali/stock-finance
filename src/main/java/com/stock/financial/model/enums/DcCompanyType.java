package com.stock.financial.model.enums;

import lombok.Getter;

/**
 * 东方财富 F10 财报接口的公司报表模板类型。
 */
@Getter
public enum DcCompanyType {

                         /** 银行类报表 */
                         BANK("3", "银行"),

                         /** 一般工商企业报表 */
                         GENERAL("4", "通用");

    private final String val;

    private final String desc;

    DcCompanyType(String val, String desc){
        this.val = val;
        this.desc = desc;
    }
}
