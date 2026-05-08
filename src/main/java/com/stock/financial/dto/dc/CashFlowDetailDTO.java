package com.stock.financial.dto.dc;

import java.math.BigDecimal;

import com.stock.financial.dto.BaseDTO;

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
public class CashFlowDetailDTO extends BaseDTO {

    /** 经营活动产生的现金流量净额 */
    private String     REPORT_DATE;

    private String     SECURITY_CODE;
    private String     fmtDate;
    /** 经营活动产生的现金流量净额 */
    private BigDecimal NETCASH_OPERATE;
    private BigDecimal NETCASH_OPERATE_YOY;
    /** 销售商品收到现金 */
    private BigDecimal SALES_SERVICES;
    private BigDecimal SALES_SERVICES_YOY;
    /** 经营活动现金流入 */
    private BigDecimal TOTAL_OPERATE_INFLOW;
    private BigDecimal TOTAL_OPERATE_INFLOW_YOY;
    /** 经营活动现金流出 */
    private BigDecimal TOTAL_OPERATE_OUTFLOW;
    private BigDecimal TOTAL_OPERATE_OUTFLOW_YOY;

    public String getFmtDate() {
        return getREPORT_DATE().replace(" 00:00:00", "");
    }

    public CashFlowDetailDTO setFmtDate(String fmtDate) {
        this.fmtDate = fmtDate;
        return this;
    }
}
