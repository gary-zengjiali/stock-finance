package com.stock.financial.dto.dc;

import lombok.Getter;
import lombok.Setter;

/**
 * @ClassName: AnalysisIndexDetail
 * @description: 财务分析指标
 * @author: gary
 * @date: Created in 10:54 2021-01-19
 * @Version: 1.0
 **/
@Getter
@Setter
public class AnalysisIndexDetailDTO {

    private String fmtDate;
    /** 应收票据/应收账款占收入比值 */
    private String accountRecRevenueProportion;
    /** 净利润/(资产-货币）（货币外资产收益率） */
    private String returnAssets;
    /** 净利润/收入(净利润率) */
    private String annualRevenueGrowth;
    /** 毛利 */
    private String grossMargin;
    /** 收入增速 */
    private String revenueGrowth;
    /** 净利润增速 */
    private String retainedProfitsGrowth;
    /** 净收入转化率 */
    private String revenueConversionRatio;
    /** 三项费用占比 */
    private String threeCostProportion;

}
