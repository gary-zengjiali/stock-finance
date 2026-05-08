package com.stock.financial.model.enums;

import lombok.Getter;

/**
 * @ClassName: ReportDateType
 * @description: 报告期
 * @author: gary
 * @date: Created in 10:23 2021-01-22
 * @Version: 1.0
 **/
@Getter
public enum ReportDateType {

                            /** defined */
                            DEFAULT("0", "报告期"),

                            ANNUAL("1", "按年度");

    private final String val;

    private final String desc;

    ReportDateType(String val, String desc){
        this.val = val;
        this.desc = desc;
    }

}
