package com.stock.financial.dto.xq;

import java.math.BigDecimal;

import com.alibaba.fastjson.annotation.JSONField;
import com.stock.financial.dto.BaseDTO;

public class XQIncomeStatementDTO extends XQBaseDTO {

    @JSONField(name = "report_date")
    private Long         reportDate;
    @JSONField(name = "report_name")
    private String       reportName;
    @JSONField(name = "ctime")
    private Long         ctime;
    @JSONField(name = "net_profit")
    private BigDecimal[] netProfit;
    @JSONField(name = "net_profit_atsopc")
    private BigDecimal[] netProfitAtsopc;
    @JSONField(name = "total_revenue")
    private BigDecimal[] totalRevenue;
    @JSONField(name = "op")
    private BigDecimal[] op;
    @JSONField(name = "income_from_chg_in_fv")
    private BigDecimal[] incomeFromChgInFv;
    @JSONField(name = "invest_incomes_from_rr")
    private BigDecimal[] investIncomesFromRr;
    @JSONField(name = "invest_income")
    private BigDecimal[] investIncome;
    @JSONField(name = "exchg_gain")
    private BigDecimal[] exchgGain;
    @JSONField(name = "operating_taxes_and_surcharge")
    private BigDecimal[] operatingTaxesAndSurcharge;
    @JSONField(name = "asset_impairment_loss")
    private BigDecimal[] assetImpairmentLoss;
    @JSONField(name = "non_operating_income")
    private BigDecimal[] nonOperatingIncome;
    @JSONField(name = "non_operating_payout")
    private BigDecimal[] nonOperatingPayout;
    @JSONField(name = "profit_total_amt")
    private BigDecimal[] profitTotalAmt;
    @JSONField(name = "minority_gal")
    private BigDecimal[] minorityGal;
    @JSONField(name = "basic_eps")
    private BigDecimal[] basicEps;
    @JSONField(name = "dlt_earnings_per_share")
    private BigDecimal[] dltEarningsPerShare;
    @JSONField(name = "othr_compre_income_atoopc")
    private BigDecimal[] othrCompreIncomeAtoopc;
    @JSONField(name = "othr_compre_income_atms")
    private BigDecimal[] othrCompreIncomeAtms;
    @JSONField(name = "total_compre_income")
    private BigDecimal[] totalCompreIncome;
    @JSONField(name = "total_compre_income_atsopc")
    private BigDecimal[] totalCompreIncomeAtsopc;
    @JSONField(name = "total_compre_income_atms")
    private BigDecimal[] totalCompreIncomeAtms;
    @JSONField(name = "othr_compre_income")
    private BigDecimal[] othrCompreIncome;
    @JSONField(name = "net_profit_after_nrgal_atsolc")
    private BigDecimal[] netProfitAfterNrgalAtsolc;
    @JSONField(name = "income_tax_expenses")
    private BigDecimal[] incomeTaxExpenses;
    @JSONField(name = "credit_impairment_loss")
    private BigDecimal[] creditImpairmentLoss;
    @JSONField(name = "revenue")
    private BigDecimal[] revenue;
    @JSONField(name = "operating_costs")
    private BigDecimal[] operatingCosts;
    @JSONField(name = "operating_cost")
    private BigDecimal[] operatingCost;
    @JSONField(name = "sales_fee")
    private BigDecimal[] salesFee;
    @JSONField(name = "manage_fee")
    private BigDecimal[] manageFee;
    @JSONField(name = "financing_expenses")
    private BigDecimal[] financingExpenses;
    @JSONField(name = "rad_cost")
    private BigDecimal[] radCost;
    @JSONField(name = "finance_cost_interest_fee")
    private BigDecimal[] financeCostInterestFee;
    @JSONField(name = "finance_cost_interest_income")
    private BigDecimal[] financeCostInterestIncome;
    @JSONField(name = "asset_disposal_income")
    private BigDecimal[] assetDisposalIncome;
    @JSONField(name = "other_income")
    private BigDecimal[] otherIncome;
    @JSONField(name = "noncurrent_assets_dispose_gain")
    private BigDecimal[] noncurrentAssetsDisposeGain;
    @JSONField(name = "noncurrent_asset_disposal_loss")
    private BigDecimal[] noncurrentAssetDisposalLoss;
    @JSONField(name = "net_profit_bi")
    private BigDecimal[] netProfitBi;
    @JSONField(name = "continous_operating_np")
    private BigDecimal[] continousOperatingNp;

    @Override
    public Long getReportDate() {
        return reportDate;
    }

    @Override
    public XQIncomeStatementDTO setReportDate(Long reportDate) {
        this.reportDate = reportDate;
        return this;
    }

    public String getReportName() {
        return reportName;
    }

    public XQIncomeStatementDTO setReportName(String reportName) {
        this.reportName = reportName;
        return this;
    }

    public Long getCtime() {
        return ctime;
    }

    public XQIncomeStatementDTO setCtime(Long ctime) {
        this.ctime = ctime;
        return this;
    }

    public BigDecimal[] getNetProfit() {
        return netProfit;
    }

    public XQIncomeStatementDTO setNetProfit(BigDecimal[] netProfit) {
        this.netProfit = netProfit;
        return this;
    }

    public BigDecimal[] getNetProfitAtsopc() {
        return netProfitAtsopc;
    }

    public XQIncomeStatementDTO setNetProfitAtsopc(BigDecimal[] netProfitAtsopc) {
        this.netProfitAtsopc = netProfitAtsopc;
        return this;
    }

    public BigDecimal[] getTotalRevenue() {
        return totalRevenue;
    }

    public XQIncomeStatementDTO setTotalRevenue(BigDecimal[] totalRevenue) {
        this.totalRevenue = totalRevenue;
        return this;
    }

    public BigDecimal[] getOp() {
        return op;
    }

    public XQIncomeStatementDTO setOp(BigDecimal[] op) {
        this.op = op;
        return this;
    }

    public BigDecimal[] getIncomeFromChgInFv() {
        return incomeFromChgInFv;
    }

    public XQIncomeStatementDTO setIncomeFromChgInFv(BigDecimal[] incomeFromChgInFv) {
        this.incomeFromChgInFv = incomeFromChgInFv;
        return this;
    }

    public BigDecimal[] getInvestIncomesFromRr() {
        return investIncomesFromRr;
    }

    public XQIncomeStatementDTO setInvestIncomesFromRr(BigDecimal[] investIncomesFromRr) {
        this.investIncomesFromRr = investIncomesFromRr;
        return this;
    }

    public BigDecimal[] getInvestIncome() {
        return investIncome;
    }

    public XQIncomeStatementDTO setInvestIncome(BigDecimal[] investIncome) {
        this.investIncome = investIncome;
        return this;
    }

    public BigDecimal[] getExchgGain() {
        return exchgGain;
    }

    public XQIncomeStatementDTO setExchgGain(BigDecimal[] exchgGain) {
        this.exchgGain = exchgGain;
        return this;
    }

    public BigDecimal[] getOperatingTaxesAndSurcharge() {
        return operatingTaxesAndSurcharge;
    }

    public XQIncomeStatementDTO setOperatingTaxesAndSurcharge(BigDecimal[] operatingTaxesAndSurcharge) {
        this.operatingTaxesAndSurcharge = operatingTaxesAndSurcharge;
        return this;
    }

    public BigDecimal[] getAssetImpairmentLoss() {
        return assetImpairmentLoss;
    }

    public XQIncomeStatementDTO setAssetImpairmentLoss(BigDecimal[] assetImpairmentLoss) {
        this.assetImpairmentLoss = assetImpairmentLoss;
        return this;
    }

    public BigDecimal[] getNonOperatingIncome() {
        return nonOperatingIncome;
    }

    public XQIncomeStatementDTO setNonOperatingIncome(BigDecimal[] nonOperatingIncome) {
        this.nonOperatingIncome = nonOperatingIncome;
        return this;
    }

    public BigDecimal[] getNonOperatingPayout() {
        return nonOperatingPayout;
    }

    public XQIncomeStatementDTO setNonOperatingPayout(BigDecimal[] nonOperatingPayout) {
        this.nonOperatingPayout = nonOperatingPayout;
        return this;
    }

    public BigDecimal[] getProfitTotalAmt() {
        return profitTotalAmt;
    }

    public XQIncomeStatementDTO setProfitTotalAmt(BigDecimal[] profitTotalAmt) {
        this.profitTotalAmt = profitTotalAmt;
        return this;
    }

    public BigDecimal[] getMinorityGal() {
        return minorityGal;
    }

    public XQIncomeStatementDTO setMinorityGal(BigDecimal[] minorityGal) {
        this.minorityGal = minorityGal;
        return this;
    }

    public BigDecimal[] getBasicEps() {
        return basicEps;
    }

    public XQIncomeStatementDTO setBasicEps(BigDecimal[] basicEps) {
        this.basicEps = basicEps;
        return this;
    }

    public BigDecimal[] getDltEarningsPerShare() {
        return dltEarningsPerShare;
    }

    public XQIncomeStatementDTO setDltEarningsPerShare(BigDecimal[] dltEarningsPerShare) {
        this.dltEarningsPerShare = dltEarningsPerShare;
        return this;
    }

    public BigDecimal[] getOthrCompreIncomeAtoopc() {
        return othrCompreIncomeAtoopc;
    }

    public XQIncomeStatementDTO setOthrCompreIncomeAtoopc(BigDecimal[] othrCompreIncomeAtoopc) {
        this.othrCompreIncomeAtoopc = othrCompreIncomeAtoopc;
        return this;
    }

    public BigDecimal[] getOthrCompreIncomeAtms() {
        return othrCompreIncomeAtms;
    }

    public XQIncomeStatementDTO setOthrCompreIncomeAtms(BigDecimal[] othrCompreIncomeAtms) {
        this.othrCompreIncomeAtms = othrCompreIncomeAtms;
        return this;
    }

    public BigDecimal[] getTotalCompreIncome() {
        return totalCompreIncome;
    }

    public XQIncomeStatementDTO setTotalCompreIncome(BigDecimal[] totalCompreIncome) {
        this.totalCompreIncome = totalCompreIncome;
        return this;
    }

    public BigDecimal[] getTotalCompreIncomeAtsopc() {
        return totalCompreIncomeAtsopc;
    }

    public XQIncomeStatementDTO setTotalCompreIncomeAtsopc(BigDecimal[] totalCompreIncomeAtsopc) {
        this.totalCompreIncomeAtsopc = totalCompreIncomeAtsopc;
        return this;
    }

    public BigDecimal[] getTotalCompreIncomeAtms() {
        return totalCompreIncomeAtms;
    }

    public XQIncomeStatementDTO setTotalCompreIncomeAtms(BigDecimal[] totalCompreIncomeAtms) {
        this.totalCompreIncomeAtms = totalCompreIncomeAtms;
        return this;
    }

    public BigDecimal[] getOthrCompreIncome() {
        return othrCompreIncome;
    }

    public XQIncomeStatementDTO setOthrCompreIncome(BigDecimal[] othrCompreIncome) {
        this.othrCompreIncome = othrCompreIncome;
        return this;
    }

    public BigDecimal[] getNetProfitAfterNrgalAtsolc() {
        return netProfitAfterNrgalAtsolc;
    }

    public XQIncomeStatementDTO setNetProfitAfterNrgalAtsolc(BigDecimal[] netProfitAfterNrgalAtsolc) {
        this.netProfitAfterNrgalAtsolc = netProfitAfterNrgalAtsolc;
        return this;
    }

    public BigDecimal[] getIncomeTaxExpenses() {
        return incomeTaxExpenses;
    }

    public XQIncomeStatementDTO setIncomeTaxExpenses(BigDecimal[] incomeTaxExpenses) {
        this.incomeTaxExpenses = incomeTaxExpenses;
        return this;
    }

    public BigDecimal[] getCreditImpairmentLoss() {
        return creditImpairmentLoss;
    }

    public XQIncomeStatementDTO setCreditImpairmentLoss(BigDecimal[] creditImpairmentLoss) {
        this.creditImpairmentLoss = creditImpairmentLoss;
        return this;
    }

    public BigDecimal[] getRevenue() {
        return revenue;
    }

    public XQIncomeStatementDTO setRevenue(BigDecimal[] revenue) {
        this.revenue = revenue;
        return this;
    }

    public BigDecimal[] getOperatingCosts() {
        return operatingCosts;
    }

    public XQIncomeStatementDTO setOperatingCosts(BigDecimal[] operatingCosts) {
        this.operatingCosts = operatingCosts;
        return this;
    }

    public BigDecimal[] getOperatingCost() {
        return operatingCost;
    }

    public XQIncomeStatementDTO setOperatingCost(BigDecimal[] operatingCost) {
        this.operatingCost = operatingCost;
        return this;
    }

    public BigDecimal[] getSalesFee() {
        return salesFee;
    }

    public XQIncomeStatementDTO setSalesFee(BigDecimal[] salesFee) {
        this.salesFee = salesFee;
        return this;
    }

    public BigDecimal[] getManageFee() {
        return manageFee;
    }

    public XQIncomeStatementDTO setManageFee(BigDecimal[] manageFee) {
        this.manageFee = manageFee;
        return this;
    }

    public BigDecimal[] getFinancingExpenses() {
        return financingExpenses;
    }

    public XQIncomeStatementDTO setFinancingExpenses(BigDecimal[] financingExpenses) {
        this.financingExpenses = financingExpenses;
        return this;
    }

    public BigDecimal[] getRadCost() {
        return radCost;
    }

    public XQIncomeStatementDTO setRadCost(BigDecimal[] radCost) {
        this.radCost = radCost;
        return this;
    }

    public BigDecimal[] getFinanceCostInterestFee() {
        return financeCostInterestFee;
    }

    public XQIncomeStatementDTO setFinanceCostInterestFee(BigDecimal[] financeCostInterestFee) {
        this.financeCostInterestFee = financeCostInterestFee;
        return this;
    }

    public BigDecimal[] getFinanceCostInterestIncome() {
        return financeCostInterestIncome;
    }

    public XQIncomeStatementDTO setFinanceCostInterestIncome(BigDecimal[] financeCostInterestIncome) {
        this.financeCostInterestIncome = financeCostInterestIncome;
        return this;
    }

    public BigDecimal[] getAssetDisposalIncome() {
        return assetDisposalIncome;
    }

    public XQIncomeStatementDTO setAssetDisposalIncome(BigDecimal[] assetDisposalIncome) {
        this.assetDisposalIncome = assetDisposalIncome;
        return this;
    }

    public BigDecimal[] getOtherIncome() {
        return otherIncome;
    }

    public XQIncomeStatementDTO setOtherIncome(BigDecimal[] otherIncome) {
        this.otherIncome = otherIncome;
        return this;
    }

    public BigDecimal[] getNoncurrentAssetsDisposeGain() {
        return noncurrentAssetsDisposeGain;
    }

    public XQIncomeStatementDTO setNoncurrentAssetsDisposeGain(BigDecimal[] noncurrentAssetsDisposeGain) {
        this.noncurrentAssetsDisposeGain = noncurrentAssetsDisposeGain;
        return this;
    }

    public BigDecimal[] getNoncurrentAssetDisposalLoss() {
        return noncurrentAssetDisposalLoss;
    }

    public XQIncomeStatementDTO setNoncurrentAssetDisposalLoss(BigDecimal[] noncurrentAssetDisposalLoss) {
        this.noncurrentAssetDisposalLoss = noncurrentAssetDisposalLoss;
        return this;
    }

    public BigDecimal[] getNetProfitBi() {
        return netProfitBi;
    }

    public XQIncomeStatementDTO setNetProfitBi(BigDecimal[] netProfitBi) {
        this.netProfitBi = netProfitBi;
        return this;
    }

    public BigDecimal[] getContinousOperatingNp() {
        return continousOperatingNp;
    }

    public XQIncomeStatementDTO setContinousOperatingNp(BigDecimal[] continousOperatingNp) {
        this.continousOperatingNp = continousOperatingNp;
        return this;
    }
}
