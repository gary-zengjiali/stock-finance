package com.stock.financial.model.news;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.stock.financial.cache.IncomeStatementDataCache;
import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.dto.futu.DateTimeValue;
import com.stock.financial.dto.futu.StringValue;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BalanceSheetData implements FinancialData {

    private String          code;
    private String          date;

    private DateTimeValue   endDate;

    /**
     * Money funds(货币资金）
     */
    private BigDecimalValue cashEquivalents;

    /**
     * Notes receivable
     */
    private BigDecimalValue billReceivable;

    /**
     * Accounts receivable
     */
    private BigDecimalValue accountReceivable;

    /**
     * Other receivable
     */
    private BigDecimalValue otherReceivable;

    /**
     * Advance payment
     */
    private BigDecimalValue advancePayment;

    /**
     * Inventories
     */
    private BigDecimalValue inventories;

    /**
     * Total current assets
     */
    private BigDecimalValue totalCurrentAssets;

    /**
     * Financial assets available for sale
     */
    private BigDecimalValue holdForSaleAssets;

    /**
     * Fixed assets
     */
    private BigDecimalValue fixedAssets;

    /**
     * Constru in process
     */
    private BigDecimalValue construInProcess;

    /**
     * Goodwill
     */
    private BigDecimalValue goodWill;

    /**
     * Total assets(资产总计)
     */
    private BigDecimalValue totalAssets;

    /**
     * Advance receipts
     */
    private StringValue     advanceReceipts;

    /**
     * Total current liabilities
     */
    private StringValue     totalCurrentLiability;

    /**
     * Total non current liabilities
     */
    private StringValue     totalNonCurrentLiability;

    /**
     * Total liabilities
     */
    private BigDecimalValue totalLiability;

    /**
     * Surplus reserve funds
     */
    private StringValue     surplusReserveFund;

    /**
     * Retained profit
     */
    private StringValue     retainedProfit;

    /**
     * Shareholders equity without minority interests
     */
    private StringValue     sEWithoutMI;

    /**
     * Minority interests
     */
    private StringValue     minorityInterests;

    /**
     * Total shareholder equity
     */
    private BigDecimalValue totalShareholderEquity;

    /**
     * Notes receivable and accounts receivable
     */
    private BigDecimalValue billAccReceivable;

    /**
     * Contract liabilities
     */
    private BigDecimalValue contractLiability;

    /**
     * Contractual assets
     */
    private StringValue     contractualAssets;

    /**
     * Notes payable and accounts payable
     */
    private BigDecimalValue notAccountsPayable;

    /**
     * 应收票据/应收账款占收入比值(billAccReceivable TotalOperatingRevenue:缩写)
     */
    private BigDecimalValue billAccOperatingRevenueRatio;

    /** 预收款项+合同负债占比营业收入比值 */
    private BigDecimalValue contractLiabilityOperatingRevenueRatio;

    public BalanceSheetData(String code){
        this.code = code;
    }

    public BalanceSheetData(){

    }

    /**
     * builder constructor.
     * 
     * @param builder builder
     */
    public BalanceSheetData(Builder builder){
        this.code = builder.code;
        this.date = builder.date;
        this.endDate = builder.endDate;
        this.cashEquivalents = builder.cashEquivalents;
        this.billReceivable = builder.billReceivable;
        this.accountReceivable = builder.accountReceivable;
        this.otherReceivable = builder.otherReceivable;
        this.advancePayment = builder.advancePayment;
        this.inventories = builder.inventories;
        this.totalCurrentAssets = builder.totalCurrentAssets;
        this.holdForSaleAssets = builder.holdForSaleAssets;
        this.fixedAssets = builder.fixedAssets;
        this.construInProcess = builder.construInProcess;
        this.goodWill = builder.goodWill;
        this.totalAssets = builder.totalAssets;
        this.advanceReceipts = builder.advanceReceipts;
        this.totalCurrentLiability = builder.totalCurrentLiability;
        this.totalNonCurrentLiability = builder.totalNonCurrentLiability;
        this.totalLiability = builder.totalLiability;
        this.surplusReserveFund = builder.surplusReserveFund;
        this.retainedProfit = builder.retainedProfit;
        this.sEWithoutMI = builder.sEWithoutMI;
        this.minorityInterests = builder.minorityInterests;
        this.totalShareholderEquity = builder.totalShareholderEquity;
        this.billAccReceivable = builder.billAccReceivable;
        this.contractLiability = builder.contractLiability;
        this.contractualAssets = builder.contractualAssets;
        this.notAccountsPayable = builder.notAccountsPayable;
        this.billAccOperatingRevenueRatio = builder.billAccOperatingRevenueRatio;
        this.contractLiabilityOperatingRevenueRatio = builder.contractLiabilityOperatingRevenueRatio;
    }

    /**
     * class builder.
     * 
     * @return Builder
     */
    public static Builder builder() {
        return new Builder();
    }

    @Override
    public DateTimeValue getDataKey() {
        return endDate;
    }

    public String getDate() {
        return endDate.getRawValue().toString("yyyy/MM/dd");
    }

    /**
     * 商誉和总资产占比
     * 
     * @return 商誉和总资产占比
     */
    public BigDecimalValue getGoodWillTotalAssetsRatio() {
        BigDecimal goodWill = getGoodWill().getRawValue();
        if (goodWill == null) {
            return BigDecimalValue.empty();
        }

        BigDecimal totalAssets = getTotalAssets().getRawValue();
        if (totalAssets == null) {
            return BigDecimalValue.empty();
        }
        BigDecimal result = goodWill.divide(totalAssets, 7, RoundingMode.HALF_UP);
        return BigDecimalValue.ofPercentRatio(result, result);
    }

    /**
     * 存货占比收入
     *
     * @return 存货占比收入
     */
    public BigDecimalValue getInventoriesOperatingRevenueRatio() {
        IncomeStatementData incomeStatement = IncomeStatementDataCache.getInstance().obtain(getCode(),
                                                                                            getDataKey().getDate());
        if (incomeStatement == null) {
            return BigDecimalValue.ofPercentRatio(BigDecimal.ZERO, BigDecimal.ZERO);
        }
        BigDecimal inventories = getInventories().getRawValue();
        if (inventories == null) {
            return BigDecimalValue.empty();
        }
        // Operating revenue
        BigDecimal operatingRevenue = incomeStatement.getOperatingRevenue().getRawValue();
        if (operatingRevenue == null) {
            return BigDecimalValue.empty();
        }
        BigDecimal result = inventories.divide(operatingRevenue, 7, RoundingMode.HALF_UP);
        return BigDecimalValue.ofPercentRatio(result, result);
    }

    /**
     * 股东权益和总资产占比
     * 
     * @return 股东权益和总资产占比
     */
    public BigDecimalValue getTotalShareholderEquityTotalAssetsRatio() {
        // 股东权益
        BigDecimal TotalShareholderEquity = getTotalShareholderEquity().getRawValue();
        BigDecimal totalAssets = getTotalAssets().getRawValue();
        if (totalAssets == null) {
            return BigDecimalValue.ofPercentRatio(BigDecimal.ZERO, BigDecimal.ZERO);
        }
        if (TotalShareholderEquity == null) {
            return BigDecimalValue.ofPercentRatio(BigDecimal.ZERO, BigDecimal.ZERO);
        }
        BigDecimal result = TotalShareholderEquity.divide(totalAssets, 7, RoundingMode.HALF_UP);
        return BigDecimalValue.ofPercentRatio(result, result);
    }

    /**
     * 存货占比总资产
     *
     * @return 存货占比总资产
     */
    public BigDecimalValue getInventoriesTotalAssetsRatio() {
        // 获取存货
        BigDecimal inventories = getInventories().getRawValue();
        if (inventories == null) {
            return BigDecimalValue.empty();
        }
        BigDecimal totalAssets = getTotalAssets().getRawValue();
        if (totalAssets == null) {
            return BigDecimalValue.empty();
        }
        BigDecimal result = inventories.divide(totalAssets, 7, RoundingMode.HALF_UP);
        return BigDecimalValue.ofPercentRatioRound(result, result);
    }

    /**
     * 计算三项费用占比
     *
     * @return BigDecimalValue
     */
    public BigDecimalValue getThreeCostProportion() {
        BigDecimal amount = BigDecimal.ZERO;
        // 获取应收票据/应收展宽
        BigDecimal billAccReceivable = getBillAccReceivable().getRawValue();
        if (billAccReceivable != null) {
            amount = amount.add(billAccReceivable);
        }
        // 获取存货
        BigDecimal inventories = getInventories().getRawValue();
        if (inventories != null) {
            amount = amount.add(inventories);
        }
        // 获取应付账款/应付票据
        BigDecimal notAccountsPayable = getNotAccountsPayable().getRawValue();
        if (notAccountsPayable != null) {
            amount = amount.add(notAccountsPayable);
        }
        // 资产总计
        BigDecimal totalAssets = getTotalAssets().getRawValue();
        BigDecimal result = amount.divide(totalAssets, 7, RoundingMode.HALF_UP);
        return BigDecimalValue.ofPercentRatio(result, result);
    }

    public static final class Builder {

        private String          code;
        private String          date;

        private DateTimeValue   endDate;

        /**
         * Money funds(货币资金）
         */
        private BigDecimalValue cashEquivalents;

        /**
         * Notes receivable
         */
        private BigDecimalValue billReceivable;

        /**
         * Accounts receivable
         */
        private BigDecimalValue accountReceivable;

        /**
         * Other receivable
         */
        private BigDecimalValue otherReceivable;

        /**
         * Advance payment
         */
        private BigDecimalValue advancePayment;

        /**
         * Inventories
         */
        private BigDecimalValue inventories;

        /**
         * Total current assets
         */
        private BigDecimalValue totalCurrentAssets;

        /**
         * Financial assets available for sale
         */
        private BigDecimalValue holdForSaleAssets;

        /**
         * Fixed assets
         */
        private BigDecimalValue fixedAssets;

        /**
         * Constru in process
         */
        private BigDecimalValue construInProcess;

        /**
         * Goodwill
         */
        private BigDecimalValue goodWill;

        /**
         * Total assets(资产总计)
         */
        private BigDecimalValue totalAssets;

        /**
         * Advance receipts
         */
        private StringValue     advanceReceipts;

        /**
         * Total current liabilities
         */
        private StringValue     totalCurrentLiability;

        /**
         * Total non current liabilities
         */
        private StringValue     totalNonCurrentLiability;

        /**
         * Total liabilities
         */
        private BigDecimalValue totalLiability;

        /**
         * Surplus reserve funds
         */
        private StringValue     surplusReserveFund;

        /**
         * Retained profit
         */
        private StringValue     retainedProfit;

        /**
         * Shareholders equity without minority interests
         */
        private StringValue     sEWithoutMI;

        /**
         * Minority interests
         */
        private StringValue     minorityInterests;

        /**
         * Total shareholder equity
         */
        private BigDecimalValue totalShareholderEquity;

        /**
         * Notes receivable and accounts receivable
         */
        private BigDecimalValue billAccReceivable;

        /**
         * Contract liabilities
         */
        private BigDecimalValue contractLiability;

        /**
         * Contractual assets
         */
        private StringValue     contractualAssets;

        /**
         * Notes payable and accounts payable
         */
        private BigDecimalValue notAccountsPayable;

        /**
         * 应收票据/应收账款占收入比值(billAccReceivable TotalOperatingRevenue:缩写)
         */
        private BigDecimalValue billAccOperatingRevenueRatio;

        /** 预收款项+合同负债占比营业收入比值 */
        private BigDecimalValue contractLiabilityOperatingRevenueRatio;

        private Builder(){

        }

        public BalanceSheetData build() {
            return new BalanceSheetData(this);
        }

        public Builder code(String code) {
            this.code = code;
            return this;
        }

        public Builder date(String date) {
            this.date = date;
            return this;
        }

        public Builder endDate(DateTimeValue endDate) {
            this.endDate = endDate;
            return this;
        }

        public Builder cashEquivalents(BigDecimalValue cashEquivalents) {
            this.cashEquivalents = cashEquivalents;
            return this;
        }

        public Builder billReceivable(BigDecimalValue billReceivable) {
            this.billReceivable = billReceivable;
            return this;
        }

        public Builder accountReceivable(BigDecimalValue accountReceivable) {
            this.accountReceivable = accountReceivable;
            return this;
        }

        public Builder otherReceivable(BigDecimalValue otherReceivable) {
            this.otherReceivable = otherReceivable;
            return this;
        }

        public Builder advancePayment(BigDecimalValue advancePayment) {
            this.advancePayment = advancePayment;
            return this;
        }

        public Builder inventories(BigDecimalValue inventories) {
            this.inventories = inventories;
            return this;
        }

        public Builder totalCurrentAssets(BigDecimalValue totalCurrentAssets) {
            this.totalCurrentAssets = totalCurrentAssets;
            return this;
        }

        public Builder holdForSaleAssets(BigDecimalValue holdForSaleAssets) {
            this.holdForSaleAssets = holdForSaleAssets;
            return this;
        }

        public Builder fixedAssets(BigDecimalValue fixedAssets) {
            this.fixedAssets = fixedAssets;
            return this;
        }

        public Builder construInProcess(BigDecimalValue construInProcess) {
            this.construInProcess = construInProcess;
            return this;
        }

        public Builder goodWill(BigDecimalValue goodWill) {
            this.goodWill = goodWill;
            return this;
        }

        public Builder totalAssets(BigDecimalValue totalAssets) {
            this.totalAssets = totalAssets;
            return this;
        }

        public Builder advanceReceipts(StringValue advanceReceipts) {
            this.advanceReceipts = advanceReceipts;
            return this;
        }

        public Builder totalCurrentLiability(StringValue totalCurrentLiability) {
            this.totalCurrentLiability = totalCurrentLiability;
            return this;
        }

        public Builder totalNonCurrentLiability(StringValue totalNonCurrentLiability) {
            this.totalNonCurrentLiability = totalNonCurrentLiability;
            return this;
        }

        public Builder totalLiability(BigDecimalValue totalLiability) {
            this.totalLiability = totalLiability;
            return this;
        }

        public Builder surplusReserveFund(StringValue surplusReserveFund) {
            this.surplusReserveFund = surplusReserveFund;
            return this;
        }

        public Builder retainedProfit(StringValue retainedProfit) {
            this.retainedProfit = retainedProfit;
            return this;
        }

        public Builder sEWithoutMI(StringValue sEWithoutMI) {
            this.sEWithoutMI = sEWithoutMI;
            return this;
        }

        public Builder minorityInterests(StringValue minorityInterests) {
            this.minorityInterests = minorityInterests;
            return this;
        }

        public Builder totalShareholderEquity(BigDecimalValue totalShareholderEquity) {
            this.totalShareholderEquity = totalShareholderEquity;
            return this;
        }

        public Builder billAccReceivable(BigDecimalValue billAccReceivable) {
            this.billAccReceivable = billAccReceivable;
            return this;
        }

        public Builder contractLiability(BigDecimalValue contractLiability) {
            this.contractLiability = contractLiability;
            return this;
        }

        public Builder contractualAssets(StringValue contractualAssets) {
            this.contractualAssets = contractualAssets;
            return this;
        }

        public Builder notAccountsPayable(BigDecimalValue notAccountsPayable) {
            this.notAccountsPayable = notAccountsPayable;
            return this;
        }

        public Builder billAccOperatingRevenueRatio(BigDecimalValue billAccOperatingRevenueRatio) {
            this.billAccOperatingRevenueRatio = billAccOperatingRevenueRatio;
            return this;
        }

        public Builder contractLiabilityOperatingRevenueRatio(BigDecimalValue contractLiabilityOperatingRevenueRatio) {
            this.contractLiabilityOperatingRevenueRatio = contractLiabilityOperatingRevenueRatio;
            return this;
        }
    }
}
