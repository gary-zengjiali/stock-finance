package com.stock.financial.dto.futu;

import com.stock.financial.dto.BaseDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class KeyIndicators extends BaseDTO {

    private StringValue     currencyUnit;
    private LongValue       endDate;
    private StringValue     basicEPS;
    private StringValue     dilutedEPS;
    private StringValue     ePS;
    private StringValue     ePSTTM;
    private StringValue     netAssetPS;
    private StringValue     totalOperatingRevenuePS;
    private StringValue     mainIncomePS;
    private StringValue     operatingRevenuePSTTM;
    private StringValue     operProfitPS;
    private StringValue     eBITPS;
    private StringValue     capitalSurplusFundPS;
    private StringValue     surplusReserveFundPS;
    private StringValue     accumulationFundPS;
    private StringValue     undividedProfit;
    private StringValue     retainedEarningsPS;
    private StringValue     operCashFlowPS;
    private StringValue     operCashFlowPSTTM;
    private StringValue     cashFlowPS;
    private StringValue     cashFlowPSTTM;
    private StringValue     enterpriseFCFPS;
    private StringValue     shareHolderFCFPS;
    private StringValue     rOEAvg;
    /** ROE Weighted */
    private StringValue     rOEWeighted;

    private StringValue     rOE;
    private StringValue     rOECut;
    private StringValue     rOECutWeighted;
    private StringValue     rOETTM;
    private StringValue     rOA_EBIT;
    private StringValue     rOA_EBITTTM;

    /** ROA(总资产净利率) */
    private BigDecimalValue rOA;
    private StringValue     rOATTM;

    private StringValue     rOIC;

    /** Net Profit Ratio */
    private BigDecimalValue netProfitRatio;

    private StringValue     netProfitRatioTTM;

    /** Gross Income Ratio */
    private StringValue     grossIncomeRatio;

    private StringValue     grossIncomeRatioTTM;
    private StringValue     salesCostRatio;
    private StringValue     periodCostsRate;
    private StringValue     periodCostsRateTTM;
    private StringValue     nPToTOR;
    private StringValue     nPToTORTTM;
    private StringValue     operatingProfitToTOR;
    private StringValue     operatingProfitToTORTTM;
    private StringValue     eBITToTOR;
    private StringValue     eBITToTORTTM;
    private StringValue     tOperatingCostToTOR;
    private StringValue     tOperatingCostToTORTTM;
    private StringValue     operatingExpenseRate;
    private StringValue     operatingExpenseRateTTM;
    private StringValue     adminiExpenseRate;
    private StringValue     adminiExpenseRateTTM;
    private StringValue     financialExpenseRate;
    private StringValue     financialExpenseRateTTM;
    private StringValue     assetImpaLossToTOR;
    private StringValue     assetImpaLossToTORTTM;

    /** Net Profit（归属净利润） */
    private BigDecimalValue netProfit;
    /** Recurrent Net Profit(扣非净利润) */
    private BigDecimalValue netProfitCut;
    private StringValue     eBIT;
    private StringValue     eBITDA;
    /** Operating Profit Ratio */
    private BigDecimalValue operatingProfitRatio;

    private StringValue     totalProfitCostRatio;
    private StringValue     currentRatio;
    private StringValue     quickRatio;
    private StringValue     superQuickRatio;
    private StringValue     debtEquityRatio;
    private StringValue     sEWithoutMIToTL;
    private StringValue     sEWMIToInterestBearDebt;
    private StringValue     debtTangibleEquityRatio;
    private StringValue     tangibleAToInteBearDebt;
    private StringValue     tangibleAToNetDebt;
    private StringValue     eBITDAToTLiability;
    private StringValue     nOCFToTLiability;
    private StringValue     nOCFToInterestBearDebt;
    private StringValue     nOCFToCurrentLiability;
    private StringValue     nOCFToNetDebt;
    private StringValue     interestCover;
    private StringValue     longDebtToWorkingCapital;
    private StringValue     operCashInToCurrentDebt;
    private StringValue     basicEPSYOY;
    private StringValue     dilutedEPSYOY;
    private StringValue     operatingRevenueGrowRate;
    private StringValue     operProfitGrowRate;
    private StringValue     totalProfeiGrowRate;
    private StringValue     netProfitGrowRate;
    private StringValue     nPParentCompanyYOY;
    private StringValue     nPParentCompanyCutYOY;
    private StringValue     avgNPYOYPastFiveYear;
    private StringValue     netOperateCashFlowYOY;
    private StringValue     operCashPSGrowRate;
    private StringValue     nAORYOY;
    private StringValue     netAssetGrowRate;
    private StringValue     totalAssetGrowRate;
    private StringValue     ePSGrowRateYTD;
    private StringValue     sEWithoutMIGrowRateYTD;
    private StringValue     tAGrowRateYTD;
    private StringValue     sustainableGrowRate;
    private StringValue     operCycle;
    private StringValue     inventoryTRate;
    private StringValue     inventoryTDays;
    private StringValue     aRTRate;
    private StringValue     aRTDays;
    private StringValue     accountsPayablesTRate;
    private StringValue     accountsPayablesTDays;
    private StringValue     currentAssetsTRate;
    private StringValue     fixedAssetTRate;
    private StringValue     equityTRate;
    private StringValue     totalAssetTRate;
    private StringValue     saleServiceCashToOR;
    private StringValue     saleServiceCashToORTTM;
    private StringValue     cashRateOfSales;
    private StringValue     cashRateOfSalesTTM;
    private StringValue     nOCFToOperatingNI;
    private StringValue     nOCFToOperatingNITTM;
    private StringValue     capitalExpenditureToDM;
    private StringValue     cashEquivalentIncrease;
    private StringValue     netOperateCashFlow;
    private StringValue     goodsSaleServiceRenderCash;
    private StringValue     freeCashFlow;
    private StringValue     netProfitCashCover;
    private StringValue     operatingRevenueCashCover;
    private StringValue     operCashInToAsset;
    private StringValue     cashEquivalentPS;
    private StringValue     dividendPS;
    private StringValue     dividendCover;
    private StringValue     cashDividendCover;
    private StringValue     dividendPaidRatio;
    private StringValue     retainedEarningRatio;
    /** Debt Assets Ratio */
    private BigDecimalValue debtAssetsRatio;
    private StringValue     currentAssetsToTA;
    private StringValue     nonCurrentAssetsToTA;
    private StringValue     fixAssetRatio;
    private StringValue     intangibleAssetRatio;
    private StringValue     longDebtToAsset;
    private StringValue     bondsPayableToAsset;
    private StringValue     sEWithoutMIToTotalCapital;
    private StringValue     inteBearDebtToTotalCapital;
    private StringValue     currentLiabilityToTL;
    private StringValue     nonCurrentLiabilityToTL;
    private StringValue     equityToAsset;
    private StringValue     equityMultipler;
    private StringValue     workingCapital;
    private StringValue     longDebtToEquity;
    private StringValue     longAssetFitRate;
    private StringValue     operatingNIToTP;
    private StringValue     operatingMIToTPTTM;
    private StringValue     investRAssociatesToTP;
    private StringValue     investRAssociatesToTPTTM;
    private StringValue     valueChangeNIToTP;
    private StringValue     valueChangeNIToTPTTM;
    private StringValue     netNonOperatingIncomeToTP;
    private StringValue     netNonOIToTPTTM;
    private StringValue     taxesToTP;
    private StringValue     nPCutToTP;
    private StringValue     equityMultipler_DuPont;
    private StringValue     nPPCToNP_DuPont;
    private StringValue     nPToTOR_DuPont;
    private StringValue     nPToTP_DuPont;
    private StringValue     tPToEBIT_DuPont;
    private StringValue     eBITToTOR_DuPont;

    public KeyIndicators(){

    }

    /**
     * builder constructor.
     *
     * @param builder builder
     */
    public KeyIndicators(KeyIndicators.Builder builder){
        this.endDate = builder.endDate;
        this.rOEWeighted = builder.roeWeighted;
        this.netProfitRatio = builder.netProfitRatio;
        this.grossIncomeRatio = builder.grossIncomeRatio;
        this.netProfit = builder.netProfit;
        this.netProfitCut = builder.netProfitCut;
        this.operatingProfitRatio = builder.operatingProfitRatio;
        this.debtAssetsRatio = builder.debtAssetsRatio;
        this.rOA = builder.roa;
    }

    /**
     * class builder.
     *
     * @return Builder
     */
    public static KeyIndicators.Builder builder() {
        return new KeyIndicators.Builder();
    }

    public static final class Builder {

        private LongValue       endDate;
        /** 加权平均净资产收益率 */
        private StringValue     roeWeighted;
        /** Net Profit Ratio */
        private BigDecimalValue netProfitRatio;
        /** Gross Income Ratio */
        private StringValue     grossIncomeRatio;
        /** Net Profit（归属净利润） */
        private BigDecimalValue netProfit;
        /** Recurrent Net Profit(扣非净利润) */
        private BigDecimalValue netProfitCut;
        private BigDecimalValue operatingProfitRatio;
        /** Debt Assets Ratio */
        private BigDecimalValue debtAssetsRatio;
        /** ROA(总资产净利率) */
        private BigDecimalValue roa;

        private Builder(){

        }

        public KeyIndicators build() {
            return new KeyIndicators(this);
        }

        public Builder endDate(LongValue endDate) {
            this.endDate = endDate;
            return this;
        }

        public Builder roeWeighted(StringValue roeWeighted) {
            this.roeWeighted = roeWeighted;
            return this;
        }

        /** Net Profit Ratio */
        public Builder netProfitRatio(BigDecimalValue netProfitRatio) {
            this.netProfitRatio = netProfitRatio;
            return this;
        }

        /** Gross Income Ratio */
        public Builder grossIncomeRatio(StringValue grossIncomeRatio) {
            this.grossIncomeRatio = grossIncomeRatio;
            return this;
        }

        /** Net Profit（归属净利润） */
        public Builder netProfit(BigDecimalValue netProfit) {
            this.netProfit = netProfit;
            return this;
        }

        /** Recurrent Net Profit(扣非净利润) */
        public Builder netProfitCut(BigDecimalValue netProfitCut) {
            this.netProfitCut = netProfitCut;
            return this;
        }

        public Builder operatingProfitRatio(BigDecimalValue operatingProfitRatio) {
            this.operatingProfitRatio = operatingProfitRatio;
            return this;
        }

        /** Debt Assets Ratio */
        public Builder debtAssetsRatio(BigDecimalValue debtAssetsRatio) {
            this.debtAssetsRatio = debtAssetsRatio;
            return this;
        }

        /** ROA(总资产净利率) */
        public Builder roa(BigDecimalValue roa) {
            this.roa = roa;
            return this;
        }
    }

}
