package com.stock.financial.transfer;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.joda.time.DateTime;

import com.stock.financial.dto.dc.CashFlowDetailDTO;
import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.dto.futu.CashFlowDTO;
import com.stock.financial.dto.futu.DateTimeValue;
import com.stock.financial.dto.futu.LongValue;
import com.stock.financial.dto.xq.XQCashFlowDTO;
import com.stock.financial.model.news.CashFlowData;
import com.stock.financial.utils.DateUtil;

/**
 * @ClassName: CashFlowDataTransfer
 * @description: TODO
 * @author: gary
 * @date: Created in 2024/10/16
 * @Version: 1.0
 **/
public enum CashFlowDataTransfer {

                                  /** The constant INSTANCE. */
                                  INSTANCE;

    /**
     * Map to data all list.
     * 
     * @param list the xq data
     * @return the list
     */
    public List<CashFlowDTO> mapToDataAll(final List<XQCashFlowDTO> list) {
        return Optional.ofNullable(list).map(v -> v.stream().map(this::mapToData).collect(Collectors.toList())).orElse(null);
    }

    /**
     * Map to data meta data.
     * 
     * @param dto the xq list dto
     * @return the balance sheet data
     */
    public CashFlowDTO mapToData(final XQCashFlowDTO dto) {
        return Optional.ofNullable(dto).map(v -> CashFlowDTO.builder()
                                                            // endDate
                                                            .endDate(new LongValue(v.getReportDate() / 1000))
                                                            // Goods sale service render cash(销售商品、提供劳务收到的现金)
                                                            .goodsSaleServiceRenderCash(BigDecimalValue.ofAmount(v.getCashReceivedOfSalesService()))
                                                            // Cash outflows from operating activities(经营活动现金流入小计)
                                                            .subtotalOperateCashInflow(BigDecimalValue.ofAmount(v.getSubTotalOfCiFromOa()))
                                                            // Cash outflows from operating activities(经营活动现金流出小计)
                                                            .subtotalOperateCashOutflow(BigDecimalValue.ofAmount(v.getSubTotalOfCosFromOa()))
                                                            // net cash flows from operating activities(经营活动产生的现金流量净额)
                                                            .netOperateCashFlow(BigDecimalValue.ofAmount(v.getNcfFromOa())).build()).orElse(null);
    }

    /**
     * Map to data meta data.
     * 
     * @param o the dc list dto
     * @return the balance sheet data
     */
    public CashFlowData mapToData(final CashFlowDetailDTO o) {
        return Optional.ofNullable(o).map(v -> CashFlowData.builder()
                                                           // endDate
                                                           .endDate(new DateTimeValue(new DateTime(new DateTime(DateUtil.parse(o.getREPORT_DATE())))))

                                                           .code(o.getSECURITY_CODE())

                                                           // 销售商品收到现金
                                                           .goodsSaleServiceRenderCash(BigDecimalValue.ofAmountWithPercentRounded(o.getSALES_SERVICES(),
                                                                                                                                  o.getSALES_SERVICES_YOY()))
                                                           // 经营活动现金流入
                                                           .subtotalOperateCashInflow(BigDecimalValue.ofAmountWithPercentRounded(o.getTOTAL_OPERATE_INFLOW(),
                                                                                                                                 o.getTOTAL_OPERATE_INFLOW_YOY()))
                                                           // 经营活动现金流出
                                                           .subtotalOperateCashOutflow(BigDecimalValue.ofAmountWithPercentRounded(o.getTOTAL_OPERATE_OUTFLOW(),
                                                                                                                                  o.getTOTAL_OPERATE_OUTFLOW_YOY()))
                                                           // 经营活动净现金
                                                           .netOperateCashFlow(BigDecimalValue.ofAmountWithPercentRounded(o.getNETCASH_OPERATE(),
                                                                                                                          o.getNETCASH_OPERATE_YOY()))

                                                           .build()).orElse(null);
    }
}
