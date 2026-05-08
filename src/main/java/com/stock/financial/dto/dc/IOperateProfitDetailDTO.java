package com.stock.financial.dto.dc;

import java.math.BigDecimal;

/**
 * @ClassName: IOperateProfitDetail
 * @description: TODO
 * @author: gary
 * @date: Created in 17:34 2021-02-23
 * @Version: 1.0
 **/
public interface IOperateProfitDetailDTO {

    /**
     * 日期
     * 
     * @return 日期
     */
    String getREPORT_DATE();

    /**
     * 营业总收入
     * @return 营业总收入
     */
    BigDecimal getTOTAL_OPERATE_INCOME();

    /**
     * 净利润
     * 
     * @return 净利润
     */
    BigDecimal getNETPROFIT();

    /**
     * 计算净利润/收入(净利润率)
     * 
     * @return 净利润率
     */
    BigDecimal getAnnualRevenueGrowth();

    /**
     * 获取上一年/上季度
     * 
     * @return 上一年或者上一季度
     */
    Integer getLast();

}
