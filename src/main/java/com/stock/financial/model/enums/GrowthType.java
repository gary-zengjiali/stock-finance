package com.stock.financial.model.enums;

/**
 * @ClassName: ReportDateType
 * @description: 报告期
 * @author: gary
 * @date: Created in 10:23 2021-01-22
 * @Version: 1.0
 **/
public enum GrowthType {

    /**
     * defined
     */
    TWO_YEAR_RATIO("twoYearRatio", "两年增速"),

    TRIENNIAL_RATIO("triennialRatio", "三年增速"),

    QUADRENNIUM_RATIO("quadrenniumRatio", "四年增速"),

    ;

    private final String code;

    private final String desc;

    GrowthType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static GrowthType getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (GrowthType value : values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }


    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

}
