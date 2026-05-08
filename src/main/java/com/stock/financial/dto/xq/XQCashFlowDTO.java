package com.stock.financial.dto.xq;

import java.math.BigDecimal;

import com.alibaba.fastjson.annotation.JSONField;
import com.stock.financial.dto.BaseDTO;

public class XQCashFlowDTO extends XQBaseDTO {

    @JSONField(name = "report_date")
    private Long         reportDate;

    @JSONField(name = "report_name")
    private String       reportName;

    @JSONField(name = "ctime")
    private Long         ctime;

    @JSONField(name = "ncf_from_oa")
    private BigDecimal[] ncfFromOa;

    @JSONField(name = "ncf_from_ia")
    private BigDecimal[] ncfFromIa;

    @JSONField(name = "ncf_from_fa")
    private BigDecimal[] ncfFromFa;

    @JSONField(name = "cash_received_of_othr_oa")
    private BigDecimal[] cashReceivedOfOthrOa;

    @JSONField(name = "sub_total_of_ci_from_oa")
    private BigDecimal[] subTotalOfCiFromOa;

    @JSONField(name = "cash_paid_to_employee_etc")
    private BigDecimal[] cashPaidToEmployeeEtc;

    @JSONField(name = "payments_of_all_taxes")
    private BigDecimal[] paymentsOfAllTaxes;

    @JSONField(name = "othrcash_paid_relating_to_oa")
    private BigDecimal[] othrcashPaidRelatingToOa;

    @JSONField(name = "sub_total_of_cos_from_oa")
    private BigDecimal[] subTotalOfCosFromOa;

    @JSONField(name = "cash_received_of_dspsl_invest")
    private BigDecimal[] cashReceivedOfDspslInvest;

    @JSONField(name = "invest_income_cash_received")
    private BigDecimal[] investIncomeCashReceived;

    @JSONField(name = "net_cash_of_disposal_assets")
    private BigDecimal[] netCashOfDisposalAssets;

    @JSONField(name = "net_cash_of_disposal_branch")
    private BigDecimal[] netCashOfDisposalBranch;

    @JSONField(name = "cash_received_of_othr_ia")
    private BigDecimal[] cashReceivedOfOthrIa;

    @JSONField(name = "sub_total_of_ci_from_ia")
    private BigDecimal[] subTotalOfCiFromIa;

    @JSONField(name = "invest_paid_cash")
    private BigDecimal[] investPaidCash;

    @JSONField(name = "cash_paid_for_assets")
    private BigDecimal[] cashPaidForAssets;

    @JSONField(name = "othrcash_paid_relating_to_ia")
    private BigDecimal[] othrcashPaidRelatingToIa;

    @JSONField(name = "sub_total_of_cos_from_ia")
    private BigDecimal[] subTotalOfCosFromIa;

    @JSONField(name = "cash_received_of_absorb_invest")
    private BigDecimal[] cashReceivedOfAbsorbInvest;

    @JSONField(name = "cash_received_from_investor")
    private BigDecimal[] cashReceivedFromInvestor;

    @JSONField(name = "cash_received_from_bond_issue")
    private BigDecimal[] cashReceivedFromBondIssue;

    @JSONField(name = "cash_received_of_borrowing")
    private BigDecimal[] cashReceivedOfBorrowing;

    @JSONField(name = "cash_received_of_othr_fa")
    private BigDecimal[] cashReceivedOfOthrFa;

    @JSONField(name = "sub_total_of_ci_from_fa")
    private BigDecimal[] subTotalOfCiFromFa;

    @JSONField(name = "cash_pay_for_debt")
    private BigDecimal[] cashPayForDebt;

    @JSONField(name = "cash_paid_of_distribution")
    private BigDecimal[] cashPaidOfDistribution;

    @JSONField(name = "branch_paid_to_minority_holder")
    private BigDecimal[] branchPaidToMinorityHolder;

    @JSONField(name = "othrcash_paid_relating_to_fa")
    private BigDecimal[] othrcashPaidRelatingToFa;

    @JSONField(name = "sub_total_of_cos_from_fa")
    private BigDecimal[] subTotalOfCosFromFa;

    @JSONField(name = "effect_of_exchange_chg_on_cce")
    private BigDecimal[] effectOfExchangeChgOnCce;

    @JSONField(name = "net_increase_in_cce")
    private BigDecimal[] netIncreaseInCce;

    @JSONField(name = "initial_balance_of_cce")
    private BigDecimal[] initialBalanceOfCce;

    @JSONField(name = "final_balance_of_cce")
    private BigDecimal[] finalBalanceOfCce;

    @JSONField(name = "cash_received_of_sales_service")
    private BigDecimal[] cashReceivedOfSalesService;

    @JSONField(name = "refund_of_tax_and_levies")
    private BigDecimal[] refundOfTaxAndLevies;

    @JSONField(name = "goods_buy_and_service_cash_pay")
    private BigDecimal[] goodsBuyAndServiceCashPay;

    @JSONField(name = "net_cash_amt_from_branch")
    private BigDecimal[] netCashAmtFromBranch;

    public Long getReportDate() {
        return reportDate;
    }

    public XQCashFlowDTO setReportDate(Long reportDate) {
        this.reportDate = reportDate;
        return this;
    }

    public String getReportName() {
        return reportName;
    }

    public XQCashFlowDTO setReportName(String reportName) {
        this.reportName = reportName;
        return this;
    }

    public Long getCtime() {
        return ctime;
    }

    public XQCashFlowDTO setCtime(Long ctime) {
        this.ctime = ctime;
        return this;
    }

    public BigDecimal[] getNcfFromOa() {
        return ncfFromOa;
    }

    public XQCashFlowDTO setNcfFromOa(BigDecimal[] ncfFromOa) {
        this.ncfFromOa = ncfFromOa;
        return this;
    }

    public BigDecimal[] getNcfFromIa() {
        return ncfFromIa;
    }

    public XQCashFlowDTO setNcfFromIa(BigDecimal[] ncfFromIa) {
        this.ncfFromIa = ncfFromIa;
        return this;
    }

    public BigDecimal[] getNcfFromFa() {
        return ncfFromFa;
    }

    public XQCashFlowDTO setNcfFromFa(BigDecimal[] ncfFromFa) {
        this.ncfFromFa = ncfFromFa;
        return this;
    }

    public BigDecimal[] getCashReceivedOfOthrOa() {
        return cashReceivedOfOthrOa;
    }

    public XQCashFlowDTO setCashReceivedOfOthrOa(BigDecimal[] cashReceivedOfOthrOa) {
        this.cashReceivedOfOthrOa = cashReceivedOfOthrOa;
        return this;
    }

    public BigDecimal[] getSubTotalOfCiFromOa() {
        return subTotalOfCiFromOa;
    }

    public XQCashFlowDTO setSubTotalOfCiFromOa(BigDecimal[] subTotalOfCiFromOa) {
        this.subTotalOfCiFromOa = subTotalOfCiFromOa;
        return this;
    }

    public BigDecimal[] getCashPaidToEmployeeEtc() {
        return cashPaidToEmployeeEtc;
    }

    public XQCashFlowDTO setCashPaidToEmployeeEtc(BigDecimal[] cashPaidToEmployeeEtc) {
        this.cashPaidToEmployeeEtc = cashPaidToEmployeeEtc;
        return this;
    }

    public BigDecimal[] getPaymentsOfAllTaxes() {
        return paymentsOfAllTaxes;
    }

    public XQCashFlowDTO setPaymentsOfAllTaxes(BigDecimal[] paymentsOfAllTaxes) {
        this.paymentsOfAllTaxes = paymentsOfAllTaxes;
        return this;
    }

    public BigDecimal[] getOthrcashPaidRelatingToOa() {
        return othrcashPaidRelatingToOa;
    }

    public XQCashFlowDTO setOthrcashPaidRelatingToOa(BigDecimal[] othrcashPaidRelatingToOa) {
        this.othrcashPaidRelatingToOa = othrcashPaidRelatingToOa;
        return this;
    }

    public BigDecimal[] getSubTotalOfCosFromOa() {
        return subTotalOfCosFromOa;
    }

    public XQCashFlowDTO setSubTotalOfCosFromOa(BigDecimal[] subTotalOfCosFromOa) {
        this.subTotalOfCosFromOa = subTotalOfCosFromOa;
        return this;
    }

    public BigDecimal[] getCashReceivedOfDspslInvest() {
        return cashReceivedOfDspslInvest;
    }

    public XQCashFlowDTO setCashReceivedOfDspslInvest(BigDecimal[] cashReceivedOfDspslInvest) {
        this.cashReceivedOfDspslInvest = cashReceivedOfDspslInvest;
        return this;
    }

    public BigDecimal[] getInvestIncomeCashReceived() {
        return investIncomeCashReceived;
    }

    public XQCashFlowDTO setInvestIncomeCashReceived(BigDecimal[] investIncomeCashReceived) {
        this.investIncomeCashReceived = investIncomeCashReceived;
        return this;
    }

    public BigDecimal[] getNetCashOfDisposalAssets() {
        return netCashOfDisposalAssets;
    }

    public XQCashFlowDTO setNetCashOfDisposalAssets(BigDecimal[] netCashOfDisposalAssets) {
        this.netCashOfDisposalAssets = netCashOfDisposalAssets;
        return this;
    }

    public BigDecimal[] getNetCashOfDisposalBranch() {
        return netCashOfDisposalBranch;
    }

    public XQCashFlowDTO setNetCashOfDisposalBranch(BigDecimal[] netCashOfDisposalBranch) {
        this.netCashOfDisposalBranch = netCashOfDisposalBranch;
        return this;
    }

    public BigDecimal[] getCashReceivedOfOthrIa() {
        return cashReceivedOfOthrIa;
    }

    public XQCashFlowDTO setCashReceivedOfOthrIa(BigDecimal[] cashReceivedOfOthrIa) {
        this.cashReceivedOfOthrIa = cashReceivedOfOthrIa;
        return this;
    }

    public BigDecimal[] getSubTotalOfCiFromIa() {
        return subTotalOfCiFromIa;
    }

    public XQCashFlowDTO setSubTotalOfCiFromIa(BigDecimal[] subTotalOfCiFromIa) {
        this.subTotalOfCiFromIa = subTotalOfCiFromIa;
        return this;
    }

    public BigDecimal[] getInvestPaidCash() {
        return investPaidCash;
    }

    public XQCashFlowDTO setInvestPaidCash(BigDecimal[] investPaidCash) {
        this.investPaidCash = investPaidCash;
        return this;
    }

    public BigDecimal[] getCashPaidForAssets() {
        return cashPaidForAssets;
    }

    public XQCashFlowDTO setCashPaidForAssets(BigDecimal[] cashPaidForAssets) {
        this.cashPaidForAssets = cashPaidForAssets;
        return this;
    }

    public BigDecimal[] getOthrcashPaidRelatingToIa() {
        return othrcashPaidRelatingToIa;
    }

    public XQCashFlowDTO setOthrcashPaidRelatingToIa(BigDecimal[] othrcashPaidRelatingToIa) {
        this.othrcashPaidRelatingToIa = othrcashPaidRelatingToIa;
        return this;
    }

    public BigDecimal[] getSubTotalOfCosFromIa() {
        return subTotalOfCosFromIa;
    }

    public XQCashFlowDTO setSubTotalOfCosFromIa(BigDecimal[] subTotalOfCosFromIa) {
        this.subTotalOfCosFromIa = subTotalOfCosFromIa;
        return this;
    }

    public BigDecimal[] getCashReceivedOfAbsorbInvest() {
        return cashReceivedOfAbsorbInvest;
    }

    public XQCashFlowDTO setCashReceivedOfAbsorbInvest(BigDecimal[] cashReceivedOfAbsorbInvest) {
        this.cashReceivedOfAbsorbInvest = cashReceivedOfAbsorbInvest;
        return this;
    }

    public BigDecimal[] getCashReceivedFromInvestor() {
        return cashReceivedFromInvestor;
    }

    public XQCashFlowDTO setCashReceivedFromInvestor(BigDecimal[] cashReceivedFromInvestor) {
        this.cashReceivedFromInvestor = cashReceivedFromInvestor;
        return this;
    }

    public BigDecimal[] getCashReceivedFromBondIssue() {
        return cashReceivedFromBondIssue;
    }

    public XQCashFlowDTO setCashReceivedFromBondIssue(BigDecimal[] cashReceivedFromBondIssue) {
        this.cashReceivedFromBondIssue = cashReceivedFromBondIssue;
        return this;
    }

    public BigDecimal[] getCashReceivedOfBorrowing() {
        return cashReceivedOfBorrowing;
    }

    public XQCashFlowDTO setCashReceivedOfBorrowing(BigDecimal[] cashReceivedOfBorrowing) {
        this.cashReceivedOfBorrowing = cashReceivedOfBorrowing;
        return this;
    }

    public BigDecimal[] getCashReceivedOfOthrFa() {
        return cashReceivedOfOthrFa;
    }

    public XQCashFlowDTO setCashReceivedOfOthrFa(BigDecimal[] cashReceivedOfOthrFa) {
        this.cashReceivedOfOthrFa = cashReceivedOfOthrFa;
        return this;
    }

    public BigDecimal[] getSubTotalOfCiFromFa() {
        return subTotalOfCiFromFa;
    }

    public XQCashFlowDTO setSubTotalOfCiFromFa(BigDecimal[] subTotalOfCiFromFa) {
        this.subTotalOfCiFromFa = subTotalOfCiFromFa;
        return this;
    }

    public BigDecimal[] getCashPayForDebt() {
        return cashPayForDebt;
    }

    public XQCashFlowDTO setCashPayForDebt(BigDecimal[] cashPayForDebt) {
        this.cashPayForDebt = cashPayForDebt;
        return this;
    }

    public BigDecimal[] getCashPaidOfDistribution() {
        return cashPaidOfDistribution;
    }

    public XQCashFlowDTO setCashPaidOfDistribution(BigDecimal[] cashPaidOfDistribution) {
        this.cashPaidOfDistribution = cashPaidOfDistribution;
        return this;
    }

    public BigDecimal[] getBranchPaidToMinorityHolder() {
        return branchPaidToMinorityHolder;
    }

    public XQCashFlowDTO setBranchPaidToMinorityHolder(BigDecimal[] branchPaidToMinorityHolder) {
        this.branchPaidToMinorityHolder = branchPaidToMinorityHolder;
        return this;
    }

    public BigDecimal[] getOthrcashPaidRelatingToFa() {
        return othrcashPaidRelatingToFa;
    }

    public XQCashFlowDTO setOthrcashPaidRelatingToFa(BigDecimal[] othrcashPaidRelatingToFa) {
        this.othrcashPaidRelatingToFa = othrcashPaidRelatingToFa;
        return this;
    }

    public BigDecimal[] getSubTotalOfCosFromFa() {
        return subTotalOfCosFromFa;
    }

    public XQCashFlowDTO setSubTotalOfCosFromFa(BigDecimal[] subTotalOfCosFromFa) {
        this.subTotalOfCosFromFa = subTotalOfCosFromFa;
        return this;
    }

    public BigDecimal[] getEffectOfExchangeChgOnCce() {
        return effectOfExchangeChgOnCce;
    }

    public XQCashFlowDTO setEffectOfExchangeChgOnCce(BigDecimal[] effectOfExchangeChgOnCce) {
        this.effectOfExchangeChgOnCce = effectOfExchangeChgOnCce;
        return this;
    }

    public BigDecimal[] getNetIncreaseInCce() {
        return netIncreaseInCce;
    }

    public XQCashFlowDTO setNetIncreaseInCce(BigDecimal[] netIncreaseInCce) {
        this.netIncreaseInCce = netIncreaseInCce;
        return this;
    }

    public BigDecimal[] getInitialBalanceOfCce() {
        return initialBalanceOfCce;
    }

    public XQCashFlowDTO setInitialBalanceOfCce(BigDecimal[] initialBalanceOfCce) {
        this.initialBalanceOfCce = initialBalanceOfCce;
        return this;
    }

    public BigDecimal[] getFinalBalanceOfCce() {
        return finalBalanceOfCce;
    }

    public XQCashFlowDTO setFinalBalanceOfCce(BigDecimal[] finalBalanceOfCce) {
        this.finalBalanceOfCce = finalBalanceOfCce;
        return this;
    }

    public BigDecimal[] getCashReceivedOfSalesService() {
        return cashReceivedOfSalesService;
    }

    public XQCashFlowDTO setCashReceivedOfSalesService(BigDecimal[] cashReceivedOfSalesService) {
        this.cashReceivedOfSalesService = cashReceivedOfSalesService;
        return this;
    }

    public BigDecimal[] getRefundOfTaxAndLevies() {
        return refundOfTaxAndLevies;
    }

    public XQCashFlowDTO setRefundOfTaxAndLevies(BigDecimal[] refundOfTaxAndLevies) {
        this.refundOfTaxAndLevies = refundOfTaxAndLevies;
        return this;
    }

    public BigDecimal[] getGoodsBuyAndServiceCashPay() {
        return goodsBuyAndServiceCashPay;
    }

    public XQCashFlowDTO setGoodsBuyAndServiceCashPay(BigDecimal[] goodsBuyAndServiceCashPay) {
        this.goodsBuyAndServiceCashPay = goodsBuyAndServiceCashPay;
        return this;
    }

    public BigDecimal[] getNetCashAmtFromBranch() {
        return netCashAmtFromBranch;
    }

    public XQCashFlowDTO setNetCashAmtFromBranch(BigDecimal[] netCashAmtFromBranch) {
        this.netCashAmtFromBranch = netCashAmtFromBranch;
        return this;
    }
}
