package com.stock.financial.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.stock.financial.utils.KeyUtils;

import lombok.Getter;
import lombok.Setter;

/**
 * @description: 经营利润表
 * @author: gary
 * @date: Created in 08:14 2021-01-17
 * @Version: 1.0
 **/
@Getter
@Setter
public class FinancialStatement implements IOperateProfitDetail {

    private String     REPORT_DATE;
    private String     fmtDate;

    /** 营业总收入 */
    private BigDecimal totalOperateIncome;
    private BigDecimal TOTAL_OPERATE_INCOME_YOY;
    /** 营业总成本 */
    private BigDecimal TOTAL_OPERATE_COST;
    private BigDecimal TOTAL_OPERATE_COST_YOY;
    /** 营业成本 */
    private BigDecimal OPERATE_COST;
    private BigDecimal OPERATE_COST_YOY;
    /** 研发费用 */
    private BigDecimal RESEARCH_EXPENSE;
    private BigDecimal RESEARCH_EXPENSE_YOY;
    /** 营业税金及附加 */
    private BigDecimal OPERATE_TAX_ADD;
    private BigDecimal OPERATE_TAX_ADD_YOY;
    /** 销售费用 */
    private BigDecimal SALE_EXPENSE;
    private BigDecimal SALE_EXPENSE_YOY;
    /** 管理费用 */
    private BigDecimal MANAGE_EXPENSE;
    private BigDecimal MANAGE_EXPENSE_YOY;
    /** 财务费用 */
    private BigDecimal FINANCE_EXPENSE;
    private BigDecimal FINANCE_EXPENSE_YOY;
    /** 投资收益 */
    private BigDecimal INVEST_INCOME;
    private BigDecimal INVEST_INCOME_YOY;
    /** 营业利润 */
    private BigDecimal OPERATE_PROFIT;
    private BigDecimal OPERATE_PROFIT_YOY;
    /** 利润总额 */
    private BigDecimal TOTAL_PROFIT;
    private BigDecimal TOTAL_PROFIT_YOY;
    /** 净利润 */
    private BigDecimal NETPROFIT;
    private BigDecimal NETPROFIT_YOY;
    /** 基本每股收益 */
    private BigDecimal BASICEPS;
    private BigDecimal BASICEPS_YOY;

    private BigDecimal grossProfit;

    /** 营业总收入占比年度比重 */
    private String     totalRevenuePOA;

    /** 净利润占比年度比重 */
    private String     netProfitPOA;

    /** 营业利润率 */
    private String     opm;
    /** 营业净利率 */
    private String     osm;
    /** 营业毛利率 */
    private String     ogm;

    /**
     * 计算净利润/收入(净利润率)
     * 
     * @return 净利润/收入(净利润率)
     */
    @Override
    public BigDecimal getAnnualRevenueGrowth() {
        if (getTotalOperateIncome() == null) {
            return BigDecimal.ZERO;
        }
        return getNETPROFIT().divide(getTotalOperateIncome(), 7, RoundingMode.HALF_UP);
    }

    public String getFmtDate() {
        return getREPORT_DATE().replace(" 00:00:00", "").replace("/", "-");
    }

    public FinancialStatement setFmtDate(String fmtDate) {
        this.fmtDate = fmtDate;
        return this;
    }

    @Override
    public Integer getLast() {
        Integer yearMonth = KeyUtils.dateKey(getREPORT_DATE());
        return yearMonth - 10000;
    }
}
