package com.stock.financial.transfer;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.joda.time.DateTime;

import com.stock.financial.dto.dc.BalanceSheetDetailDTO;
import com.stock.financial.dto.futu.*;
import com.stock.financial.dto.xq.XQBalanceSheetDTO;
import com.stock.financial.model.news.BalanceSheetData;
import com.stock.financial.utils.DateUtil;

/**
 * @ClassName: BalanceSheetDataTransfer
 * @description: TODO
 * @author: gary
 * @date: Created in 2024/10/16
 * @Version: 1.0
 **/
public enum BalanceSheetDataTransfer {

                                      /** The constant INSTANCE. */
                                      INSTANCE;

    /**
     * Map to data all list.
     * 
     * @param list the xq data
     * @return the list
     */
    public List<BalanceSheetDTO> mapToDataAll(final List<XQBalanceSheetDTO> list) {
        return Optional.ofNullable(list).map(v -> v.stream().map(this::mapToData).collect(Collectors.toList())).orElse(null);
    }

    /**
     * Map to data meta data.
     * 
     * @param dto the xq list dto
     * @return the balance sheet data
     */
    public BalanceSheetDTO mapToData(final XQBalanceSheetDTO dto) {
        return Optional.ofNullable(dto).map(v -> BalanceSheetDTO.builder()
                                                                // endDate
                                                                .endDate(new LongValue(v.getReportDate() / 1000))
                                                                // Money funds(货币资金）
                                                                .cashEquivalents(BigDecimalValue.ofAmount(v.getCurrencyFunds()))
                                                                // Notes receivable
                                                                .billReceivable(BigDecimalValue.ofAmount(v.getBillsReceivable()))
                                                                // Accounts receivable
                                                                .accountReceivable(BigDecimalValue.ofAmount(v.getAccountReceivable()))
                                                                // Other receivable
                                                                .otherReceivable(BigDecimalValue.ofAmount(v.getOthrReceivables()))

                                                                // Advance payment
                                                                .advancePayment(BigDecimalValue.ofAmount(v.getPrePayment()))
                                                                // Inventories
                                                                .inventories(BigDecimalValue.ofAmount(v.getInventory()))
                                                                // Total current assets
                                                                .totalCurrentAssets(BigDecimalValue.ofAmount(v.getTotalCurrentAssets()))
                                                                // Financial assets available for sale
                                                                .holdForSaleAssets(BigDecimalValue.ofAmount(v.getSaleableFinacialAssets()))
                                                                // Fixed assets
                                                                .fixedAssets(BigDecimalValue.ofAmount(v.getFixedAsset()))
                                                                // Constru in process
                                                                .construInProcess(BigDecimalValue.ofAmount(v.getConstructionInProcess()))
                                                                // Goodwill
                                                                .goodWill(BigDecimalValue.ofAmount(v.getGoodwill()))
                                                                // Total assets(资产总计)
                                                                .totalAssets(BigDecimalValue.ofAmount(v.getTotalAssets()))
                                                                // Advance receipts
                                                                .advanceReceipts(StringValue.ofAmount(v.getPreReceivable()))
                                                                // Total current liabilities
                                                                .totalCurrentLiability(StringValue.ofAmount(v.getTotalCurrentLiab()))
                                                                // Total non current liabilities
                                                                .totalNonCurrentLiability(StringValue.ofAmount(v.getTotalNoncurrentLiab()))
                                                                // Total liabilities
                                                                .totalLiability(BigDecimalValue.ofAmount(v.getTotalLiab()))
                                                                // Surplus reserve funds
                                                                .surplusReserveFund(StringValue.ofAmount(v.getEarnedSurplus()))
                                                                // Retained profit
                                                                .retainedProfit(StringValue.ofAmount(v.getUndstrbtdProfit()))
                                                                // Shareholders equity without minority interests
                                                                .sEWithoutMI(StringValue.ofAmount(v.getTotalHoldersEquity()))
                                                                // Minority interests
                                                                .minorityInterests(StringValue.ofAmount(v.getMinorityEquity()))
                                                                // Total shareholder equity
                                                                .totalShareholderEquity(BigDecimalValue.ofAmount(v.getTotalHoldersEquity()))
                                                                // Notes receivable and accounts receivable
                                                                .billAccReceivable(BigDecimalValue.ofAmount(v.getArAndBr()))
                                                                // Contract liabilities
                                                                .contractLiability(BigDecimalValue.ofAmount(v.getContractLiabilities()))
                                                                // Contractual assets
                                                                .contractualAssets(StringValue.ofAmount(v.getContractualAssets()))
                                                                // Notes payable and accounts payable
                                                                .notAccountsPayable(BigDecimalValue.ofAmount(v.getBpAndAp()))
                                                                // build
                                                                .build()).orElse(null);
    }

    /**
     * Map to data meta data.
     * 
     * @param o the dc list dto
     * @return the balance sheet data
     */
    public BalanceSheetData mapToData(final BalanceSheetDetailDTO o) {
        return Optional.ofNullable(o).map(v -> BalanceSheetData.builder()
                                                               // endDate
                                                               .endDate(new DateTimeValue(new DateTime(DateUtil.parse(o.getREPORT_DATE()))))

                                                               .code(o.getSECURITY_CODE())

                                                               .cashEquivalents(BigDecimalValue.ofAmountWithPercentRounded(o.getMONETARYFUNDS(),
                                                                                                                           o.getMONETARYFUNDS_YOY()))

                                                               .billReceivable(BigDecimalValue.ofAmountWithPercentDirect(o.getACCOUNTS_RECE(),
                                                                                                                         o.getACCOUNTS_RECE_YOY()))

                                                               .totalAssets(BigDecimalValue.ofAmountWithPercentDirect(o.getTOTAL_ASSETS(),
                                                                                                                      o.getTOTAL_ASSETS_YOY()))

                                                               .contractualAssets(StringValue.ofAmountWithPercent(o.getCONTRACT_ASSET(),
                                                                                                                  o.getCONTRACT_ASSET_YOY()))

                                                               .billAccReceivable(BigDecimalValue.ofAmountWithPercentRounded(o.getNOTE_ACCOUNTS_RECE(),
                                                                                                                             o.getNOTE_ACCOUNTS_RECE_YOY()))

                                                               .advancePayment(BigDecimalValue.ofAmountWithPercentRounded(o.getPREPAYMENT(),
                                                                                                                          o.getPREPAYMENT_YOY()))
                                                               // 其他应收款
                                                               .otherReceivable(BigDecimalValue.ofAmountWithPercentDirect(o.getTOTAL_OTHER_RECE(),
                                                                                                                          o.getTOTAL_OTHER_RECE_YOY()))
                                                               // 库存
                                                               .inventories(BigDecimalValue.ofAmountWithPercentRounded(o.getINVENTORY(),
                                                                                                                       o.getINVENTORY_YOY()))
                                                               // 流动资产总额
                                                               .totalCurrentAssets(BigDecimalValue.ofAmountWithPercentRounded(o.getTOTAL_CURRENT_ASSETS(),
                                                                                                                              o.getTOTAL_CURRENT_ASSETS_YOY()))
                                                               // 流动负债
                                                               .totalCurrentLiability(StringValue.ofAmountWithPercentRounded(o.getTOTAL_CURRENT_LIAB(),
                                                                                                                             o.getTOTAL_CURRENT_LIAB_YOY()))
                                                               // 固定资产
                                                               .fixedAssets(BigDecimalValue.ofAmountWithPercentRounded(o.getFIXED_ASSET(),
                                                                                                                       o.getFIXED_ASSET_YOY()))
                                                               // 负债总额
                                                               .totalLiability(BigDecimalValue.ofAmountWithPercentRounded(o.getTOTAL_LIABILITIES(),
                                                                                                                          o.getTOTAL_LIABILITIES_YOY()))
                                                               // 应付票据及应付账款
                                                               .notAccountsPayable(BigDecimalValue.ofAmountWithPercentRounded(o.getNOTE_ACCOUNTS_PAYABLE(),
                                                                                                                              o.getNOTE_ACCOUNTS_PAYABLE_YOY()))
                                                               // 合同负债
                                                               .contractLiability(BigDecimalValue.ofAmountWithPercentDirect(o.getCONTRACT_LIAB(),
                                                                                                                            o.getCONTRACT_LIAB_YOY()))
                                                               // 预收账款
                                                               .advanceReceipts(StringValue.ofAmountWithPercentRounded(o.getADVANCE_RECEIVABLES(),
                                                                                                                       o.getADVANCE_RECEIVABLES_YOY()))

                                                               .totalAssets(BigDecimalValue.ofAmountWithPercentDirect(o.getTOTAL_ASSETS(),
                                                                                                                      o.getTOTAL_ASSETS_YOY()))

                                                               // 非流动负债
                                                               .totalNonCurrentLiability(StringValue.ofAmountWithPercentRounded(o.getTOTAL_NONCURRENT_LIAB(),
                                                                                                                                o.getTOTAL_NONCURRENT_LIAB_YOY()))
                                                               // 未分配利润
                                                               .retainedProfit(StringValue.ofAmountWithPercent(o.getUNASSIGN_RPOFIT(),
                                                                                                               o.getUNASSIGN_RPOFIT_YOY()))
                                                               // 盈余公积金
                                                               .surplusReserveFund(StringValue.ofAmountWithPercent(o.getSURPLUS_RESERVE(),
                                                                                                                   o.getSURPLUS_RESERVE_YOY()))
                                                               // 母公司股东权益
                                                               .totalShareholderEquity(BigDecimalValue.ofAmountWithPercentDirect(o.getPARENT_EQUITY_BALANCE(),
                                                                                                                                 o.getPARENT_EQUITY_BALANCE_YOY()))
                                                               // 少数股东权益
                                                               .minorityInterests(StringValue.ofAmountWithPercentRounded(o.getMINORITY_EQUITY(),
                                                                                                                         o.getMINORITY_EQUITY_YOY()))
                                                               // 股东权益合计
                                                               .totalShareholderEquity(BigDecimalValue.ofAmountWithPercentRounded(o.getTOTAL_EQUITY(),
                                                                                                                                  o.getTOTAL_EQUITY_YOY()))
                                                               // 商誉
                                                               .goodWill(BigDecimalValue.ofAmountWithPercentDirect(o.getGOODWILL(),
                                                                                                                   o.getGOODWILL_YOY()))
                                                               // 可出售金融资产
                                                               .holdForSaleAssets(BigDecimalValue.ofAmountWithPercentDirect(o.getAVAILABLE_SALE_FINASSET(),
                                                                                                                            o.getAVAILABLE_SALE_FINASSET_YOY()))

                                                               // build
                                                               .build()).orElse(null);
    }
}
