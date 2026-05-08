package com.stock.financial.transfer;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.joda.time.DateTime;

import com.stock.financial.dto.dc.OperateProfitDetailDTO;
import com.stock.financial.dto.futu.*;
import com.stock.financial.dto.xq.XQIncomeStatementDTO;
import com.stock.financial.model.news.IncomeStatementData;
import com.stock.financial.utils.DateUtil;

/**
 * @ClassName: IncomeStatementDataTransfer
 * @description: TODO
 * @author: gary
 * @date: Created in 2024/10/16
 * @Version: 1.0
 **/
public enum IncomeStatementDataTransfer {

                                         /** The constant INSTANCE. */
                                         INSTANCE;

    /**
     * Map to data all list.
     * 
     * @param list the xq data
     * @return the list
     */
    public List<IncomeStatementDTO> mapToDataAll(final List<XQIncomeStatementDTO> list) {
        return Optional.ofNullable(list).map(v -> v.stream().map(this::mapToData).collect(Collectors.toList())).orElse(null);
    }

    /**
     * Map to data meta data.
     * 
     * @param dto the xq list dto
     * @return the balance sheet data
     */
    public IncomeStatementDTO mapToData(final XQIncomeStatementDTO dto) {
        return Optional.ofNullable(dto).map(v -> IncomeStatementDTO.builder()
                                                                   // endDate
                                                                   .endDate(new LongValue(v.getReportDate() / 1000))

                                                                   .totalOperatingRevenue(BigDecimalValue.ofAmount(v.getTotalRevenue()))

                                                                   .operatingRevenue(BigDecimalValue.ofAmount(v.getRevenue()))

                                                                   .operatingCost(BigDecimalValue.ofAmount(v.getOperatingCost()))

                                                                   .administrationExpense(BigDecimalValue.ofAmount(v.getManageFee()))

                                                                   .financialExpense(BigDecimalValue.ofAmount(v.getFinancingExpenses()))

                                                                   .assetImpairmentLoss(StringValue.ofAmount(v.getAssetImpairmentLoss()))

                                                                   .totalOperatingCost(BigDecimalValue.ofAmount(v.getOperatingCosts()))

                                                                   .otherNetRevenue(StringValue.ofAmount(v.getOtherIncome()))

                                                                   .operatingProfit(BigDecimalValue.ofAmount(v.getOp()))

                                                                   .nonoperatingIncome(BigDecimalValue.ofAmount(v.getNonOperatingIncome()))

                                                                   .totalProfit(BigDecimalValue.ofAmount(v.getProfitTotalAmt()))

                                                                   .netProfit(BigDecimalValue.ofAmount(v.getNetProfit()))

                                                                   .operatingExpense(BigDecimalValue.ofAmount(v.getSalesFee()))

                                                                   .investIncome(BigDecimalValue.ofAmount(v.getInvestIncome())).build()).orElse(null);
    }

    /**
     * Map to data meta data.
     *
     * @param o the dc list dto
     * @return the balance sheet data
     */
    public IncomeStatementData mapToData(final OperateProfitDetailDTO o) {
        return Optional.ofNullable(o).map(v -> IncomeStatementData.builder()
                                                                  // endDate
                                                                  .endDate(new DateTimeValue(new DateTime(new DateTime(DateUtil.parse(o.getREPORT_DATE())))))

                                                                  .code(o.getSECURITY_CODE())

                                                                  .totalOperatingRevenue(BigDecimalValue.ofAmountWithPercentRounded(o.getTOTAL_OPERATE_INCOME(),
                                                                                                                                    o.getTOTAL_OPERATE_INCOME_YOY()))

                                                                  .operatingRevenue(BigDecimalValue.ofAmountWithPercentRounded(o.getOPERATE_INCOME(),
                                                                                                                               o.getOPERATE_INCOME_YOY()))

                                                                  .operatingCost(BigDecimalValue.ofAmountWithPercentRounded(o.getOPERATE_COST(),
                                                                                                                            o.getOPERATE_COST_YOY()))

                                                                  .administrationExpense(BigDecimalValue.ofAmountWithPercentRounded(o.getMANAGE_EXPENSE(),
                                                                                                                                    o.getMANAGE_EXPENSE_YOY()))

                                                                  .financialExpense(BigDecimalValue.ofAmountWithPercentRounded(o.getFINANCE_EXPENSE(),
                                                                                                                               o.getFINANCE_EXPENSE_YOY()))

                                                                  .totalOperatingCost(BigDecimalValue.ofAmountWithPercentRounded(o.getTOTAL_OPERATE_COST(),
                                                                                                                                 o.getTOTAL_OPERATE_COST_YOY()))

                                                                  .operatingProfit(BigDecimalValue.ofAmountWithPercentRounded(o.getOPERATE_PROFIT(),
                                                                                                                              o.getOPERATE_PROFIT_YOY()))

                                                                  .nonoperatingIncome(BigDecimalValue.ofAmountWithPercentRounded(o.getNONBUSINESS_INCOME(),
                                                                                                                                 o.getNONBUSINESS_INCOME()))

                                                                  .totalProfit(BigDecimalValue.ofAmountWithPercentRounded(o.getTOTAL_PROFIT(),
                                                                                                                          o.getTOTAL_PROFIT_YOY()))

                                                                  .netProfit(BigDecimalValue.ofAmountWithPercentRounded(o.getNETPROFIT(),
                                                                                                                        o.getNETPROFIT_YOY()))

                                                                  .nPParentCompanyOwners(BigDecimalValue.ofAmountWithPercentRounded(o.getPARENTNETPROFIT(),
                                                                                                                                    o.getPARENTNETPROFIT_YOY()))

                                                                  .investIncome(BigDecimalValue.ofAmountWithPercentRounded(o.getINVEST_INCOME(),
                                                                                                                           o.getINVEST_INCOME_YOY()))

                                                                  .operatingExpense(BigDecimalValue.ofAmountWithPercentRounded(o.getSALE_EXPENSE(),
                                                                                                                               o.getSALE_EXPENSE_YOY()))

                                                                  .build()).orElse(null);
    }
}
