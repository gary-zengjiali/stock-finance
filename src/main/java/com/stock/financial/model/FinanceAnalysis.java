package com.stock.financial.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

import org.springframework.util.CollectionUtils;

import com.stock.financial.utils.KeyUtils;
import com.stock.financial.utils.NumberUtils;

import lombok.Getter;
import lombok.Setter;

/**
 * @ClassName: FinanceAnalysisVO
 * @description: 数据分析
 * @author: gary
 * @date: Created in 15:40 2021-01-15
 * @Version: 1.0
 **/
@Getter
@Setter
public class FinanceAnalysis {

    /** 货币资金 */
    private String                                  monetaryFundName;

    /** 资产负债表详情（按年度） */
    private List<BalanceSheetDetail>                balanceSheetDetails;

    /** 资产负债表详情(报告期) */
    private List<BalanceSheetReport>                balanceSheetReports;

    /** 利润表（按年度） */
    private List<FinancialStatement>                operateProfitDetails;

    /** 利润表（报告期） */
    private List<OperateProfitReport>               operateProfitReports;

    /** 利润表（按单季度） */
    private List<OperateProfitReport>               operateProfitQuarterDetails;

    /** 将利润(报告期）表转化为map */
    private Map<Integer, OperateProfitReport>       operateProfitReportMap;

    /** 单季环比分析 */
    private Map<Integer, List<OperateProfitReport>> quarterlyMap;

    /** 现金流量（按年度） */
    private List<CashFlowDetail>                    cashFlowDetails;

    /** 现金流量（报告期） */
    private List<CashFlowDetail>                    cashFlowReports;

    /** 主要指标（报告期） */
    private List<MainIndicators>                    mainIndicators;

    /** 主要指标（按年度） */
    private List<MainIndicators>                    mainIndicatorsYear;

    /** 主要指标（按季度） */
    private List<MainIndicators>                    mainIndicatorsQuarter;

    /** 指标分析（按年度） */
    private List<AnalysisIndexDetail>               analysisIndexDetails;

    /** 指标分析（报告期） */
    private List<AnalysisIndexDetail>               analysisIndexReports;

    /** 将利润表转化为map（按年度） */
    private Map<Integer, FinancialStatement>        operateProfitMap;

    /**
     * 按单季度报表的数据转换为map
     */
    public void convertOperateProfitReportYearMap() {
        if (CollectionUtils.isEmpty(getOperateProfitQuarterDetails())) {
            return;
        }
        setQuarterlyMap(new TreeMap<>(Comparator.reverseOrder()));
        for (OperateProfitReport operateProfitReport : getOperateProfitQuarterDetails()) {
            // 将list以年为单位转换为map
            Integer yearKey = KeyUtils.yearKey(operateProfitReport.getREPORT_DATE());
            OperateProfitReport operateProfitDetail = getOperateProfitReportByQuarter(KeyUtils.dateKey(operateProfitReport.getFmtDate()));
            if (operateProfitDetail == null) {
                continue;
            }
            // 总收入占比年度计算
            BigDecimal amount = BigDecimal.ZERO;
            if (operateProfitReport.getTotalOperateIncome() != null) {
                amount = operateProfitReport.getTotalOperateIncome().divide(operateProfitDetail.getTotalOperateIncome(),
                                                                            7, RoundingMode.HALF_DOWN);
            }
            operateProfitReport.setTotalRevenuePOA(NumberUtils.formatPercentFromRatio(amount));
            // 净收入占比年度计算
            amount = operateProfitReport.getNETPROFIT().divide(operateProfitDetail.getNETPROFIT(), 7,
                                                               RoundingMode.HALF_DOWN);
            operateProfitReport.setNetProfitPOA(NumberUtils.formatPercentFromRatio(amount));
            if (quarterlyMap.containsKey(yearKey)) {
                List<OperateProfitReport> list = quarterlyMap.get(yearKey);
                list.add(operateProfitReport);
            } else {
                List<OperateProfitReport> list = new ArrayList<>();
                list.add(operateProfitReport);
                quarterlyMap.put(yearKey, list);
            }
        }
    }

    private OperateProfitReport getOperateProfitReportByQuarter(Integer yearKey) {
        OperateProfitReport operateProfitDetail = operateProfitReportMap.get(Integer.valueOf(yearKey ));
        if (operateProfitDetail != null) {
            return operateProfitDetail;
        }
        operateProfitDetail = operateProfitReportMap.get(Integer.valueOf(yearKey ));
        if (operateProfitDetail != null) {
            return operateProfitDetail;
        }
        operateProfitDetail = operateProfitReportMap.get(Integer.valueOf(yearKey ));
        if (operateProfitDetail != null) {
            return operateProfitDetail;
        }
        operateProfitDetail = operateProfitReportMap.get(Integer.valueOf(yearKey ));
        return operateProfitDetail;
    }

    /**
     * s 将利润表转化为map
     */
    public void convertOperateProfitMap() {
        if (CollectionUtils.isEmpty(getOperateProfitDetails())) {
            return;
        }
        if (getOperateProfitMap() == null) {
            setOperateProfitMap(new HashMap<>());
        }
        for (FinancialStatement operateProfitDetail : getOperateProfitDetails()) {
            Integer key = KeyUtils.dateKey(operateProfitDetail.getREPORT_DATE());
            operateProfitMap.put(key, operateProfitDetail);
        }
    }

    /**
     * s 将利润表转化为map
     */
    public void convertOperateProfitReportMap() {
        if (CollectionUtils.isEmpty(getOperateProfitReports())) {
            return;
        }
        if (getOperateProfitReportMap() == null) {
            setOperateProfitReportMap(new HashMap<>(getOperateProfitReports().size()));
        }
        for (OperateProfitReport operateProfitReport : getOperateProfitReports()) {
            Integer key = KeyUtils.dateKey(operateProfitReport.getREPORT_DATE());
            // 将list转换成map
            operateProfitReportMap.put(key, operateProfitReport);
        }
    }

}
