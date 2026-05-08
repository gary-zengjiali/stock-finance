package com.stock.financial.model.news;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.stock.financial.cache.BalanceSheetDataCache;
import com.stock.financial.cache.IncomeStatementDataCache;
import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.dto.futu.DateTimeValue;
import com.stock.financial.dto.futu.StringValue;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IncomeStatementData implements FinancialData {

    private String          code;

    private String          date;

    private DateTimeValue   endDate;

    /**
     * Total operating revenue(营业总收入)
     */
    private BigDecimalValue totalOperatingRevenue;

    /** Operating revenue */
    private BigDecimalValue operatingRevenue;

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

    /**
     * total profit
     */
    private BigDecimalValue totalProfit;

    /**
     * net profit
     */
    private BigDecimalValue netProfit;

    /** 归属于母公司所有者的净利润 */
    private BigDecimalValue nPParentCompanyOwners;

    /**
     * Operating expense(销售费用/营业费用)
     */
    private BigDecimalValue operatingExpense;

    /**
     * Invest income(投资净收益)
     */
    private BigDecimalValue investIncome;

    /**
     * 营业总收入占比年度比重
     */
    private BigDecimalValue totalOperatingRevenuePoa;

    /**
     * 净利润占比年度比重
     */
    private BigDecimalValue netProfitPoa;

    /**
     * 净收入转化率
     */
    private BigDecimalValue revenueConversionRatio;

    /**
     * 净利润/(资产-货币）（货币外资产收益率）
     */
    private BigDecimalValue returnAssets;

    public String getDate() {
        return endDate.getRawValue().toString("yyyy/MM/dd");
    }

    public IncomeStatementData(String code){
        this.code = code;
    }

    public IncomeStatementData(){
    }

    @Override
    public DateTimeValue getDataKey() {
        return endDate;
    }

    /**
     * 收入占比总资产
     *
     * @return 收入占比总资产
     */
    public BigDecimalValue getOperatingRevenueTotalAssetsRatio() {
        BalanceSheetData balanceSheet = BalanceSheetDataCache.getInstance().obtain(getCode(), getDataKey().getDate());
        if (balanceSheet == null) {
            return BigDecimalValue.empty();
        }
        BigDecimal totalAssets = balanceSheet.getTotalAssets().getRawValue();
        BigDecimal operatingRevenue = getOperatingRevenue().getRawValue();
        if (operatingRevenue == null) {
            return BigDecimalValue.ofPercentRatio(BigDecimal.ZERO, BigDecimal.ZERO);
        }
        BigDecimal result = operatingRevenue.divide(totalAssets, 7, RoundingMode.HALF_UP);
        return BigDecimalValue.ofPercentRatio(result, result);
    }

    /**
     * 管理费用和收入占比
     *
     * @return 管理费用和收入占比
     */
    public BigDecimalValue getAdministrationExpenseOperatingRevenueRatio() {
        BigDecimal administrationExpense = getAdministrationExpense().getRawValue();
        BigDecimal operatingRevenue = getOperatingRevenue().getRawValue();
        if (operatingRevenue == null) {
            return BigDecimalValue.ofPercentRatio(BigDecimal.ZERO, BigDecimal.ZERO);
        }
        if (operatingRevenue.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimalValue.ofPercentRatio(BigDecimal.ZERO, BigDecimal.ZERO);
        }
        if (administrationExpense == null) {
            return BigDecimalValue.ofPercentRatio(BigDecimal.ZERO, BigDecimal.ZERO);
        }

        BigDecimal result = administrationExpense.divide(operatingRevenue, 7, RoundingMode.HALF_UP);
        return BigDecimalValue.ofPercentRatio(result, result);
    }

    /**
     * 计算利润率
     * 
     * @return 利润率
     */
    public BigDecimalValue calcGrowthRatio() {
        // 1.计算当前的营业利润率
        BigDecimal currentValue = calcOperatingProfitMargin(this);
        // 2.获取去年的收入数据
        IncomeStatementData lastData = IncomeStatementDataCache.getInstance().obtain(getCode(), endDate.getLastDate());
        // 3.计算去年的营业利润率
        BigDecimal lastValue = calcOperatingProfitMargin(lastData);
        // 4.计算营业利润率增长率
        BigDecimal increaseRatio = calcGrowthRatio(currentValue, lastValue);
        return BigDecimalValue.ofPercentRatio(currentValue, increaseRatio);
    }

    /**
     * 计算营业利润率增长
     *
     * @param currentVal 当前值
     * @param lastVal 去年或前一个季度
     * @return 同比营业利润率增长
     */
    private BigDecimal calcGrowthRatio(BigDecimal currentVal, BigDecimal lastVal) {
        BigDecimal value = currentVal.subtract(lastVal);
        if (lastVal.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return value.divide(lastVal, 7, RoundingMode.HALF_UP);
    }

    /**
     * 计算营业利润率
     * 
     * @param data the dincome Statement data
     * @return 营业利润率
     */
    private BigDecimal calcOperatingProfitMargin(IncomeStatementData data) {
        if (data == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal totalOperatingRevenue = data.getTotalOperatingRevenue().getRawValue();
        BigDecimal operatingProfit = data.getOperatingProfit().getRawValue();
        if (totalOperatingRevenue == null) {
            return BigDecimal.ZERO;
        }
        if (operatingProfit == null) {
            return BigDecimal.ZERO;
        }
        return operatingProfit.divide(totalOperatingRevenue, 7, RoundingMode.HALF_UP);
    }

    /**
     * builder constructor.
     *
     * @param builder builder
     */
    public IncomeStatementData(IncomeStatementData.Builder builder){

        this.code = builder.code;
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
    public static IncomeStatementData.Builder builder() {
        return new IncomeStatementData.Builder();
    }

    public static final class Builder {

        private Builder(){

        }

        public IncomeStatementData build() {
            return new IncomeStatementData(this);
        }

        private String          code;
        private DateTimeValue   endDate;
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

        public IncomeStatementData.Builder endDate(DateTimeValue endDate) {
            this.endDate = endDate;
            return this;
        }

        public IncomeStatementData.Builder code(String code) {
            this.code = code;
            return this;
        }

        public IncomeStatementData.Builder totalOperatingRevenue(BigDecimalValue totalOperatingRevenue) {
            this.totalOperatingRevenue = totalOperatingRevenue;
            return this;
        }

        public IncomeStatementData.Builder operatingRevenue(BigDecimalValue operatingRevenue) {
            this.operatingRevenue = operatingRevenue;
            return this;
        }

        public IncomeStatementData.Builder operatingCost(BigDecimalValue operatingCost) {
            this.operatingCost = operatingCost;
            return this;
        }

        public IncomeStatementData.Builder administrationExpense(BigDecimalValue administrationExpense) {
            this.administrationExpense = administrationExpense;
            return this;
        }

        public IncomeStatementData.Builder financialExpense(BigDecimalValue financialExpense) {
            this.financialExpense = financialExpense;
            return this;
        }

        public IncomeStatementData.Builder assetImpairmentLoss(StringValue assetImpairmentLoss) {
            this.assetImpairmentLoss = assetImpairmentLoss;
            return this;
        }

        public IncomeStatementData.Builder totalOperatingCost(BigDecimalValue totalOperatingCost) {
            this.totalOperatingCost = totalOperatingCost;
            return this;
        }

        public IncomeStatementData.Builder otherNetRevenue(StringValue otherNetRevenue) {
            this.otherNetRevenue = otherNetRevenue;
            return this;
        }

        public IncomeStatementData.Builder operatingProfit(BigDecimalValue operatingProfit) {
            this.operatingProfit = operatingProfit;
            return this;
        }

        public IncomeStatementData.Builder nonoperatingIncome(BigDecimalValue nonoperatingIncome) {
            this.nonoperatingIncome = nonoperatingIncome;
            return this;
        }

        public IncomeStatementData.Builder totalProfit(BigDecimalValue totalProfit) {
            this.totalProfit = totalProfit;
            return this;
        }

        public IncomeStatementData.Builder netProfit(BigDecimalValue netProfit) {
            this.netProfit = netProfit;
            return this;
        }

        public IncomeStatementData.Builder nPParentCompanyOwners(BigDecimalValue nPParentCompanyOwners) {
            this.nPParentCompanyOwners = nPParentCompanyOwners;
            return this;
        }

        public IncomeStatementData.Builder operatingExpense(BigDecimalValue operatingExpense) {
            this.operatingExpense = operatingExpense;
            return this;
        }

        public IncomeStatementData.Builder investIncome(BigDecimalValue investIncome) {
            this.investIncome = investIncome;
            return this;
        }
    }

}
