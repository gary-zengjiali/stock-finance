package com.stock.financial.dongcai.service;

import com.stock.financial.model.*;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName: FinanceAnalysisService
 * @description: 财务分析
 * @author: gary
 * @date: Created in 12:30 2021-01-14
 * @Version: 1.0
 **/
@Service
public class FinanceAnalysisService {

    private static final String DEFAULT_VALUE = "-";
    private static NumberFormat NUMBER_FORMAT = NumberFormat.getPercentInstance();

    void calculate(FinanceAnalysis financeAnalysis) {
        financeAnalysis.convertOperateProfitMap();
        List<AnalysisIndexDetail> analysisIndexDetails = new ArrayList<>();
        // 资产负债表分析（按年度）
        analysisBalanceSheet(analysisIndexDetails, financeAnalysis);
        financeAnalysis.setAnalysisIndexDetails(analysisIndexDetails);

        financeAnalysis.convertOperateProfitReportMap();
        List<AnalysisIndexDetail> analysisIndexReports = new ArrayList<>();
        // 资产负债表分析（按季度）
        analysisBalanceSheetReports(analysisIndexReports, financeAnalysis);
        financeAnalysis.setAnalysisIndexReports(analysisIndexReports);

        // 将按季度报表的数据转换为map
        financeAnalysis.convertOperateProfitReportYearMap();
    }

    /**
     * 分析资产负债表
     *
     * @param analysisIndexDetails 计算应收票据/应收账款占收入比值指标分析
     * @param financeAnalysis      资产负债表
     */
    private void analysisBalanceSheetReports(List<AnalysisIndexDetail> analysisIndexDetails,
                                             FinanceAnalysis financeAnalysis) {
        if (CollectionUtils.isEmpty(financeAnalysis.getBalanceSheetReports())) {
            return;
        }
        if (CollectionUtils.isEmpty(financeAnalysis.getOperateProfitReports())) {
            return;
        }
        NUMBER_FORMAT.setMaximumFractionDigits(2);
        for (BalanceSheetReport balanceSheetReport : financeAnalysis.getBalanceSheetReports()) {

            AnalysisIndexDetail analysisIndexDetail = new AnalysisIndexDetail();
            analysisIndexDetail.setFmtDate(balanceSheetReport.getFmtDate());

            // 获取当前年度/季度
            IOperateProfitDetail currentOperateProfitDetail = financeAnalysis.getOperateProfitReportMap().get(balanceSheetReport.getCurrent());
            if (currentOperateProfitDetail == null) {
                continue;
            }

            analysisIndexDetails.add(analysisIndexDetail);
            analysisBalanceSheet(balanceSheetReport, currentOperateProfitDetail,
                    financeAnalysis.getOperateProfitReportMap().get(currentOperateProfitDetail.getLast()),
                    analysisIndexDetail);
        }

    }

    /**
     * 分析资产负债表
     *
     * @param analysisIndexDetails 计算应收票据/应收账款占收入比值指标分析
     * @param financeAnalysis      资产负债表
     */
    private void analysisBalanceSheet(List<AnalysisIndexDetail> analysisIndexDetails, FinanceAnalysis financeAnalysis) {
        if (CollectionUtils.isEmpty(financeAnalysis.getBalanceSheetDetails())) {
            return;
        }
        if (CollectionUtils.isEmpty(financeAnalysis.getOperateProfitDetails())) {
            return;
        }
        NUMBER_FORMAT.setMaximumFractionDigits(2);
        for (BalanceSheetDetail balanceSheetDetail : financeAnalysis.getBalanceSheetDetails()) {

            AnalysisIndexDetail analysisIndexDetail = new AnalysisIndexDetail();
            analysisIndexDetail.setFmtDate(balanceSheetDetail.getFmtDate());

            // 获取当前年度/季度
            IOperateProfitDetail currentOperateProfitDetail = financeAnalysis.getOperateProfitMap().get(balanceSheetDetail.getCurrent());
            if (currentOperateProfitDetail == null) {
                continue;
            }

            analysisIndexDetails.add(analysisIndexDetail);
            analysisBalanceSheet(balanceSheetDetail, currentOperateProfitDetail,
                    financeAnalysis.getOperateProfitMap().get(currentOperateProfitDetail.getLast()),
                    analysisIndexDetail);
        }
    }

    /**
     * 分析资产负债表
     *
     * @param balanceSheetDetail         计算应收票据/应收账款占收入比值指标分析
     * @param currentOperateProfitDetail 经营利润表
     * @param lastOperateProfitDetail    净收入转化率：获取上年/上季度的数据
     * @param analysisIndexDetail        分析表
     */
    private void analysisBalanceSheet(IBalanceSheetDetail balanceSheetDetail,
                                      IOperateProfitDetail currentOperateProfitDetail,
                                      IOperateProfitDetail lastOperateProfitDetail,
                                      AnalysisIndexDetail analysisIndexDetail) {

        NUMBER_FORMAT.setMaximumFractionDigits(2);

        // 应收票据/应收账款占收入比值
        BigDecimal accountTrec = balanceSheetDetail.getNOTE_ACCOUNTS_RECE();
        if (accountTrec == null) {
            accountTrec = balanceSheetDetail.getACCOUNTS_RECE();
        }

        BigDecimal amount;

        if (accountTrec != null && currentOperateProfitDetail.getTotalOperateIncome() != null) {
            amount = safeDivide(accountTrec, currentOperateProfitDetail.getTotalOperateIncome());
            analysisIndexDetail.setAccountRecRevenueProportion(formatPercent(amount));
        }

        // 三项费用占比
        analysisIndexDetail.setThreeCostProportion(formatPercent(balanceSheetDetail.getThreeCostProportion()));

        // 净利润/(资产-货币）（货币外资产收益率)
        BigDecimal totalAssets = balanceSheetDetail.getTOTAL_ASSETS();
        BigDecimal monetaryFunds = balanceSheetDetail.getMONETARYFUNDS() == null ? BigDecimal.ZERO
                : balanceSheetDetail.getMONETARYFUNDS();
        amount = safeDivide(currentOperateProfitDetail.getNETPROFIT(),
                totalAssets == null ? null : totalAssets.subtract(monetaryFunds));
        analysisIndexDetail.setReturnAssets(formatPercent(amount));

        // 净利润/收入(净利润率)
        analysisIndexDetail.setAnnualRevenueGrowth(formatPercent(currentOperateProfitDetail.getAnnualRevenueGrowth()));

        if (lastOperateProfitDetail == null) {
            return;
        }
        // 获取当前年度/季度净利润 减去 上个年度/季度净利润
        if (currentOperateProfitDetail.getNETPROFIT() == null || lastOperateProfitDetail.getNETPROFIT() == null) {
            return;
        }
        BigDecimal netprofit = currentOperateProfitDetail.getNETPROFIT().subtract(lastOperateProfitDetail.getNETPROFIT());

        // 获取当前年度/季度总收入 减去 上个年度/季度总收入
        analysisIndexDetail.setRevenueConversionRatio(DEFAULT_VALUE);
        if (lastOperateProfitDetail.getTotalOperateIncome() != null
                && currentOperateProfitDetail.getTotalOperateIncome() != null) {
            BigDecimal totalOperatereve = currentOperateProfitDetail.getTotalOperateIncome().subtract(lastOperateProfitDetail.getTotalOperateIncome());
            amount = safeDivide(netprofit, totalOperatereve);
            analysisIndexDetail.setRevenueConversionRatio(formatPercent(amount));
        }

        // 总收入收入增速
        amount = null;
        if (currentOperateProfitDetail.getTotalOperateIncome() != null) {
            amount = currentOperateProfitDetail.getTotalOperateIncome().subtract(lastOperateProfitDetail.getTotalOperateIncome());
        }
        BigDecimal revenueGrowth = safeDivide(amount, lastOperateProfitDetail.getTotalOperateIncome());
        analysisIndexDetail.setRevenueGrowth(formatPercent(revenueGrowth));

        // 净利润增速
        amount = currentOperateProfitDetail.getNETPROFIT().subtract(lastOperateProfitDetail.getNETPROFIT());
        BigDecimal retainedProfitsGrowth = safeDivide(amount, lastOperateProfitDetail.getNETPROFIT());
        analysisIndexDetail.setRetainedProfitsGrowth(formatPercent(retainedProfitsGrowth));

    }

    private BigDecimal safeDivide(BigDecimal numerator, BigDecimal denominator) {
        if (numerator == null || denominator == null || BigDecimal.ZERO.compareTo(denominator) == 0) {
            return null;
        }
        return numerator.divide(denominator, 7, RoundingMode.HALF_DOWN);
    }

    private String formatPercent(BigDecimal value) {
        return value == null ? DEFAULT_VALUE : NUMBER_FORMAT.format(value);
    }

    public static void main(String[] args) {

        BigDecimal a = new BigDecimal(-340562306.32);
        BigDecimal b = new BigDecimal(114367303.39);
        BigDecimal c = a.subtract(b);
        System.out.println(c);

        BigDecimal d = new BigDecimal(2470139846.73);
        BigDecimal e = new BigDecimal(1636291904.53);
        BigDecimal f = d.subtract(e);
        System.out.println(f);

        BigDecimal g = c.divide(f, RoundingMode.HALF_DOWN);
        System.out.println(g);
        NUMBER_FORMAT.setMaximumFractionDigits(2);
        System.out.println(NUMBER_FORMAT.format(g));
    }

}
