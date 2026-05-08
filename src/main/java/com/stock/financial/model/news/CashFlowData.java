package com.stock.financial.model.news;

import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.dto.futu.DateTimeValue;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CashFlowData implements FinancialData {

    private String          code;

    private String          date;

    private DateTimeValue   endDate;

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

    public CashFlowData(String code){
        this.code = code;
    }

    public CashFlowData(){
    }

    @Override
    public DateTimeValue getDataKey() {
        return endDate;
    }

    public String getDate() {
        return endDate.getRawValue().toString("yyyy/MM/dd");
    }

    /**
     * builder constructor.
     *
     * @param builder builder
     */
    public CashFlowData(CashFlowData.Builder builder){
        this.code = builder.code;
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
    public static CashFlowData.Builder builder() {
        return new CashFlowData.Builder();
    }

    public static final class Builder {

        private Builder(){

        }

        public CashFlowData build() {
            return new CashFlowData(this);
        }

        private String          code;

        private DateTimeValue   endDate;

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

        public CashFlowData.Builder endDate(DateTimeValue endDate) {
            this.endDate = endDate;
            return this;
        }

        public CashFlowData.Builder code(String code) {
            this.code = code;
            return this;
        }

        public CashFlowData.Builder goodsSaleServiceRenderCash(BigDecimalValue goodsSaleServiceRenderCash) {
            this.goodsSaleServiceRenderCash = goodsSaleServiceRenderCash;
            return this;
        }

        public CashFlowData.Builder subtotalOperateCashInflow(BigDecimalValue subtotalOperateCashInflow) {
            this.subtotalOperateCashInflow = subtotalOperateCashInflow;
            return this;
        }

        public CashFlowData.Builder subtotalOperateCashOutflow(BigDecimalValue subtotalOperateCashOutflow) {
            this.subtotalOperateCashOutflow = subtotalOperateCashOutflow;
            return this;
        }

        public CashFlowData.Builder netOperateCashFlow(BigDecimalValue netOperateCashFlow) {
            this.netOperateCashFlow = netOperateCashFlow;
            return this;
        }
    }
}
