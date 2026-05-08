package com.stock.financial.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;

import com.stock.financial.utils.KeyUtils;

import lombok.Getter;
import lombok.Setter;

/**
 * @ClassName: BalanceSheetDetail
 * @description: 资产负载表
 * @author: gary
 * @date: Created in 12:33 2021-01-14
 * @Version: 1.0
 **/
@Getter
@Setter
public class BaseBalanceSheet implements IBalanceSheetDetail, Serializable {

    /** stock code */
    private String     SECURITY_CODE;

    /** 日期 */
    private String     REPORT_DATE;

    private String     fmtDate;

    /** 货币资金 */
    private BigDecimal MONETARYFUNDS;

    /** 货币资金(按年同比） */
    private BigDecimal MONETARYFUNDS_YOY;

    /** 应收票据及应收账款 */
    private BigDecimal NOTE_ACCOUNTS_RECE;
    /** 应收票据及应收账款(按年同比） */
    private BigDecimal NOTE_ACCOUNTS_RECE_YOY;

    /** 应收票据 */
    private BigDecimal ACCOUNTS_RECE;
    private BigDecimal ACCOUNTS_RECE_YOY;

    /** 预付款 */
    private BigDecimal PREPAYMENT;
    /** 预付款 */
    private BigDecimal PREPAYMENT_YOY;

    /** 存货 */
    private BigDecimal INVENTORY;
    /** 存货 */
    private BigDecimal INVENTORY_YOY;

    /** 合同资产 */
    private BigDecimal contractAsset;
    /** 合同资产 */
    private BigDecimal contractAssetYoy;

    /** 流动资产合计 */
    private BigDecimal TOTAL_CURRENT_ASSETS;
    private BigDecimal TOTAL_CURRENT_ASSETS_YOY;

    /** 资产总计 */
    private BigDecimal TOTAL_ASSETS;
    private BigDecimal TOTAL_ASSETS_YOY;

    /** 负债合计 */
    private BigDecimal TOTAL_LIABILITIES;
    private BigDecimal TOTAL_LIABILITIES_YOY;

    /** 应付票据及应付账款 */
    private BigDecimal NOTE_ACCOUNTS_PAYABLE;
    private BigDecimal NOTE_ACCOUNTS_PAYABLE_YOY;

    /** 预收款项 */
    private BigDecimal ADVANCE_RECEIVABLES;
    private BigDecimal ADVANCE_RECEIVABLES_YOY;

    /** 合同负债 */
    private BigDecimal contractLiab;
    private BigDecimal contractLiabYoy;

    /** 股东权益 */
    private BigDecimal TOTAL_EQUITY;
    private BigDecimal TOTAL_EQUITY_YOY;

    public String getFmtDate() {
        return getREPORT_DATE().replace(" 00:00:00", "");
    }

    public BaseBalanceSheet setFmtDate(String fmtDate) {
        this.fmtDate = fmtDate;
        return this;
    }

    /**
     * 三项费用占比
     * 
     * @return 三项费用占比
     */
    @Override
    public BigDecimal getThreeCostProportion() {
        BigDecimal amount = new BigDecimal(0);
        if (getNOTE_ACCOUNTS_RECE() != null) {
            amount = amount.add(getNOTE_ACCOUNTS_RECE());
        }
        if (getINVENTORY() != null) {
            amount = amount.add(getINVENTORY());
        }
        if (getNOTE_ACCOUNTS_PAYABLE() != null) {
            amount = amount.add(getNOTE_ACCOUNTS_PAYABLE());
        }
        return amount.divide(getTOTAL_ASSETS(), 7, RoundingMode.HALF_UP);
    }

    @Override
    public Integer getCurrent() {
        Integer yearMonth = KeyUtils.dateKey(getREPORT_DATE());
        return yearMonth;
    }

}
