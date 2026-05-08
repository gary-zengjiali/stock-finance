package com.stock.financial.model;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

/**
 * @ClassName: CashFlowDetail
 * @description: 现金流量表
 * @author: gary
 * @date: Created in 08:17 2021-01-17
 * @Version: 1.0
 **/
@Getter
@Setter
public class CashFlowDetail {

    /** 经营活动产生的现金流量净额 */
    private String     REPORT_DATE;
    private String     fmtDate;
    /** 经营活动产生的现金流量净额 */
    private BigDecimal NETCASH_OPERATE;

    /** 经营活动产生的现金流量净额 */
    private BigDecimal NETCASH_OPERATE_YOY;

    public String getFmtDate() {
        return getREPORT_DATE().replace(" 00:00:00", "");
    }

    public CashFlowDetail setFmtDate(String fmtDate) {
        this.fmtDate = fmtDate;
        return this;
    }
}
