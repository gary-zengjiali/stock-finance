package com.stock.financial.dto.xq;

import java.math.BigDecimal;

import com.alibaba.fastjson.annotation.JSONField;
import com.stock.financial.dto.BaseDTO;

/**
 * @ClassName: XQKeyIndicatorsDTO
 * @description: TODO
 * @author: gary
 * @date: Created in 2024/10/22
 * @Version: 1.0
 **/
public class XQKeyIndicatorsDTO extends XQBaseDTO {

    @JSONField(name = "report_date")
    private Long         reportDate;
    @JSONField(name = "report_name")
    private String       reportName;
    @JSONField(name = "ctime")
    private Long         ctime;
    @JSONField(name = "avg_roe")
    private BigDecimal[] avgRoe;
    @JSONField(name = "np_per_share")
    private BigDecimal[] npPerShare;
    @JSONField(name = "operate_cash_flow_ps")
    private BigDecimal[] operateCashFlowPs;
    @JSONField(name = "basic_eps")
    private BigDecimal[] basicEps;
    @JSONField(name = "capital_reserve")
    private BigDecimal[] capitalReserve;
    @JSONField(name = "undistri_profit_ps")
    private BigDecimal[] undistriProfitPs;
    @JSONField(name = "net_interest_of_total_assets")
    private BigDecimal[] netInterestOfTotalAssets;
    @JSONField(name = "net_selling_rate")
    private BigDecimal[] netSellingRate;
    @JSONField(name = "gross_selling_rate")
    private BigDecimal[] grossSellingRate;
    @JSONField(name = "total_revenue")
    private BigDecimal[] totalRevenue;
    @JSONField(name = "operating_income_yoy")
    private BigDecimal[] operatingIncomeYoy;
    @JSONField(name = "net_profit_atsopc")
    private BigDecimal[] netProfitAtsopc;
    @JSONField(name = "net_profit_atsopc_yoy")
    private BigDecimal[] netProfitAtsopcYoy;
    @JSONField(name = "net_profit_after_nrgal_atsolc")
    private BigDecimal[] netProfitAfterNrgalAtsolc;
    @JSONField(name = "np_atsopc_nrgal_yoy")
    private BigDecimal[] npAtsopcNrgalYoy;
    @JSONField(name = "ore_dlt")
    private BigDecimal[] oreDlt;
    @JSONField(name = "rop")
    private BigDecimal[] rop;
    @JSONField(name = "asset_liab_ratio")
    private BigDecimal[] assetLiabRatio;
    @JSONField(name = "current_ratio")
    private BigDecimal[] currentRatio;
    @JSONField(name = "quick_ratio")
    private BigDecimal[] quickRatio;
    @JSONField(name = "equity_multiplier")
    private BigDecimal[] equityMultiplier;
    @JSONField(name = "equity_ratio")
    private BigDecimal[] equityRatio;
    @JSONField(name = "holder_equity")
    private BigDecimal[] holderEquity;
    @JSONField(name = "ncf_from_oa_to_total_liab")
    private BigDecimal[] ncfFromOaToTotalLiab;
    @JSONField(name = "inventory_turnover_days")
    private BigDecimal[] inventoryTurnoverDays;
    @JSONField(name = "receivable_turnover_days")
    private BigDecimal[] receivableTurnoverDays;
    @JSONField(name = "accounts_payable_turnover_days")
    private BigDecimal[] accountsPayableTurnoverDays;
    @JSONField(name = "cash_cycle")
    private BigDecimal[] cashCycle;
    @JSONField(name = "operating_cycle")
    private BigDecimal[] operatingCycle;
    @JSONField(name = "total_capital_turnover")
    private BigDecimal[] totalCapitalTurnover;
    @JSONField(name = "inventory_turnover")
    private BigDecimal[] inventoryTurnover;
    @JSONField(name = "account_receivable_turnover")
    private BigDecimal[] accountReceivableTurnover;
    @JSONField(name = "accounts_payable_turnover")
    private BigDecimal[] accountsPayableTurnover;
    @JSONField(name = "current_asset_turnover_rate")
    private BigDecimal[] currentAssetTurnoverRate;
    @JSONField(name = "fixed_asset_turnover_ratio")
    private BigDecimal[] fixedAssetTurnoverRatio;

    public Long getReportDate() {
        return reportDate;
    }

    public XQKeyIndicatorsDTO setReportDate(Long reportDate) {
        this.reportDate = reportDate;
        return this;
    }

    public String getReportName() {
        return reportName;
    }

    public XQKeyIndicatorsDTO setReportName(String reportName) {
        this.reportName = reportName;
        return this;
    }

    public Long getCtime() {
        return ctime;
    }

    public XQKeyIndicatorsDTO setCtime(Long ctime) {
        this.ctime = ctime;
        return this;
    }

    public BigDecimal[] getAvgRoe() {
        return avgRoe;
    }

    public XQKeyIndicatorsDTO setAvgRoe(BigDecimal[] avgRoe) {
        this.avgRoe = avgRoe;
        return this;
    }

    public BigDecimal[] getNpPerShare() {
        return npPerShare;
    }

    public XQKeyIndicatorsDTO setNpPerShare(BigDecimal[] npPerShare) {
        this.npPerShare = npPerShare;
        return this;
    }

    public BigDecimal[] getOperateCashFlowPs() {
        return operateCashFlowPs;
    }

    public XQKeyIndicatorsDTO setOperateCashFlowPs(BigDecimal[] operateCashFlowPs) {
        this.operateCashFlowPs = operateCashFlowPs;
        return this;
    }

    public BigDecimal[] getBasicEps() {
        return basicEps;
    }

    public XQKeyIndicatorsDTO setBasicEps(BigDecimal[] basicEps) {
        this.basicEps = basicEps;
        return this;
    }

    public BigDecimal[] getCapitalReserve() {
        return capitalReserve;
    }

    public XQKeyIndicatorsDTO setCapitalReserve(BigDecimal[] capitalReserve) {
        this.capitalReserve = capitalReserve;
        return this;
    }

    public BigDecimal[] getUndistriProfitPs() {
        return undistriProfitPs;
    }

    public XQKeyIndicatorsDTO setUndistriProfitPs(BigDecimal[] undistriProfitPs) {
        this.undistriProfitPs = undistriProfitPs;
        return this;
    }

    public BigDecimal[] getNetInterestOfTotalAssets() {
        return netInterestOfTotalAssets;
    }

    public XQKeyIndicatorsDTO setNetInterestOfTotalAssets(BigDecimal[] netInterestOfTotalAssets) {
        this.netInterestOfTotalAssets = netInterestOfTotalAssets;
        return this;
    }

    public BigDecimal[] getNetSellingRate() {
        return netSellingRate;
    }

    public XQKeyIndicatorsDTO setNetSellingRate(BigDecimal[] netSellingRate) {
        this.netSellingRate = netSellingRate;
        return this;
    }

    public BigDecimal[] getGrossSellingRate() {
        return grossSellingRate;
    }

    public XQKeyIndicatorsDTO setGrossSellingRate(BigDecimal[] grossSellingRate) {
        this.grossSellingRate = grossSellingRate;
        return this;
    }

    public BigDecimal[] getTotalRevenue() {
        return totalRevenue;
    }

    public XQKeyIndicatorsDTO setTotalRevenue(BigDecimal[] totalRevenue) {
        this.totalRevenue = totalRevenue;
        return this;
    }

    public BigDecimal[] getOperatingIncomeYoy() {
        return operatingIncomeYoy;
    }

    public XQKeyIndicatorsDTO setOperatingIncomeYoy(BigDecimal[] operatingIncomeYoy) {
        this.operatingIncomeYoy = operatingIncomeYoy;
        return this;
    }

    public BigDecimal[] getNetProfitAtsopc() {
        return netProfitAtsopc;
    }

    public XQKeyIndicatorsDTO setNetProfitAtsopc(BigDecimal[] netProfitAtsopc) {
        this.netProfitAtsopc = netProfitAtsopc;
        return this;
    }

    public BigDecimal[] getNetProfitAtsopcYoy() {
        return netProfitAtsopcYoy;
    }

    public XQKeyIndicatorsDTO setNetProfitAtsopcYoy(BigDecimal[] netProfitAtsopcYoy) {
        this.netProfitAtsopcYoy = netProfitAtsopcYoy;
        return this;
    }

    public BigDecimal[] getNetProfitAfterNrgalAtsolc() {
        return netProfitAfterNrgalAtsolc;
    }

    public XQKeyIndicatorsDTO setNetProfitAfterNrgalAtsolc(BigDecimal[] netProfitAfterNrgalAtsolc) {
        this.netProfitAfterNrgalAtsolc = netProfitAfterNrgalAtsolc;
        return this;
    }

    public BigDecimal[] getNpAtsopcNrgalYoy() {
        return npAtsopcNrgalYoy;
    }

    public XQKeyIndicatorsDTO setNpAtsopcNrgalYoy(BigDecimal[] npAtsopcNrgalYoy) {
        this.npAtsopcNrgalYoy = npAtsopcNrgalYoy;
        return this;
    }

    public BigDecimal[] getOreDlt() {
        return oreDlt;
    }

    public XQKeyIndicatorsDTO setOreDlt(BigDecimal[] oreDlt) {
        this.oreDlt = oreDlt;
        return this;
    }

    public BigDecimal[] getRop() {
        return rop;
    }

    public XQKeyIndicatorsDTO setRop(BigDecimal[] rop) {
        this.rop = rop;
        return this;
    }

    public BigDecimal[] getAssetLiabRatio() {
        return assetLiabRatio;
    }

    public XQKeyIndicatorsDTO setAssetLiabRatio(BigDecimal[] assetLiabRatio) {
        this.assetLiabRatio = assetLiabRatio;
        return this;
    }

    public BigDecimal[] getCurrentRatio() {
        return currentRatio;
    }

    public XQKeyIndicatorsDTO setCurrentRatio(BigDecimal[] currentRatio) {
        this.currentRatio = currentRatio;
        return this;
    }

    public BigDecimal[] getQuickRatio() {
        return quickRatio;
    }

    public XQKeyIndicatorsDTO setQuickRatio(BigDecimal[] quickRatio) {
        this.quickRatio = quickRatio;
        return this;
    }

    public BigDecimal[] getEquityMultiplier() {
        return equityMultiplier;
    }

    public XQKeyIndicatorsDTO setEquityMultiplier(BigDecimal[] equityMultiplier) {
        this.equityMultiplier = equityMultiplier;
        return this;
    }

    public BigDecimal[] getEquityRatio() {
        return equityRatio;
    }

    public XQKeyIndicatorsDTO setEquityRatio(BigDecimal[] equityRatio) {
        this.equityRatio = equityRatio;
        return this;
    }

    public BigDecimal[] getHolderEquity() {
        return holderEquity;
    }

    public XQKeyIndicatorsDTO setHolderEquity(BigDecimal[] holderEquity) {
        this.holderEquity = holderEquity;
        return this;
    }

    public BigDecimal[] getNcfFromOaToTotalLiab() {
        return ncfFromOaToTotalLiab;
    }

    public XQKeyIndicatorsDTO setNcfFromOaToTotalLiab(BigDecimal[] ncfFromOaToTotalLiab) {
        this.ncfFromOaToTotalLiab = ncfFromOaToTotalLiab;
        return this;
    }

    public BigDecimal[] getInventoryTurnoverDays() {
        return inventoryTurnoverDays;
    }

    public XQKeyIndicatorsDTO setInventoryTurnoverDays(BigDecimal[] inventoryTurnoverDays) {
        this.inventoryTurnoverDays = inventoryTurnoverDays;
        return this;
    }

    public BigDecimal[] getReceivableTurnoverDays() {
        return receivableTurnoverDays;
    }

    public XQKeyIndicatorsDTO setReceivableTurnoverDays(BigDecimal[] receivableTurnoverDays) {
        this.receivableTurnoverDays = receivableTurnoverDays;
        return this;
    }

    public BigDecimal[] getAccountsPayableTurnoverDays() {
        return accountsPayableTurnoverDays;
    }

    public XQKeyIndicatorsDTO setAccountsPayableTurnoverDays(BigDecimal[] accountsPayableTurnoverDays) {
        this.accountsPayableTurnoverDays = accountsPayableTurnoverDays;
        return this;
    }

    public BigDecimal[] getCashCycle() {
        return cashCycle;
    }

    public XQKeyIndicatorsDTO setCashCycle(BigDecimal[] cashCycle) {
        this.cashCycle = cashCycle;
        return this;
    }

    public BigDecimal[] getOperatingCycle() {
        return operatingCycle;
    }

    public XQKeyIndicatorsDTO setOperatingCycle(BigDecimal[] operatingCycle) {
        this.operatingCycle = operatingCycle;
        return this;
    }

    public BigDecimal[] getTotalCapitalTurnover() {
        return totalCapitalTurnover;
    }

    public XQKeyIndicatorsDTO setTotalCapitalTurnover(BigDecimal[] totalCapitalTurnover) {
        this.totalCapitalTurnover = totalCapitalTurnover;
        return this;
    }

    public BigDecimal[] getInventoryTurnover() {
        return inventoryTurnover;
    }

    public XQKeyIndicatorsDTO setInventoryTurnover(BigDecimal[] inventoryTurnover) {
        this.inventoryTurnover = inventoryTurnover;
        return this;
    }

    public BigDecimal[] getAccountReceivableTurnover() {
        return accountReceivableTurnover;
    }

    public XQKeyIndicatorsDTO setAccountReceivableTurnover(BigDecimal[] accountReceivableTurnover) {
        this.accountReceivableTurnover = accountReceivableTurnover;
        return this;
    }

    public BigDecimal[] getAccountsPayableTurnover() {
        return accountsPayableTurnover;
    }

    public XQKeyIndicatorsDTO setAccountsPayableTurnover(BigDecimal[] accountsPayableTurnover) {
        this.accountsPayableTurnover = accountsPayableTurnover;
        return this;
    }

    public BigDecimal[] getCurrentAssetTurnoverRate() {
        return currentAssetTurnoverRate;
    }

    public XQKeyIndicatorsDTO setCurrentAssetTurnoverRate(BigDecimal[] currentAssetTurnoverRate) {
        this.currentAssetTurnoverRate = currentAssetTurnoverRate;
        return this;
    }

    public BigDecimal[] getFixedAssetTurnoverRatio() {
        return fixedAssetTurnoverRatio;
    }

    public XQKeyIndicatorsDTO setFixedAssetTurnoverRatio(BigDecimal[] fixedAssetTurnoverRatio) {
        this.fixedAssetTurnoverRatio = fixedAssetTurnoverRatio;
        return this;
    }
}
