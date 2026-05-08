package com.stock.financial.transfer;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.joda.time.DateTime;

import com.stock.financial.cache.IncomeStatementDataCache;
import com.stock.financial.dto.dc.KeyIndicatorsDTO;
import com.stock.financial.dto.futu.*;
import com.stock.financial.dto.xq.XQKeyIndicatorsDTO;
import com.stock.financial.model.news.IncomeStatementData;
import com.stock.financial.model.news.KeyIndicatorsData;

/**
 * @ClassName: IncomeStatementDataTransfer
 * @description: TODO
 * @author: gary
 * @date: Created in 2024/10/16
 * @Version: 1.0
 **/
public enum KeyIndicatorsDataTransfer {

                                       /** The constant INSTANCE. */
                                       INSTANCE;

    /**
     * Map to data all list.
     * 
     * @param list the xq data
     * @return the list
     */
    public List<KeyIndicators> mapToDataAll(final List<XQKeyIndicatorsDTO> list) {
        return Optional.ofNullable(list).map(v -> v.stream().map(this::mapToData).collect(Collectors.toList())).orElse(null);
    }

    /**
     * Map to data meta data.
     * 
     * @param dto the xq list dto
     * @return the balance sheet data
     */
    public KeyIndicators mapToData(final XQKeyIndicatorsDTO dto) {
        return Optional.ofNullable(dto).map(v -> KeyIndicators.builder()
                                                              // endDate
                                                              .endDate(new LongValue(v.getReportDate() / 1000))

                                                              .roeWeighted(StringValue.ofAmount(v.getAvgRoe()))

                                                              .netProfitRatio(BigDecimalValue.ofAmount(v.getNetSellingRate()))

                                                              .grossIncomeRatio(StringValue.ofAmount(v.getGrossSellingRate()))

                                                              .netProfit(BigDecimalValue.ofAmount(v.getNetProfitAtsopc()))

                                                              .netProfitCut(BigDecimalValue.ofAmount(v.getNetProfitAfterNrgalAtsolc()))

                                                              .operatingProfitRatio(BigDecimalValue.ofPercentRatio(v.getOperatingIncomeYoy()))

                                                              .debtAssetsRatio(BigDecimalValue.ofAmount(v.getAssetLiabRatio()))

                                                              .roa(BigDecimalValue.ofAmount(v.getNetInterestOfTotalAssets()))

                                                              .build()).orElse(null);
    }

    /**
     * Map to data meta data.
     * 
     * @param o the dc list dto
     * @return the balance sheet data
     */
    public KeyIndicatorsData mapToData(final KeyIndicatorsDTO o) {
        DateTimeValue dateTimeValue = new DateTimeValue(new DateTime(new DateTime(o.getREPORT_DATE())));
        IncomeStatementData incomeStatement = IncomeStatementDataCache.getInstance().obtain(o.getSECURITY_CODE(),
                                                                                            dateTimeValue.getDate());
        return Optional.of(o).map(v -> KeyIndicatorsData.builder()
                                                        // endDate
                                                        .endDate(new DateTimeValue(new DateTime(o.getREPORT_DATE())))

                                                        .code(o.getSECURITY_CODE())

                                                        .roeWeighted(StringValue.ofAmountWithPercentRounded(o.getROEJQ(),
                                                                                                            o.getROEJQTZ()))

                                                        .netProfitRatio(BigDecimalValue.ofAmountWithPercentDirect(o.getXSJLL(),
                                                                                                                  o.getXSJLL()))

                                                        .grossIncomeRatio(StringValue.ofAmountWithPercentRounded(o.getXSMLL(),
                                                                                                                 o.getXSMLL_TB()))

                                                        .netProfit(BigDecimalValue.ofAmountWithPercentDirect(o.getPARENTNETPROFIT(),
                                                                                                             o.getPARENTNETPROFITTZ()))

                                                        .netProfitCut(BigDecimalValue.ofAmountWithPercentDirect(o.getKCFJCXSYJLR(),
                                                                                                                o.getKCFJCXSYJLRTZ()))

                                                        .operatingProfitRatio(Optional.ofNullable(incomeStatement).map(IncomeStatementData::calcGrowthRatio).orElse(BigDecimalValue.ofAmount(BigDecimal.ZERO)))

                                                        .debtAssetsRatio(BigDecimalValue.ofAmountWithPercentDirect(o.getZCFZL(),
                                                                                                                   o.getZCFZLTZ()))

                                                        .roa(BigDecimalValue.ofAmountWithPercentDirect(o.getZZCJLL(),
                                                                                                       o.getROICTZ()))

                                                        .build()).orElse(null);
    }
}
