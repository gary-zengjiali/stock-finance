package com.stock.financial.dto.dc;

import java.math.BigDecimal;

/**
 * @ClassName: BalanceSheetDetail
 * @description: 资产负载表
 * @author: gary
 * @date: Created in 12:33 2021-01-14
 * @Version: 1.0
 **/
public interface IBalanceSheetDetailDTO {

    BigDecimal getACCOUNTS_RECE();

    BigDecimal getNOTE_ACCOUNTS_RECE();

    BigDecimal getThreeCostProportion();

    BigDecimal getTOTAL_ASSETS();

    BigDecimal getMONETARYFUNDS();

    /**
     * 获取当前的年度/季节
     * 
     * @return 当前年度/季节
     */
    Integer getCurrent();

}
