package com.stock.financial.model.enums;

import lombok.Getter;

/**
 * @description: 主要指标类型
 * @author: gary
 * @date: Created in 10:23 2021-01-22
 * @Version: 1.0
 **/
@Getter
public enum KeyIndicatorType {

                      /** defined */
                      DEFAULT("0", "报告期"),

                      ANNUAL("1", "按年度"),

                      QUARTER("2", "按季度");

    private final String val;

    private final String desc;

    KeyIndicatorType(String val, String desc){
        this.val = val;
        this.desc = desc;
    }

    public String getVal() {
        return val;
    }

    public String getDesc() {
        return desc;
    }
}
