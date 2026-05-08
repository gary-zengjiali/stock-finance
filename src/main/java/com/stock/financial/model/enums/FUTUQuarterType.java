package com.stock.financial.model.enums;

/**
 * @ClassName: ReportDateType
 * @description: ReportDateType
 * @author: gary
 * @date: Created in 10:23 2021-01-22
 * @Version: 1.0
 **/
public enum FUTUQuarterType implements QuarterType {

                                                    /** defined */
                                                    ALL("0", "ALL"),

                                                    Q1("1", "Q1"),

                                                    Q2("2", "Q2"),

                                                    Q3("3", "Q3"),

                                                    Q4("4", "Q4"),

    ;

    private final String code;

    private final String desc;

    FUTUQuarterType(String code, String desc){
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

}
