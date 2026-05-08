package com.stock.financial.model.news;

import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.dto.futu.DateTimeValue;
import com.stock.financial.dto.futu.StringValue;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class KeyIndicatorsData implements FinancialData {

    private String          code;

    private String          date;

    private DateTimeValue   endDate;

    /** ROE Weighted */
    private StringValue     roeWeighted;

    /**
     * Net Profit Ratio（销售净利率/净利率）
     */
    private BigDecimalValue netProfitRatio;

    /**
     * Gross Income Ratio（销售毛利率/毛利率）
     */
    private StringValue     grossIncomeRatio;

    /**
     * Recurrent Net Profit（归属净利润）
     */
    private BigDecimalValue netProfit;

    /**
     * Recurrent Net Profit(扣非净利润)
     */
    private BigDecimalValue netProfitCut;

    /**
     * Operating Profit Ratio（营业利润率）
     */
    private BigDecimalValue operatingProfitRatio;

    /**
     * Debt Assets Ratio
     */
    private BigDecimalValue debtAssetsRatio;

    /**
     * ROA(总资产净利率)
     */
    private BigDecimalValue roa;

    @Override
    public DateTimeValue getDataKey() {
        return endDate;
    }

    @Override
    public String getCode() {
        return code;
    }

    public KeyIndicatorsData(String code){
        this.code = code;
    }

    public KeyIndicatorsData(){
    }

    public String getDate() {
        return endDate.getRawValue().toString("yyyy/MM/dd");
    }

    /**
     * builder constructor.
     *
     * @param builder builder
     */
    public KeyIndicatorsData(KeyIndicatorsData.Builder builder){
        this.code = builder.code;
        this.endDate = builder.endDate;
        this.roeWeighted = builder.roeWeighted;
        this.netProfitRatio = builder.netProfitRatio;
        this.grossIncomeRatio = builder.grossIncomeRatio;
        this.netProfit = builder.netProfit;
        this.netProfitCut = builder.netProfitCut;
        this.operatingProfitRatio = builder.operatingProfitRatio;
        this.debtAssetsRatio = builder.debtAssetsRatio;
        this.roa = builder.roa;
    }

    /**
     * class builder.
     *
     * @return Builder
     */
    public static KeyIndicatorsData.Builder builder() {
        return new KeyIndicatorsData.Builder();
    }

    public static final class Builder {

        private String          code;
        private DateTimeValue   endDate;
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

        public KeyIndicatorsData build() {
            return new KeyIndicatorsData(this);
        }

        public KeyIndicatorsData.Builder code(String code) {
            this.code = code;
            return this;
        }

        public KeyIndicatorsData.Builder endDate(DateTimeValue endDate) {
            this.endDate = endDate;
            return this;
        }

        public KeyIndicatorsData.Builder roeWeighted(StringValue roeWeighted) {
            this.roeWeighted = roeWeighted;
            return this;
        }

        /** Net Profit Ratio */
        public KeyIndicatorsData.Builder netProfitRatio(BigDecimalValue netProfitRatio) {
            this.netProfitRatio = netProfitRatio;
            return this;
        }

        /** Gross Income Ratio */
        public KeyIndicatorsData.Builder grossIncomeRatio(StringValue grossIncomeRatio) {
            this.grossIncomeRatio = grossIncomeRatio;
            return this;
        }

        /** Net Profit（归属净利润） */
        public KeyIndicatorsData.Builder netProfit(BigDecimalValue netProfit) {
            this.netProfit = netProfit;
            return this;
        }

        /** Recurrent Net Profit(扣非净利润) */
        public KeyIndicatorsData.Builder netProfitCut(BigDecimalValue netProfitCut) {
            this.netProfitCut = netProfitCut;
            return this;
        }

        public KeyIndicatorsData.Builder operatingProfitRatio(BigDecimalValue operatingProfitRatio) {
            this.operatingProfitRatio = operatingProfitRatio;
            return this;
        }

        /** Debt Assets Ratio */
        public KeyIndicatorsData.Builder debtAssetsRatio(BigDecimalValue debtAssetsRatio) {
            this.debtAssetsRatio = debtAssetsRatio;
            return this;
        }

        /** ROA(总资产净利率) */
        public KeyIndicatorsData.Builder roa(BigDecimalValue roa) {
            this.roa = roa;
            return this;
        }
    }

}
