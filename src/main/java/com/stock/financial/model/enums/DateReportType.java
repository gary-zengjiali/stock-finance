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
public enum DateReportType implements QuarterType {

                                                   /** defined */
                                                   DEFAULT("0", ReportDateType.DEFAULT, "报告期"),

                                                   ANNUAL("1", ReportDateType.ANNUAL, "按年度"),

                                                   QUARTER("2", ReportDateType.ANNUAL, "季度");

    private final String         code;

    private final ReportDateType reportDateType;

    private final String         desc;

    DateReportType(String code, ReportDateType reportDateType, String desc){
        this.code = code;
        this.reportDateType = reportDateType;
        this.desc = desc;
    }

    public static DateReportType getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (DateReportType value : values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }

}
