package com.stock.financial.dto.futu;

import com.stock.financial.dto.BaseDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BalanceSheetDTO extends BaseDTO {

    public BalanceSheetDTO(){

    }

    private LongValue       endDate;
    private StringValue     infoSource;
    /**
     * Money funds
     */
    private BigDecimalValue cashEquivalents;

    private BigDecimalValue tradingAssets;
    /**
     * Notes receivable
     */
    private BigDecimalValue billReceivable;
    private BigDecimalValue dividendReceivable;

    private BigDecimalValue interestReceivable;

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
     * Financial assets available for sale（可供出售金融资产）
     */
    private BigDecimalValue holdForSaleAssets;

    private BigDecimalValue holdToMaturityInvestments;
    private BigDecimalValue longtermReceivableAccount;
    /**
     * Fixed assets
     */
    private BigDecimalValue fixedAssets;
    private BigDecimalValue constructionMaterials;

    /**
     * Constru in process
     */
    private BigDecimalValue construInProcess;

    private BigDecimalValue intangibleAssets;
    private BigDecimalValue developmentExpenditure;
    /**
     * Goodwill
     */
    private BigDecimalValue goodWill;
    private BigDecimalValue deferredTaxAssets;
    private BigDecimalValue totalNonCurrentAssets;
    /**
     * Total assets(资产总计)
     */
    private BigDecimalValue totalAssets;

    private StringValue     shortTermLoan;
    private StringValue     notesPayable;
    private StringValue     accountsPayable;
    private StringValue     sTBondsPayable;
    /**
     * Advance receipts
     */
    private StringValue     advanceReceipts;
    private StringValue     salariesPayable;
    private StringValue     dividendPayable;
    private StringValue     taxsPayable;
    private StringValue     interestPayable;
    private StringValue     otherPayable;
    private StringValue     accruedExpense;
    private StringValue     deferredProceeds;
    private StringValue     nonCurrentLiabilityIn1Year;
    /**
     * Total current liabilities
     */
    private StringValue     totalCurrentLiability;
    private StringValue     longtermLoan;
    private StringValue     bondsPayable;
    private StringValue     lPreferStock;
    private StringValue     lPerpetualDebt;
    private StringValue     longtermAccountPayable;
    private StringValue     deferredTaxLiability;

    /**
     * Total non current liabilities
     */
    private StringValue     totalNonCurrentLiability;

    /**
     * Total liabilities
     */
    private BigDecimalValue totalLiability;

    private StringValue     paidInCapital;
    private StringValue     ePreferStock;
    private StringValue     ePerpetualDebt;
    private StringValue     capitalReserveFund;
    /**
     * Surplus reserve funds
     */
    private StringValue     surplusReserveFund;
    /**
     * Retained profit
     */
    private StringValue     retainedProfit;
    private StringValue     treasuryStock;
    private StringValue     otherCompositeIncome;
    private StringValue     sEExceptionalItems;
    private StringValue     sEAdjustmentItems;
    /**
     * Shareholders equity without minority interests
     */
    private StringValue     sEWithoutMI;

    /**
     * Minority interests
     */
    private StringValue     minorityInterests;
    private StringValue     otherItemsEffectingSE;
    /**
     * Total shareholder equity
     */
    private BigDecimalValue totalShareholderEquity;
    private StringValue     lEExceptionalItems;
    private StringValue     lEAdjustmentItems;
    private StringValue     totalLiabilityAndEquity;
    private StringValue     clientDeposit;
    private StringValue     deferredExpense;
    private StringValue     investmentProperty;
    private StringValue     longtermEquityInvest;
    private StringValue     longDeferredExpense;
    private StringValue     depositInInterbank;
    private StringValue     rMetal;
    private StringValue     lendCapital;
    private StringValue     derivativeAssets;
    private StringValue     fixedDeposit;
    private StringValue     refundableDeposit;
    private StringValue     impawnedLoan;
    private StringValue     tradingLiability;
    private StringValue     borrowingFromCentralBank;
    private StringValue     depositOfInterbank;
    private StringValue     borrowingCapital;
    private StringValue     derivativeLiability;
    private StringValue     soldBuybackSecuProceeds;
    private StringValue     deposit;
    private StringValue     commissionPayable;
    private StringValue     otherEquityinstruments;
    private StringValue     ordinaryRiskReserveFund;
    private StringValue     foreignCurrencyReportConvDiff;
    private StringValue     otherCurrentLiability;
    private StringValue     aAdjustmentItems;
    private StringValue     absInterDeposits;
    private StringValue     advanceInsurance;
    private StringValue     aExceptionalItems;
    private StringValue     bearerBiologicalAssets;
    /**
     * Notes receivable and accounts receivable
     */
    private BigDecimalValue billAccReceivable;
    private StringValue     biologicalAssets;
    private StringValue     boughtSellbackAssets;
    private StringValue     cAAdjustmentItems;
    private StringValue     cAExceptionalItems;
    private StringValue     cLAdjustmentItems;
    private StringValue     cLExceptionalItems;
    private StringValue     clientProvi;
    private StringValue     compensationPayable;
    /**
     * Contract liabilities
     */
    private BigDecimalValue contractLiability;

    /**
     * Contractual assets(合同资产）
     */
    private StringValue     contractualAssets;

    private StringValue     debtInvestment;
    private StringValue     depositsReceived;
    private StringValue     estimateLiability;
    private StringValue     financing;
    private StringValue     finLeaseReceivable;
    private StringValue     finLeasesPayable;
    private StringValue     fixedAssetsLiquidation;
    private StringValue     holdAndFSAssets;
    private StringValue     holdAndFSLi;
    private StringValue     independenceAccountAssets;
    private StringValue     independenceLiability;
    private StringValue     insContractReserve;
    private StringValue     insuranceReceivables;
    private StringValue     insurerDepositInvestment;
    private StringValue     insurerImpawnLoan;
    private StringValue     lAdjustmentItems;
    private StringValue     leaseLiabilities;
    private StringValue     lExceptionalItems;
    private StringValue     lifeInsuranceReserve;
    private StringValue     loanAndAccountReceivables;
    private StringValue     loanAndAdvance;
    private StringValue     longDeferIncome;
    private StringValue     longSalariesPay;
    private StringValue     lTHealthInsuranceLR;
    private StringValue     nCAAdjustmentItems;
    private StringValue     nCAExceptionalItems;
    private StringValue     nCLAdjustmentItems;
    private StringValue     nCLExceptionalItems;
    private StringValue     nonCurrentAssetIn1Year;
    /**
     * Notes payable and accounts payable
     */
    private BigDecimalValue notAccountsPayable;
    private StringValue     oilGasAssets;
    private StringValue     othDebtInvestment;
    private StringValue     othEquityInstrument;
    private StringValue     otherAssets;
    private StringValue     otherCurrentAssets;
    private StringValue     otherLiability;
    private StringValue     otherNonCurrentAssets;
    private StringValue     otherNonCurrentLiability;
    private StringValue     otherPayableED;
    private StringValue     otherReceivableED;
    private StringValue     otherReserves;
    private StringValue     othNonCurFinAssets;
    private StringValue     outstandingClaimReserve;
    private StringValue     policyDividendPayable;
    private StringValue     proxySecuProceeds;
    private StringValue     receivableClaimsR;
    private StringValue     receivableLifeR;
    private StringValue     receivableLTHealthR;
    private StringValue     receivablesFin;
    private StringValue     receivableSubrogationFee;
    private StringValue     receivableUnearnedR;
    private StringValue     refundableCapitalDeposit;
    private StringValue     reinsurancePayables;
    private StringValue     reinsuranceReceivables;
    private StringValue     resReiReceContracts;
    private StringValue     seatCosts;
    private StringValue     settlementProvi;
    private StringValue     specificAccountPayable;
    private StringValue     specificReserves;
    private StringValue     subIssueSecuProceeds;
    private StringValue     tradeRiskRSRVFd;
    private StringValue     uncertainedInvestmentLoss;
    private StringValue     unearnedPremiumReserve;
    private StringValue     usufructAssets;
    private StringValue     accountingStandards;
    private StringValue     infoPublDate;
    private StringValue     auditorReport;
    private StringValue     auditor;
    private StringValue     currencyUnit;

    /**
     * builder constructor.
     *
     * @param builder builder
     */
    public BalanceSheetDTO(BalanceSheetDTO.Builder builder){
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
    }

    /**
     * class builder.
     *
     * @return Builder
     */
    public static BalanceSheetDTO.Builder builder() {
        return new BalanceSheetDTO.Builder();
    }

    public static final class Builder {

        private LongValue       endDate;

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

        private Builder(){

        }

        public BalanceSheetDTO build() {
            return new BalanceSheetDTO(this);
        }

        public BalanceSheetDTO.Builder endDate(LongValue endDate) {
            this.endDate = endDate;
            return this;
        }

        public BalanceSheetDTO.Builder cashEquivalents(BigDecimalValue cashEquivalents) {
            this.cashEquivalents = cashEquivalents;
            return this;
        }

        public BalanceSheetDTO.Builder billReceivable(BigDecimalValue billReceivable) {
            this.billReceivable = billReceivable;
            return this;
        }

        public BalanceSheetDTO.Builder accountReceivable(BigDecimalValue accountReceivable) {
            this.accountReceivable = accountReceivable;
            return this;
        }

        public BalanceSheetDTO.Builder otherReceivable(BigDecimalValue otherReceivable) {
            this.otherReceivable = otherReceivable;
            return this;
        }

        public BalanceSheetDTO.Builder advancePayment(BigDecimalValue advancePayment) {
            this.advancePayment = advancePayment;
            return this;
        }

        public BalanceSheetDTO.Builder inventories(BigDecimalValue inventories) {
            this.inventories = inventories;
            return this;
        }

        public BalanceSheetDTO.Builder totalCurrentAssets(BigDecimalValue totalCurrentAssets) {
            this.totalCurrentAssets = totalCurrentAssets;
            return this;
        }

        public BalanceSheetDTO.Builder holdForSaleAssets(BigDecimalValue holdForSaleAssets) {
            this.holdForSaleAssets = holdForSaleAssets;
            return this;
        }

        public BalanceSheetDTO.Builder fixedAssets(BigDecimalValue fixedAssets) {
            this.fixedAssets = fixedAssets;
            return this;
        }

        public BalanceSheetDTO.Builder construInProcess(BigDecimalValue construInProcess) {
            this.construInProcess = construInProcess;
            return this;
        }

        public BalanceSheetDTO.Builder goodWill(BigDecimalValue goodWill) {
            this.goodWill = goodWill;
            return this;
        }

        public BalanceSheetDTO.Builder totalAssets(BigDecimalValue totalAssets) {
            this.totalAssets = totalAssets;
            return this;
        }

        public BalanceSheetDTO.Builder advanceReceipts(StringValue advanceReceipts) {
            this.advanceReceipts = advanceReceipts;
            return this;
        }

        public BalanceSheetDTO.Builder totalCurrentLiability(StringValue totalCurrentLiability) {
            this.totalCurrentLiability = totalCurrentLiability;
            return this;
        }

        public BalanceSheetDTO.Builder totalNonCurrentLiability(StringValue totalNonCurrentLiability) {
            this.totalNonCurrentLiability = totalNonCurrentLiability;
            return this;
        }

        public BalanceSheetDTO.Builder totalLiability(BigDecimalValue totalLiability) {
            this.totalLiability = totalLiability;
            return this;
        }

        public BalanceSheetDTO.Builder surplusReserveFund(StringValue surplusReserveFund) {
            this.surplusReserveFund = surplusReserveFund;
            return this;
        }

        public BalanceSheetDTO.Builder retainedProfit(StringValue retainedProfit) {
            this.retainedProfit = retainedProfit;
            return this;
        }

        public BalanceSheetDTO.Builder sEWithoutMI(StringValue sEWithoutMI) {
            this.sEWithoutMI = sEWithoutMI;
            return this;
        }

        public BalanceSheetDTO.Builder minorityInterests(StringValue minorityInterests) {
            this.minorityInterests = minorityInterests;
            return this;
        }

        public BalanceSheetDTO.Builder totalShareholderEquity(BigDecimalValue totalShareholderEquity) {
            this.totalShareholderEquity = totalShareholderEquity;
            return this;
        }

        public BalanceSheetDTO.Builder billAccReceivable(BigDecimalValue billAccReceivable) {
            this.billAccReceivable = billAccReceivable;
            return this;
        }

        public BalanceSheetDTO.Builder contractLiability(BigDecimalValue contractLiability) {
            this.contractLiability = contractLiability;
            return this;
        }

        public BalanceSheetDTO.Builder contractualAssets(StringValue contractualAssets) {
            this.contractualAssets = contractualAssets;
            return this;
        }

        public BalanceSheetDTO.Builder notAccountsPayable(BigDecimalValue notAccountsPayable) {
            this.notAccountsPayable = notAccountsPayable;
            return this;
        }

    }

}
