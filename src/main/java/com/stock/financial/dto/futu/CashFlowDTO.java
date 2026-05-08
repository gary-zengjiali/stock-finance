package com.stock.financial.dto.futu;

import com.stock.financial.dto.BaseDTO;
import lombok.Getter;
import lombok.Setter;

/**
 * cash flow
 */
@Getter
@Setter
public class CashFlowDTO extends BaseDTO {

    public CashFlowDTO(){

    }

    private LongValue       endDate;
    private StringValue     infoSource;

    /** Goods sale service render cash(销售商品、提供劳务收到的现金) */
    private BigDecimalValue goodsSaleServiceRenderCash;

    private StringValue     netBorrowingFromCentralBank;
    private StringValue     netBorrowingFromFinanceCo;
    private StringValue     interestAndCommissionCashIn;
    private StringValue     otherCashInRelatedOperate;

    /** Cash outflows from operating activities(经营活动现金流入小计) */
    private BigDecimalValue subtotalOperateCashInflow;

    private StringValue     goodsServicesCashPaid;
    private StringValue     staffBehalfPaid;
    private StringValue     allTaxesPaid;
    private StringValue     netLoanAndAdvanceIncrease;
    private StringValue     netDepositInCBAndIB;
    private StringValue     netLendCapital;
    private StringValue     commissionCashPaid;

    /** Cash outflows from operating activities(经营活动现金流出小计) */
    private BigDecimalValue subtotalOperateCashOutflow;

    private StringValue     adjustmentItemsNOCF;

    /** net cash flows from operating activities(经营活动产生的现金流量净额) */
    private BigDecimalValue netOperateCashFlow;

    private StringValue     investWithdrawalCash;
    private StringValue     investproceeds;
    private StringValue     fixIntanOtherAssetDispoCash;
    private StringValue     netCashDealSubCompany;
    private StringValue     subtotalInvestCashInflow;
    private StringValue     fixIntanOtherAssetAcquiCash;
    private StringValue     investCashPaid;
    private StringValue     netCashFromSubCompany;
    private StringValue     impawnedLoanNetIncrease;
    private StringValue     subtotalInvestCashOutflow;
    private StringValue     netInvestCashFlow;
    private StringValue     cashFromInvest;
    private StringValue     cashFromMinoSInvestSub;
    private StringValue     cashFromBondsIssue;
    private StringValue     cashFromBorrowing;
    private StringValue     subtotalFinanceCashInflow;
    private StringValue     borrowingRepayment;
    private StringValue     dividendInterestPayment;
    private StringValue     subtotalFinanceCashOutflow;
    private StringValue     netFinanceCashFlow;
    private StringValue     exchanRateChangeEffect;
    private StringValue     cashEquivalentIncrease;
    private StringValue     beginPeriodCash;
    private StringValue     otherItemsEffectingCEI;
    private StringValue     adjustmentItemsCEI;
    private StringValue     endPeriodCashEquivalent;
    private StringValue     fixedAssetDepreciation;
    private StringValue     intangibleAssetAmortization;
    private StringValue     deferredExpenseAmort;
    private StringValue     adjustmentItemsCE;
    private StringValue     adjustmentItemsFCIF;
    private StringValue     adjustmentItemsFCOF;
    private StringValue     adjustmentItemsICIF;
    private StringValue     adjustmentItemsICOF;
    private StringValue     adjustmentItemsNFCF;
    private StringValue     adjustmentItemsNICF;
    private StringValue     adjustmentItemsOCIF;
    private StringValue     adjustmentItemsOCOF;
    private StringValue     cashRecIssOthEquIns;
    private StringValue     drawBackLoansCanceled;
    private StringValue     netBuyBack;
    private StringValue     netBuyBackFin;
    private StringValue     netCashForReinsurance;
    private StringValue     netCashRecAgeUTS;
    private StringValue     netCashRecInVTS;
    private StringValue     netDealTradingAssets;
    private StringValue     netDepositIncrease;
    private StringValue     netIncBorFunds;
    private StringValue     netIncCapResBusInv;
    private StringValue     netIncCapResBusOper;
    private StringValue     netIncFinAssTraPurp;
    private StringValue     netInsurerDepositInvestment;
    private StringValue     netOriginalInsuranceCash;
    private StringValue     netReinsuranceCash;
    private StringValue     originalCompensationPaid;
    private StringValue     otherCashFromInvestAct;
    private StringValue     otherCashToInvestAct;
    private StringValue     otherFinanceActCash;
    private StringValue     otherFinanceActPayment;
    private StringValue     otherItemsEffectingCE;
    private StringValue     otherOperateCashPaid;
    private StringValue     policyDividendCashPaid;
    private StringValue     proceedsFromSubToMinoS;
    private StringValue     specialItemsFCIF;
    private StringValue     specialItemsFCOF;
    private StringValue     specialItemsICIF;
    private StringValue     specialItemsICOF;
    private StringValue     specialItemsOCIF;
    private StringValue     specialItemsOCOF;
    private StringValue     taxLevyRefund;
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
    public CashFlowDTO(CashFlowDTO.Builder builder){
        this.endDate = builder.endDate;
        this.goodsSaleServiceRenderCash = builder.goodsSaleServiceRenderCash;
        this.subtotalOperateCashInflow = builder.subtotalOperateCashInflow;
        this.subtotalOperateCashOutflow = builder.subtotalOperateCashOutflow;
        this.netOperateCashFlow = builder.netOperateCashFlow;
    }

    /**
     * class builder.
     *
     * @return Builder
     */
    public static CashFlowDTO.Builder builder() {
        return new CashFlowDTO.Builder();
    }

    public static final class Builder {

        private Builder(){

        }

        public CashFlowDTO build() {
            return new CashFlowDTO(this);
        }

        private LongValue       endDate;

        /**
         * Goods sale service render cash(销售商品、提供劳务收到的现金)
         */
        private BigDecimalValue goodsSaleServiceRenderCash;

        /**
         * Cash outflows from operating activities(经营活动现金流入小计)
         */
        private BigDecimalValue subtotalOperateCashInflow;

        /**
         * Cash outflows from operating activities(经营活动现金流出小计)
         */
        private BigDecimalValue subtotalOperateCashOutflow;

        /**
         * net cash flows from operating activities(经营活动产生的现金流量净额)
         */
        private BigDecimalValue netOperateCashFlow;

        public Builder endDate(LongValue endDate) {
            this.endDate = endDate;
            return this;
        }

        public Builder goodsSaleServiceRenderCash(BigDecimalValue goodsSaleServiceRenderCash) {
            this.goodsSaleServiceRenderCash = goodsSaleServiceRenderCash;
            return this;
        }

        public Builder subtotalOperateCashInflow(BigDecimalValue subtotalOperateCashInflow) {
            this.subtotalOperateCashInflow = subtotalOperateCashInflow;
            return this;
        }

        public Builder subtotalOperateCashOutflow(BigDecimalValue subtotalOperateCashOutflow) {
            this.subtotalOperateCashOutflow = subtotalOperateCashOutflow;
            return this;
        }

        public Builder netOperateCashFlow(BigDecimalValue netOperateCashFlow) {
            this.netOperateCashFlow = netOperateCashFlow;
            return this;
        }
    }

}
