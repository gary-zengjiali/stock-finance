package com.stock.financial.dto.dc;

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
public class FinanceAnalysisDTO {

    /** 货币资金 */
    private String                                  monetaryFundName;

    /** 资产负债表详情（按年度） */
    private List<BalanceSheetDetailDTO>                balanceSheetDetails;

    /** 资产负债表详情(报告期) */
    private List<BalanceSheetReportDTO>                balanceSheetReports;

    /** 利润表（按年度） */
    private List<OperateProfitDetailDTO>               operateProfitDetails;

    /** 利润表（报告期） */
    private List<OperateProfitReportDTO>               operateProfitReports;

    /** 利润表（按单季度） */
    private List<OperateProfitReportDTO>               operateProfitQuarterDetails;

    /** 将利润(报告期）表转化为map */
    private Map<Integer, OperateProfitReportDTO>       operateProfitReportMap;

    /** 单季环比分析 */
    private Map<Integer, List<OperateProfitReportDTO>> quarterlyMap;

    /** 现金流量（按年度） */
    private List<CashFlowDetailDTO>                    cashFlowDetails;

    /** 现金流量（报告期） */
    private List<CashFlowDetailDTO>                    cashFlowReports;

    /** 主要指标（报告期） */
    private List<KeyIndicatorsDTO>                    mainIndicators;

    /** 主要指标（按年度） */
    private List<KeyIndicatorsDTO>                    mainIndicatorsYear;

    /** 主要指标（按季度） */
    private List<KeyIndicatorsDTO>                    mainIndicatorsQuarter;

    /** 指标分析（按年度） */
    private List<AnalysisIndexDetailDTO>               analysisIndexDetails;

    /** 指标分析（报告期） */
    private List<AnalysisIndexDetailDTO>               analysisIndexReports;

    /** 将利润表转化为map（按年度） */
    private Map<Integer, OperateProfitDetailDTO>       operateProfitMap;

    /**
     * 按单季度报表的数据转换为map
     */
    public void convertOperateProfitReportYearMap() {
        if (CollectionUtils.isEmpty(getOperateProfitQuarterDetails())) {
            return;
        }
        setQuarterlyMap(new TreeMap<>(Comparator.reverseOrder()));
        for (OperateProfitReportDTO operateProfitReport : getOperateProfitQuarterDetails()) {
            // 将list以年为单位转换为map
            Integer yearKey = KeyUtils.yearKey(operateProfitReport.getREPORT_DATE());
            OperateProfitReportDTO operateProfitDetail = operateProfitReportMap.get(KeyUtils.dateKey(operateProfitReport.getREPORT_DATE()));
            // 总收入占比年度计算
            BigDecimal amount = operateProfitReport.getTOTAL_OPERATE_INCOME().divide(operateProfitDetail.getTOTAL_OPERATE_INCOME(),
                                                                                     7, RoundingMode.HALF_DOWN);
            operateProfitReport.setTotalRevenuePOA(NumberUtils.formatPercentFromRatio(amount));
            // 净收入占比年度计算
            amount = operateProfitReport.getNETPROFIT().divide(operateProfitDetail.getNETPROFIT(), 7,
                                                               RoundingMode.HALF_DOWN);
            operateProfitReport.setNetProfitPOA(NumberUtils.formatPercentFromRatio(amount));
            if (quarterlyMap.containsKey(yearKey)) {
                List<OperateProfitReportDTO> list = quarterlyMap.get(yearKey);
                list.add(operateProfitReport);
            } else {
                List<OperateProfitReportDTO> list = new ArrayList<>();
                list.add(operateProfitReport);
                quarterlyMap.put(yearKey, list);
            }
        }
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
        for (OperateProfitDetailDTO operateProfitDetail : getOperateProfitDetails()) {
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
        for (OperateProfitReportDTO operateProfitReport : getOperateProfitReports()) {
            Integer key = KeyUtils.dateKey(operateProfitReport.getREPORT_DATE());
            // 将list转换成map
            operateProfitReportMap.put(key, operateProfitReport);
        }
    }

}
