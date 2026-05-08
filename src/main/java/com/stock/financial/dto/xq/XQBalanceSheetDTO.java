package com.stock.financial.dto.xq;

import java.math.BigDecimal;

import com.alibaba.fastjson.annotation.JSONField;
import com.stock.financial.dto.BaseDTO;

public class XQBalanceSheetDTO extends XQBaseDTO {

    @JSONField(name = "report_date")
    private Long         reportDate;

    @JSONField(name = "report_name")
    private String       reportName;

    private String       ctime;

    @JSONField(name = "total_assets")
    private BigDecimal[] totalAssets;

    @JSONField(name = "total_liab")
    private BigDecimal[] totalLiab;

    @JSONField(name = "asset_liab_ratio")
    private BigDecimal[] assetLiabRatio;

    @JSONField(name = "total_quity_atsopc")
    private BigDecimal[] totalQuityAtsopc;

    @JSONField(name = "tradable_fnncl_assets")
    private BigDecimal[] tradableFnnclAssets;

    @JSONField(name = "interest_receivable")
    private BigDecimal[] interestReceivable;

    @JSONField(name = "saleable_finacial_assets")
    private BigDecimal[] saleableFinacialAssets;

    @JSONField(name = "held_to_maturity_invest")
    private BigDecimal[] heldToMaturityInvest;

    @JSONField(name = "fixed_asset")
    private BigDecimal[] fixedAsset;

    @JSONField(name = "intangible_assets")
    private BigDecimal[] intangibleAssets;

    @JSONField(name = "construction_in_process")
    private BigDecimal[] constructionInProcess;

    @JSONField(name = "dt_assets")
    private BigDecimal[] dtAssets;

    @JSONField(name = "tradable_fnncl_liab")
    private BigDecimal[] tradableFnnclLiab;

    @JSONField(name = "payroll_payable")
    private BigDecimal[] payrollPayable;

    @JSONField(name = "tax_payable")
    private BigDecimal[] taxPayable;

    @JSONField(name = "estimated_liab")
    private BigDecimal[] estimatedLiab;

    @JSONField(name = "dt_liab")
    private BigDecimal[] dtLiab;

    @JSONField(name = "bond_payable")
    private BigDecimal[] bondPayable;

    @JSONField(name = "shares")
    private BigDecimal[] shares;

    @JSONField(name = "capital_reserve")
    private BigDecimal[] capitalReserve;

    @JSONField(name = "earned_surplus")
    private BigDecimal[] earnedSurplus;

    @JSONField(name = "undstrbtd_profit")
    private BigDecimal[] undstrbtdProfit;

    @JSONField(name = "minority_equity")
    private BigDecimal[] minorityEquity;

    @JSONField(name = "total_holders_equity")
    private BigDecimal[] totalHoldersEquity;

    @JSONField(name = "total_liab_and_holders_equity")
    private BigDecimal[] totalLiabAndHoldersEquity;

    @JSONField(name = "lt_equity_invest")
    private BigDecimal[] ltEquityInvest;

    @JSONField(name = "derivative_fnncl_liab")
    private BigDecimal[] derivativeFnnclLiab;

    @JSONField(name = "general_risk_provision")
    private BigDecimal[] generalRiskProvision;

    @JSONField(name = "frgn_currency_convert_diff")
    private BigDecimal[] frgnCurrencyConvertDiff;

    @JSONField(name = "goodwill")
    private BigDecimal[] goodwill;

    @JSONField(name = "invest_property")
    private BigDecimal[] investProperty;

    @JSONField(name = "interest_payable")
    private BigDecimal[] interestPayable;

    @JSONField(name = "treasury_stock")
    private BigDecimal[] treasuryStock;

    @JSONField(name = "othr_compre_income")
    private BigDecimal[] othrCompreIncome;

    @JSONField(name = "othr_equity_instruments")
    private BigDecimal[] othrEquityInstruments;

    @JSONField(name = "currency_funds")
    private BigDecimal[] currencyFunds;

    /** Notes receivable */
    @JSONField(name = "bills_receivable")
    private BigDecimal[] billsReceivable;

    @JSONField(name = "account_receivable")
    private BigDecimal[] accountReceivable;

    @JSONField(name = "pre_payment")
    private BigDecimal[] prePayment;

    @JSONField(name = "dividend_receivable")
    private BigDecimal[] dividendReceivable;

    @JSONField(name = "othr_receivables")
    private BigDecimal[] othrReceivables;

    @JSONField(name = "inventory")
    private BigDecimal[] inventory;

    @JSONField(name = "nca_due_within_one_year")
    private BigDecimal[] ncaDueWithinOneYear;

    @JSONField(name = "othr_current_assets")
    private BigDecimal[] othrCurrentAssets;

    @JSONField(name = "current_assets_si")
    private BigDecimal[] currentAssetsSi;

    @JSONField(name = "total_current_assets")
    private BigDecimal[] totalCurrentAssets;

    @JSONField(name = "lt_receivable")
    private BigDecimal[] ltReceivable;

    @JSONField(name = "dev_expenditure")
    private BigDecimal[] devExpenditure;

    @JSONField(name = "lt_deferred_expense")
    private BigDecimal[] ltDeferredExpense;

    @JSONField(name = "othr_noncurrent_assets")
    private BigDecimal[] othrNoncurrentAssets;

    @JSONField(name = "noncurrent_assets_si")
    private BigDecimal[] noncurrentAssetsSi;

    @JSONField(name = "total_noncurrent_assets")
    private BigDecimal[] totalNoncurrentAssets;

    @JSONField(name = "st_loan")
    private BigDecimal[] stLoan;

    @JSONField(name = "bill_payable")
    private BigDecimal[] billPayable;

    @JSONField(name = "accounts_payable")
    private BigDecimal[] accountsPayable;

    @JSONField(name = "pre_receivable")
    private BigDecimal[] preReceivable;

    @JSONField(name = "dividend_payable")
    private BigDecimal[] dividendPayable;

    @JSONField(name = "othr_payables")
    private BigDecimal[] othrPayables;

    @JSONField(name = "noncurrent_liab_due_in1y")
    private BigDecimal[] noncurrentLiabDueIn1y;

    @JSONField(name = "current_liab_si")
    private BigDecimal[] currentLiabSi;

    @JSONField(name = "total_current_liab")
    private BigDecimal[] totalCurrentLiab;

    @JSONField(name = "lt_loan")
    private BigDecimal[] ltLoan;

    @JSONField(name = "lt_payable")
    private BigDecimal[] ltPayable;

    @JSONField(name = "special_payable")
    private BigDecimal[] specialPayable;

    @JSONField(name = "othr_non_current_liab")
    private BigDecimal[] othrNonCurrentLiab;

    @JSONField(name = "noncurrent_liab_si")
    private BigDecimal[] noncurrentLiabSi;

    @JSONField(name = "total_noncurrent_liab")
    private BigDecimal[] totalNoncurrentLiab;

    @JSONField(name = "salable_financial_assets")
    private BigDecimal[] salableFinancialAssets;

    @JSONField(name = "othr_current_liab")
    private BigDecimal[] othrCurrentLiab;

    @JSONField(name = "ar_and_br")
    private BigDecimal[] arAndBr;

    @JSONField(name = "contractual_assets")
    private BigDecimal[] contractualAssets;

    @JSONField(name = "bp_and_ap")
    private BigDecimal[] bpAndAp;

    @JSONField(name = "contract_liabilities")
    private BigDecimal[] contractLiabilities;

    @JSONField(name = "to_sale_asset")
    private BigDecimal[] toSaleAsset;

    @JSONField(name = "other_eq_ins_invest")
    private BigDecimal[] otherEqInsInvest;

    @JSONField(name = "other_illiquid_fnncl_assets")
    private BigDecimal[] otherIlliquidFnnclAssets;

    @JSONField(name = "fixed_asset_sum")
    private BigDecimal[] fixedAssetSum;

    @JSONField(name = "fixed_assets_disposal")
    private BigDecimal[] fixedAssetsDisposal;

    @JSONField(name = "construction_in_process_sum")
    private BigDecimal[] constructionInProcessSum;

    @JSONField(name = "project_goods_and_material")
    private BigDecimal[] projectGoodsAndMaterial;

    @JSONField(name = "productive_biological_assets")
    private BigDecimal[] productiveBiologicalAssets;

    @JSONField(name = "oil_and_gas_asset")
    private BigDecimal[] oilAndGasAsset;

    @JSONField(name = "to_sale_debt")
    private BigDecimal[] toSaleDebt;

    @JSONField(name = "lt_payable_sum")
    private BigDecimal[] ltPayableSum;

    @JSONField(name = "noncurrent_liab_di")
    private BigDecimal[] noncurrentLiabDi;

    @JSONField(name = "perpetual_bond")
    private BigDecimal[] perpetualBond;

    @JSONField(name = "special_reserve")
    private BigDecimal[] specialReserve;

    public Long getReportDate() {
        return reportDate;
    }

    public XQBalanceSheetDTO setReportDate(Long reportDate) {
        this.reportDate = reportDate;
        return this;
    }

    public String getReportName() {
        return reportName;
    }

    public XQBalanceSheetDTO setReportName(String reportName) {
        this.reportName = reportName;
        return this;
    }

    public String getCtime() {
        return ctime;
    }

    public XQBalanceSheetDTO setCtime(String ctime) {
        this.ctime = ctime;
        return this;
    }

    public BigDecimal[] getTotalAssets() {
        return totalAssets;
    }

    public XQBalanceSheetDTO setTotalAssets(BigDecimal[] totalAssets) {
        this.totalAssets = totalAssets;
        return this;
    }

    public BigDecimal[] getTotalLiab() {
        return totalLiab;
    }

    public XQBalanceSheetDTO setTotalLiab(BigDecimal[] totalLiab) {
        this.totalLiab = totalLiab;
        return this;
    }

    public BigDecimal[] getAssetLiabRatio() {
        return assetLiabRatio;
    }

    public XQBalanceSheetDTO setAssetLiabRatio(BigDecimal[] assetLiabRatio) {
        this.assetLiabRatio = assetLiabRatio;
        return this;
    }

    public BigDecimal[] getTotalQuityAtsopc() {
        return totalQuityAtsopc;
    }

    public XQBalanceSheetDTO setTotalQuityAtsopc(BigDecimal[] totalQuityAtsopc) {
        this.totalQuityAtsopc = totalQuityAtsopc;
        return this;
    }

    public BigDecimal[] getTradableFnnclAssets() {
        return tradableFnnclAssets;
    }

    public XQBalanceSheetDTO setTradableFnnclAssets(BigDecimal[] tradableFnnclAssets) {
        this.tradableFnnclAssets = tradableFnnclAssets;
        return this;
    }

    public BigDecimal[] getInterestReceivable() {
        return interestReceivable;
    }

    public XQBalanceSheetDTO setInterestReceivable(BigDecimal[] interestReceivable) {
        this.interestReceivable = interestReceivable;
        return this;
    }

    public BigDecimal[] getSaleableFinacialAssets() {
        return saleableFinacialAssets;
    }

    public XQBalanceSheetDTO setSaleableFinacialAssets(BigDecimal[] saleableFinacialAssets) {
        this.saleableFinacialAssets = saleableFinacialAssets;
        return this;
    }

    public BigDecimal[] getHeldToMaturityInvest() {
        return heldToMaturityInvest;
    }

    public XQBalanceSheetDTO setHeldToMaturityInvest(BigDecimal[] heldToMaturityInvest) {
        this.heldToMaturityInvest = heldToMaturityInvest;
        return this;
    }

    public BigDecimal[] getFixedAsset() {
        return fixedAsset;
    }

    public XQBalanceSheetDTO setFixedAsset(BigDecimal[] fixedAsset) {
        this.fixedAsset = fixedAsset;
        return this;
    }

    public BigDecimal[] getIntangibleAssets() {
        return intangibleAssets;
    }

    public XQBalanceSheetDTO setIntangibleAssets(BigDecimal[] intangibleAssets) {
        this.intangibleAssets = intangibleAssets;
        return this;
    }

    public BigDecimal[] getConstructionInProcess() {
        return constructionInProcess;
    }

    public XQBalanceSheetDTO setConstructionInProcess(BigDecimal[] constructionInProcess) {
        this.constructionInProcess = constructionInProcess;
        return this;
    }

    public BigDecimal[] getDtAssets() {
        return dtAssets;
    }

    public XQBalanceSheetDTO setDtAssets(BigDecimal[] dtAssets) {
        this.dtAssets = dtAssets;
        return this;
    }

    public BigDecimal[] getTradableFnnclLiab() {
        return tradableFnnclLiab;
    }

    public XQBalanceSheetDTO setTradableFnnclLiab(BigDecimal[] tradableFnnclLiab) {
        this.tradableFnnclLiab = tradableFnnclLiab;
        return this;
    }

    public BigDecimal[] getPayrollPayable() {
        return payrollPayable;
    }

    public XQBalanceSheetDTO setPayrollPayable(BigDecimal[] payrollPayable) {
        this.payrollPayable = payrollPayable;
        return this;
    }

    public BigDecimal[] getTaxPayable() {
        return taxPayable;
    }

    public XQBalanceSheetDTO setTaxPayable(BigDecimal[] taxPayable) {
        this.taxPayable = taxPayable;
        return this;
    }

    public BigDecimal[] getEstimatedLiab() {
        return estimatedLiab;
    }

    public XQBalanceSheetDTO setEstimatedLiab(BigDecimal[] estimatedLiab) {
        this.estimatedLiab = estimatedLiab;
        return this;
    }

    public BigDecimal[] getDtLiab() {
        return dtLiab;
    }

    public XQBalanceSheetDTO setDtLiab(BigDecimal[] dtLiab) {
        this.dtLiab = dtLiab;
        return this;
    }

    public BigDecimal[] getBondPayable() {
        return bondPayable;
    }

    public XQBalanceSheetDTO setBondPayable(BigDecimal[] bondPayable) {
        this.bondPayable = bondPayable;
        return this;
    }

    public BigDecimal[] getShares() {
        return shares;
    }

    public XQBalanceSheetDTO setShares(BigDecimal[] shares) {
        this.shares = shares;
        return this;
    }

    public BigDecimal[] getCapitalReserve() {
        return capitalReserve;
    }

    public XQBalanceSheetDTO setCapitalReserve(BigDecimal[] capitalReserve) {
        this.capitalReserve = capitalReserve;
        return this;
    }

    public BigDecimal[] getEarnedSurplus() {
        return earnedSurplus;
    }

    public XQBalanceSheetDTO setEarnedSurplus(BigDecimal[] earnedSurplus) {
        this.earnedSurplus = earnedSurplus;
        return this;
    }

    public BigDecimal[] getUndstrbtdProfit() {
        return undstrbtdProfit;
    }

    public XQBalanceSheetDTO setUndstrbtdProfit(BigDecimal[] undstrbtdProfit) {
        this.undstrbtdProfit = undstrbtdProfit;
        return this;
    }

    public BigDecimal[] getMinorityEquity() {
        return minorityEquity;
    }

    public XQBalanceSheetDTO setMinorityEquity(BigDecimal[] minorityEquity) {
        this.minorityEquity = minorityEquity;
        return this;
    }

    public BigDecimal[] getTotalHoldersEquity() {
        return totalHoldersEquity;
    }

    public XQBalanceSheetDTO setTotalHoldersEquity(BigDecimal[] totalHoldersEquity) {
        this.totalHoldersEquity = totalHoldersEquity;
        return this;
    }

    public BigDecimal[] getTotalLiabAndHoldersEquity() {
        return totalLiabAndHoldersEquity;
    }

    public XQBalanceSheetDTO setTotalLiabAndHoldersEquity(BigDecimal[] totalLiabAndHoldersEquity) {
        this.totalLiabAndHoldersEquity = totalLiabAndHoldersEquity;
        return this;
    }

    public BigDecimal[] getLtEquityInvest() {
        return ltEquityInvest;
    }

    public XQBalanceSheetDTO setLtEquityInvest(BigDecimal[] ltEquityInvest) {
        this.ltEquityInvest = ltEquityInvest;
        return this;
    }

    public BigDecimal[] getDerivativeFnnclLiab() {
        return derivativeFnnclLiab;
    }

    public XQBalanceSheetDTO setDerivativeFnnclLiab(BigDecimal[] derivativeFnnclLiab) {
        this.derivativeFnnclLiab = derivativeFnnclLiab;
        return this;
    }

    public BigDecimal[] getGeneralRiskProvision() {
        return generalRiskProvision;
    }

    public XQBalanceSheetDTO setGeneralRiskProvision(BigDecimal[] generalRiskProvision) {
        this.generalRiskProvision = generalRiskProvision;
        return this;
    }

    public BigDecimal[] getFrgnCurrencyConvertDiff() {
        return frgnCurrencyConvertDiff;
    }

    public XQBalanceSheetDTO setFrgnCurrencyConvertDiff(BigDecimal[] frgnCurrencyConvertDiff) {
        this.frgnCurrencyConvertDiff = frgnCurrencyConvertDiff;
        return this;
    }

    public BigDecimal[] getGoodwill() {
        return goodwill;
    }

    public XQBalanceSheetDTO setGoodwill(BigDecimal[] goodwill) {
        this.goodwill = goodwill;
        return this;
    }

    public BigDecimal[] getInvestProperty() {
        return investProperty;
    }

    public XQBalanceSheetDTO setInvestProperty(BigDecimal[] investProperty) {
        this.investProperty = investProperty;
        return this;
    }

    public BigDecimal[] getInterestPayable() {
        return interestPayable;
    }

    public XQBalanceSheetDTO setInterestPayable(BigDecimal[] interestPayable) {
        this.interestPayable = interestPayable;
        return this;
    }

    public BigDecimal[] getTreasuryStock() {
        return treasuryStock;
    }

    public XQBalanceSheetDTO setTreasuryStock(BigDecimal[] treasuryStock) {
        this.treasuryStock = treasuryStock;
        return this;
    }

    public BigDecimal[] getOthrCompreIncome() {
        return othrCompreIncome;
    }

    public XQBalanceSheetDTO setOthrCompreIncome(BigDecimal[] othrCompreIncome) {
        this.othrCompreIncome = othrCompreIncome;
        return this;
    }

    public BigDecimal[] getOthrEquityInstruments() {
        return othrEquityInstruments;
    }

    public XQBalanceSheetDTO setOthrEquityInstruments(BigDecimal[] othrEquityInstruments) {
        this.othrEquityInstruments = othrEquityInstruments;
        return this;
    }

    public BigDecimal[] getCurrencyFunds() {
        if (currencyFunds == null) {
            return new BigDecimal[] { BigDecimal.ZERO, BigDecimal.ZERO };
        }
        return currencyFunds;
    }

    public XQBalanceSheetDTO setCurrencyFunds(BigDecimal[] currencyFunds) {
        this.currencyFunds = currencyFunds;
        return this;
    }

    public BigDecimal[] getBillsReceivable() {
        return billsReceivable;
    }

    public XQBalanceSheetDTO setBillsReceivable(BigDecimal[] billsReceivable) {
        this.billsReceivable = billsReceivable;
        return this;
    }

    public BigDecimal[] getAccountReceivable() {
        return accountReceivable;
    }

    public XQBalanceSheetDTO setAccountReceivable(BigDecimal[] accountReceivable) {
        this.accountReceivable = accountReceivable;
        return this;
    }

    public BigDecimal[] getPrePayment() {
        return prePayment;
    }

    public XQBalanceSheetDTO setPrePayment(BigDecimal[] prePayment) {
        this.prePayment = prePayment;
        return this;
    }

    public BigDecimal[] getDividendReceivable() {
        return dividendReceivable;
    }

    public XQBalanceSheetDTO setDividendReceivable(BigDecimal[] dividendReceivable) {
        this.dividendReceivable = dividendReceivable;
        return this;
    }

    public BigDecimal[] getOthrReceivables() {
        return othrReceivables;
    }

    public XQBalanceSheetDTO setOthrReceivables(BigDecimal[] othrReceivables) {
        this.othrReceivables = othrReceivables;
        return this;
    }

    public BigDecimal[] getInventory() {
        return inventory;
    }

    public XQBalanceSheetDTO setInventory(BigDecimal[] inventory) {
        this.inventory = inventory;
        return this;
    }

    public BigDecimal[] getNcaDueWithinOneYear() {
        return ncaDueWithinOneYear;
    }

    public XQBalanceSheetDTO setNcaDueWithinOneYear(BigDecimal[] ncaDueWithinOneYear) {
        this.ncaDueWithinOneYear = ncaDueWithinOneYear;
        return this;
    }

    public BigDecimal[] getOthrCurrentAssets() {
        return othrCurrentAssets;
    }

    public XQBalanceSheetDTO setOthrCurrentAssets(BigDecimal[] othrCurrentAssets) {
        this.othrCurrentAssets = othrCurrentAssets;
        return this;
    }

    public BigDecimal[] getCurrentAssetsSi() {
        return currentAssetsSi;
    }

    public XQBalanceSheetDTO setCurrentAssetsSi(BigDecimal[] currentAssetsSi) {
        this.currentAssetsSi = currentAssetsSi;
        return this;
    }

    public BigDecimal[] getTotalCurrentAssets() {
        return totalCurrentAssets;
    }

    public XQBalanceSheetDTO setTotalCurrentAssets(BigDecimal[] totalCurrentAssets) {
        this.totalCurrentAssets = totalCurrentAssets;
        return this;
    }

    public BigDecimal[] getLtReceivable() {
        return ltReceivable;
    }

    public XQBalanceSheetDTO setLtReceivable(BigDecimal[] ltReceivable) {
        this.ltReceivable = ltReceivable;
        return this;
    }

    public BigDecimal[] getDevExpenditure() {
        return devExpenditure;
    }

    public XQBalanceSheetDTO setDevExpenditure(BigDecimal[] devExpenditure) {
        this.devExpenditure = devExpenditure;
        return this;
    }

    public BigDecimal[] getLtDeferredExpense() {
        return ltDeferredExpense;
    }

    public XQBalanceSheetDTO setLtDeferredExpense(BigDecimal[] ltDeferredExpense) {
        this.ltDeferredExpense = ltDeferredExpense;
        return this;
    }

    public BigDecimal[] getOthrNoncurrentAssets() {
        return othrNoncurrentAssets;
    }

    public XQBalanceSheetDTO setOthrNoncurrentAssets(BigDecimal[] othrNoncurrentAssets) {
        this.othrNoncurrentAssets = othrNoncurrentAssets;
        return this;
    }

    public BigDecimal[] getNoncurrentAssetsSi() {
        return noncurrentAssetsSi;
    }

    public XQBalanceSheetDTO setNoncurrentAssetsSi(BigDecimal[] noncurrentAssetsSi) {
        this.noncurrentAssetsSi = noncurrentAssetsSi;
        return this;
    }

    public BigDecimal[] getTotalNoncurrentAssets() {
        return totalNoncurrentAssets;
    }

    public XQBalanceSheetDTO setTotalNoncurrentAssets(BigDecimal[] totalNoncurrentAssets) {
        this.totalNoncurrentAssets = totalNoncurrentAssets;
        return this;
    }

    public BigDecimal[] getStLoan() {
        return stLoan;
    }

    public XQBalanceSheetDTO setStLoan(BigDecimal[] stLoan) {
        this.stLoan = stLoan;
        return this;
    }

    public BigDecimal[] getBillPayable() {
        return billPayable;
    }

    public XQBalanceSheetDTO setBillPayable(BigDecimal[] billPayable) {
        this.billPayable = billPayable;
        return this;
    }

    public BigDecimal[] getAccountsPayable() {
        return accountsPayable;
    }

    public XQBalanceSheetDTO setAccountsPayable(BigDecimal[] accountsPayable) {
        this.accountsPayable = accountsPayable;
        return this;
    }

    public BigDecimal[] getPreReceivable() {
        return preReceivable;
    }

    public XQBalanceSheetDTO setPreReceivable(BigDecimal[] preReceivable) {
        this.preReceivable = preReceivable;
        return this;
    }

    public BigDecimal[] getDividendPayable() {
        return dividendPayable;
    }

    public XQBalanceSheetDTO setDividendPayable(BigDecimal[] dividendPayable) {
        this.dividendPayable = dividendPayable;
        return this;
    }

    public BigDecimal[] getOthrPayables() {
        return othrPayables;
    }

    public XQBalanceSheetDTO setOthrPayables(BigDecimal[] othrPayables) {
        this.othrPayables = othrPayables;
        return this;
    }

    public BigDecimal[] getNoncurrentLiabDueIn1y() {
        return noncurrentLiabDueIn1y;
    }

    public XQBalanceSheetDTO setNoncurrentLiabDueIn1y(BigDecimal[] noncurrentLiabDueIn1y) {
        this.noncurrentLiabDueIn1y = noncurrentLiabDueIn1y;
        return this;
    }

    public BigDecimal[] getCurrentLiabSi() {
        return currentLiabSi;
    }

    public XQBalanceSheetDTO setCurrentLiabSi(BigDecimal[] currentLiabSi) {
        this.currentLiabSi = currentLiabSi;
        return this;
    }

    public BigDecimal[] getTotalCurrentLiab() {
        return totalCurrentLiab;
    }

    public XQBalanceSheetDTO setTotalCurrentLiab(BigDecimal[] totalCurrentLiab) {
        this.totalCurrentLiab = totalCurrentLiab;
        return this;
    }

    public BigDecimal[] getLtLoan() {
        return ltLoan;
    }

    public XQBalanceSheetDTO setLtLoan(BigDecimal[] ltLoan) {
        this.ltLoan = ltLoan;
        return this;
    }

    public BigDecimal[] getLtPayable() {
        return ltPayable;
    }

    public XQBalanceSheetDTO setLtPayable(BigDecimal[] ltPayable) {
        this.ltPayable = ltPayable;
        return this;
    }

    public BigDecimal[] getSpecialPayable() {
        return specialPayable;
    }

    public XQBalanceSheetDTO setSpecialPayable(BigDecimal[] specialPayable) {
        this.specialPayable = specialPayable;
        return this;
    }

    public BigDecimal[] getOthrNonCurrentLiab() {
        return othrNonCurrentLiab;
    }

    public XQBalanceSheetDTO setOthrNonCurrentLiab(BigDecimal[] othrNonCurrentLiab) {
        this.othrNonCurrentLiab = othrNonCurrentLiab;
        return this;
    }

    public BigDecimal[] getNoncurrentLiabSi() {
        return noncurrentLiabSi;
    }

    public XQBalanceSheetDTO setNoncurrentLiabSi(BigDecimal[] noncurrentLiabSi) {
        this.noncurrentLiabSi = noncurrentLiabSi;
        return this;
    }

    public BigDecimal[] getTotalNoncurrentLiab() {
        return totalNoncurrentLiab;
    }

    public XQBalanceSheetDTO setTotalNoncurrentLiab(BigDecimal[] totalNoncurrentLiab) {
        this.totalNoncurrentLiab = totalNoncurrentLiab;
        return this;
    }

    public BigDecimal[] getSalableFinancialAssets() {
        return salableFinancialAssets;
    }

    public XQBalanceSheetDTO setSalableFinancialAssets(BigDecimal[] salableFinancialAssets) {
        this.salableFinancialAssets = salableFinancialAssets;
        return this;
    }

    public BigDecimal[] getOthrCurrentLiab() {
        return othrCurrentLiab;
    }

    public XQBalanceSheetDTO setOthrCurrentLiab(BigDecimal[] othrCurrentLiab) {
        this.othrCurrentLiab = othrCurrentLiab;
        return this;
    }

    public BigDecimal[] getArAndBr() {
        return arAndBr;
    }

    public XQBalanceSheetDTO setArAndBr(BigDecimal[] arAndBr) {
        this.arAndBr = arAndBr;
        return this;
    }

    public BigDecimal[] getContractualAssets() {
        return contractualAssets;
    }

    public XQBalanceSheetDTO setContractualAssets(BigDecimal[] contractualAssets) {
        this.contractualAssets = contractualAssets;
        return this;
    }

    public BigDecimal[] getBpAndAp() {
        return bpAndAp;
    }

    public XQBalanceSheetDTO setBpAndAp(BigDecimal[] bpAndAp) {
        this.bpAndAp = bpAndAp;
        return this;
    }

    public BigDecimal[] getContractLiabilities() {
        return contractLiabilities;
    }

    public XQBalanceSheetDTO setContractLiabilities(BigDecimal[] contractLiabilities) {
        this.contractLiabilities = contractLiabilities;
        return this;
    }

    public BigDecimal[] getToSaleAsset() {
        return toSaleAsset;
    }

    public XQBalanceSheetDTO setToSaleAsset(BigDecimal[] toSaleAsset) {
        this.toSaleAsset = toSaleAsset;
        return this;
    }

    public BigDecimal[] getOtherEqInsInvest() {
        return otherEqInsInvest;
    }

    public XQBalanceSheetDTO setOtherEqInsInvest(BigDecimal[] otherEqInsInvest) {
        this.otherEqInsInvest = otherEqInsInvest;
        return this;
    }

    public BigDecimal[] getOtherIlliquidFnnclAssets() {
        return otherIlliquidFnnclAssets;
    }

    public XQBalanceSheetDTO setOtherIlliquidFnnclAssets(BigDecimal[] otherIlliquidFnnclAssets) {
        this.otherIlliquidFnnclAssets = otherIlliquidFnnclAssets;
        return this;
    }

    public BigDecimal[] getFixedAssetSum() {
        return fixedAssetSum;
    }

    public XQBalanceSheetDTO setFixedAssetSum(BigDecimal[] fixedAssetSum) {
        this.fixedAssetSum = fixedAssetSum;
        return this;
    }

    public BigDecimal[] getFixedAssetsDisposal() {
        return fixedAssetsDisposal;
    }

    public XQBalanceSheetDTO setFixedAssetsDisposal(BigDecimal[] fixedAssetsDisposal) {
        this.fixedAssetsDisposal = fixedAssetsDisposal;
        return this;
    }

    public BigDecimal[] getConstructionInProcessSum() {
        return constructionInProcessSum;
    }

    public XQBalanceSheetDTO setConstructionInProcessSum(BigDecimal[] constructionInProcessSum) {
        this.constructionInProcessSum = constructionInProcessSum;
        return this;
    }

    public BigDecimal[] getProjectGoodsAndMaterial() {
        return projectGoodsAndMaterial;
    }

    public XQBalanceSheetDTO setProjectGoodsAndMaterial(BigDecimal[] projectGoodsAndMaterial) {
        this.projectGoodsAndMaterial = projectGoodsAndMaterial;
        return this;
    }

    public BigDecimal[] getProductiveBiologicalAssets() {
        return productiveBiologicalAssets;
    }

    public XQBalanceSheetDTO setProductiveBiologicalAssets(BigDecimal[] productiveBiologicalAssets) {
        this.productiveBiologicalAssets = productiveBiologicalAssets;
        return this;
    }

    public BigDecimal[] getOilAndGasAsset() {
        return oilAndGasAsset;
    }

    public XQBalanceSheetDTO setOilAndGasAsset(BigDecimal[] oilAndGasAsset) {
        this.oilAndGasAsset = oilAndGasAsset;
        return this;
    }

    public BigDecimal[] getToSaleDebt() {
        return toSaleDebt;
    }

    public XQBalanceSheetDTO setToSaleDebt(BigDecimal[] toSaleDebt) {
        this.toSaleDebt = toSaleDebt;
        return this;
    }

    public BigDecimal[] getLtPayableSum() {
        return ltPayableSum;
    }

    public XQBalanceSheetDTO setLtPayableSum(BigDecimal[] ltPayableSum) {
        this.ltPayableSum = ltPayableSum;
        return this;
    }

    public BigDecimal[] getNoncurrentLiabDi() {
        return noncurrentLiabDi;
    }

    public XQBalanceSheetDTO setNoncurrentLiabDi(BigDecimal[] noncurrentLiabDi) {
        this.noncurrentLiabDi = noncurrentLiabDi;
        return this;
    }

    public BigDecimal[] getPerpetualBond() {
        return perpetualBond;
    }

    public XQBalanceSheetDTO setPerpetualBond(BigDecimal[] perpetualBond) {
        this.perpetualBond = perpetualBond;
        return this;
    }

    public BigDecimal[] getSpecialReserve() {
        return specialReserve;
    }

    public XQBalanceSheetDTO setSpecialReserve(BigDecimal[] specialReserve) {
        this.specialReserve = specialReserve;
        return this;
    }
}
