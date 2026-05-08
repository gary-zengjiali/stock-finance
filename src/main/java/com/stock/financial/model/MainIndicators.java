package com.stock.financial.model;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

/**
 * @ClassName: MainIndicators
 * @description: 主要指标
 * @author: gary
 * @date: Created in 12:42 2021-01-19
 * @Version: 1.0
 **/
@Getter
@Setter
public class MainIndicators {

    private Date       REPORT_DATE;
    /** 基本每股收益 */
    private BigDecimal EPSJB;
    /** 加权净资产收益率 */
    private BigDecimal ROEJQ;
    /** 毛利率 */
    private BigDecimal XSMLL;
    /** 净利率 */
    private BigDecimal XSJLL;

    /** 营业总收入(元) */
    private BigDecimal TOTALOPERATEREVE;

    /** 营业总收入同比增长(%) */
    private BigDecimal TOTALOPERATEREVETZ;

    /** 归属净利润(元) */
    private BigDecimal PARENTNETPROFIT;

    /** 归属净利润同比增长(%) */
    private BigDecimal PARENTNETPROFITTZ;

    /** 扣非净利润(元) */
    private BigDecimal KCFJCXSYJLR;

    /** 扣非净利润同比增长(%) */
    private BigDecimal KCFJCXSYJLRTZ;

    /** 资产负债率(%) */
    private BigDecimal ZCFZL;
}
