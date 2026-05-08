package com.stock.financial.model.enums;

import lombok.Getter;

/**
 * @ClassName: ReportType
 * @description: 数据口径
 * @author: gary
 * @date: Created in 10:23 2021-01-22
 * @Version: 1.0
 **/
@Getter
public enum ReportType {

                        /** 合并报表（最常用） */
                        DEFAULT("1", "合并报表"),

                        QUARTER("2", "母公司报表（单体）");

    private final String val;

    private final String desc;

    ReportType(String val, String desc){
        this.val = val;
        this.desc = desc;
    }

}
