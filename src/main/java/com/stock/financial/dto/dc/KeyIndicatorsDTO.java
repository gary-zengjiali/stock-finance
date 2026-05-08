package com.stock.financial.dto.dc;

import java.math.BigDecimal;
import java.util.Date;

import com.stock.financial.dto.BaseDTO;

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
public class KeyIndicatorsDTO extends BaseDTO {

    private Date       REPORT_DATE;

    private String     REPORT_DATE_NAME;

    private String     SECURITY_CODE;
    /** 基本每股收益 */
    private BigDecimal EPSJB;
    /** 加权净资产收益率 */
    private BigDecimal ROEJQ;
    private BigDecimal ROEJQTZ;
    /** 毛利率 */
    private BigDecimal XSMLL;
    private BigDecimal XSMLL_TB;
    /** 净利率 */
    private BigDecimal XSJLL;
    private BigDecimal ROICTZ;

    /** 营业利润率 */
    private BigDecimal ZZCJLL;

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

    /** 资产负债率增长(%) */
    private BigDecimal ZCFZLTZ;
}
