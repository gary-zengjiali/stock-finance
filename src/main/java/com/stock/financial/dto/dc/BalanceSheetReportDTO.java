package com.stock.financial.dto.dc;

import java.io.Serializable;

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
public class BalanceSheetReportDTO extends BaseBalanceSheetDTO implements Serializable {

    @Override
    public Integer getCurrent() {
        Integer yearMonth = KeyUtils.dateKey(getREPORT_DATE());
        return yearMonth;
    }
}
