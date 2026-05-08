package com.stock.financial.dto.futu;

import com.stock.financial.dto.BaseDTO;

import lombok.Getter;
import lombok.Setter;

/**
 * income statement
 */
@Getter
@Setter
public class IncomeStatementDTO extends BaseDTO {

    private LongValue       endDate;
    private StringValue     infoSource;
    /** Operating revenue */
    private BigDecimalValue operatingRevenue;
    private StringValue     otherOperatingRevenue;

    /** Total operating revenue(营业总收入) */
    private BigDecimalValue totalOperatingRevenue;

    private StringValue     operatingPayout;
    private StringValue     otherOperatingCost;

    /**
     * operating cost(营业成本)
     */
    private BigDecimalValue operatingCost;

    /**
     * Administration expense(管理费用)
     */
    private BigDecimalValue administrationExpense;

    /**
     * Financialexpense(财务费用)
     */
    private BigDecimalValue financialExpense;

    private StringValue     assetImpairmentLoss;
    /**
     * Total operating cost(营业总成本)
     */
    private BigDecimalValue totalOperatingCost;

    private StringValue     otherNetRevenue;
    /**
     * Operating profit(营业利润)
     */
    private BigDecimalValue operatingProfit;

    /**
     * add:non operating income(营业外收入)
     */
    private BigDecimalValue nonoperatingIncome;

    private StringValue     nonoperatingExpense;

    /**
     * total profit
     */
    private BigDecimalValue totalProfit;

    private StringValue     incomeTaxCost;
    /**
     * net profit（近利润）
     */
    private BigDecimalValue netProfit;
    /** 归属于母公司所有者的净利润 */
    private BigDecimalValue nPParentCompanyOwners;
    private StringValue     minorityProfit;
    private StringValue     otherItemsEffectingNPP;
    private StringValue     adjustedItemsEffectingNPP;
    private StringValue     basicEPS;
    private StringValue     dilutedEPS;
    private StringValue     interestIncome;
    private StringValue     interestExpense;
    private StringValue     netInterestIncome;
    private StringValue     commissionIncome;
    private StringValue     commissionExpense;
    private StringValue     netCommissionIncome;
    private StringValue     policyDividendPayout;
    private StringValue     reinsuranceCost;
    private StringValue     operatingAndAdminExpense;
    private StringValue     insuranceCommissionExpense;
    private StringValue     operatingTaxSurcharges;

    /**
     * Operating expense(销售费用/营业费用)
     */
    private BigDecimalValue operatingExpense;
    private StringValue     operSustNetP;
    private StringValue     interestFinExp;
    private StringValue     adjustedItemsEffectingCI;
    private StringValue     adjustedItemsEffectingNP;
    private StringValue     adjustedItemsEffectingOP;
    private StringValue     adjustedItemsEffectingPCI;
    private StringValue     adjustedItemsEffectingTP;
    private StringValue     adjustmentItemsOR;
    private StringValue     adjustmentItemsTOC;
    private StringValue     amortizationExpense;
    private StringValue     amortizationPremiumReserve;
    private StringValue     amortizationReinsuranceCost;
    private StringValue     assetDealIncome;
    private StringValue     cIMinorityOwners;
    private StringValue     cIParentCompanyOwners;
    private StringValue     compensationExpense;
    private StringValue     creditImpairmentL;
    private StringValue     disconOperNetP;
    private StringValue     exchangeIncome;
    private StringValue     fairValueChangeIncome;
    private StringValue     interestIncomeFin;
    /**
     * Invest income(投资净收益)
     */
    private BigDecimalValue investIncome;
    private StringValue     investIncomeAssociates;
    private StringValue     netOpenHedgeIncome;
    private StringValue     netProxySecuIncome;
    private StringValue     netSubIssueSecuIncome;
    private StringValue     netTrustIncome;
    private StringValue     nonCurrentAssetssDealLoss;
    private StringValue     oCIMinorityOwners;
    private StringValue     oCIParentCompanyOwners;
    private StringValue     otherCompositeIncome;
    private StringValue     otherItemsEffectingNP;
    private StringValue     otherItemsEffectingOP;
    private StringValue     otherItemsEffectingTP;
    private StringValue     otherRevenue;
    private StringValue     premiumReserve;
    private StringValue     premiumsEarned;
    private StringValue     premiumsIncome;
    private StringValue     rAndD;
    private StringValue     refundedPremiums;
    private StringValue     reinsurance;
    private StringValue     reinsuranceIncome;
    private StringValue     specialItemsOR;
    private StringValue     specialItemsTOC;
    private StringValue     totalCompositeIncome;
    private StringValue     uncertainedInvestmentLosses;
    private StringValue     unearnedPremiumReserve;
    private StringValue     accountingStandards;
    private StringValue     infoPublDate;
    private StringValue     auditorReport;
    private StringValue     auditor;
    private StringValue     currencyUnit;

    public IncomeStatementDTO(){

    }

    /**
     * builder constructor.
     *
     * @param builder builder
     */
    public IncomeStatementDTO(IncomeStatementDTO.Builder builder){

        this.endDate = builder.endDate;
        this.totalOperatingRevenue = builder.totalOperatingRevenue;
        this.operatingRevenue = builder.operatingRevenue;
        this.operatingCost = builder.operatingCost;
        this.administrationExpense = builder.administrationExpense;
        this.financialExpense = builder.financialExpense;
        this.assetImpairmentLoss = builder.assetImpairmentLoss;
        this.totalOperatingCost = builder.totalOperatingCost;
        this.otherNetRevenue = builder.otherNetRevenue;
        this.operatingProfit = builder.operatingProfit;
        this.nonoperatingIncome = builder.nonoperatingIncome;
        this.totalProfit = builder.totalProfit;
        this.netProfit = builder.netProfit;
        this.nPParentCompanyOwners = builder.nPParentCompanyOwners;
        this.operatingExpense = builder.operatingExpense;
        this.investIncome = builder.investIncome;
    }

    /**
     * class builder.
     *
     * @return Builder
     */
    public static IncomeStatementDTO.Builder builder() {
        return new IncomeStatementDTO.Builder();
    }

    public static final class Builder {

        private Builder(){

        }

        public IncomeStatementDTO build() {
            return new IncomeStatementDTO(this);
        }

        private LongValue       endDate;
        private BigDecimalValue totalOperatingRevenue;
        /** Operating revenue */
        private BigDecimalValue operatingRevenue;
        private BigDecimalValue operatingCost;
        private BigDecimalValue administrationExpense;
        private BigDecimalValue financialExpense;
        private StringValue     assetImpairmentLoss;
        private BigDecimalValue totalOperatingCost;
        private StringValue     otherNetRevenue;
        private BigDecimalValue operatingProfit;
        private BigDecimalValue nonoperatingIncome;
        private BigDecimalValue totalProfit;
        private BigDecimalValue netProfit;
        /** 归属于母公司所有者的净利润 */
        private BigDecimalValue nPParentCompanyOwners;
        private BigDecimalValue operatingExpense;
        private BigDecimalValue investIncome;

        public Builder endDate(LongValue endDate) {
            this.endDate = endDate;
            return this;
        }

        public Builder totalOperatingRevenue(BigDecimalValue totalOperatingRevenue) {
            this.totalOperatingRevenue = totalOperatingRevenue;
            return this;
        }

        public Builder operatingRevenue(BigDecimalValue operatingRevenue) {
            this.operatingRevenue = operatingRevenue;
            return this;
        }

        public Builder operatingCost(BigDecimalValue operatingCost) {
            this.operatingCost = operatingCost;
            return this;
        }

        public Builder administrationExpense(BigDecimalValue administrationExpense) {
            this.administrationExpense = administrationExpense;
            return this;
        }

        public Builder financialExpense(BigDecimalValue financialExpense) {
            this.financialExpense = financialExpense;
            return this;
        }

        public Builder assetImpairmentLoss(StringValue assetImpairmentLoss) {
            this.assetImpairmentLoss = assetImpairmentLoss;
            return this;
        }

        public Builder totalOperatingCost(BigDecimalValue totalOperatingCost) {
            this.totalOperatingCost = totalOperatingCost;
            return this;
        }

        public Builder otherNetRevenue(StringValue otherNetRevenue) {
            this.otherNetRevenue = otherNetRevenue;
            return this;
        }

        public Builder operatingProfit(BigDecimalValue operatingProfit) {
            this.operatingProfit = operatingProfit;
            return this;
        }

        public Builder nonoperatingIncome(BigDecimalValue nonoperatingIncome) {
            this.nonoperatingIncome = nonoperatingIncome;
            return this;
        }

        public Builder totalProfit(BigDecimalValue totalProfit) {
            this.totalProfit = totalProfit;
            return this;
        }

        public Builder netProfit(BigDecimalValue netProfit) {
            this.netProfit = netProfit;
            return this;
        }

        public Builder nPParentCompanyOwners(BigDecimalValue nPParentCompanyOwners) {
            this.nPParentCompanyOwners = nPParentCompanyOwners;
            return this;
        }

        public Builder operatingExpense(BigDecimalValue operatingExpense) {
            this.operatingExpense = operatingExpense;
            return this;
        }

        public Builder investIncome(BigDecimalValue investIncome) {
            this.investIncome = investIncome;
            return this;
        }
    }

}
