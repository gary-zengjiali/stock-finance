package com.stock.financial.dto.dc;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.stock.financial.utils.KeyUtils;

import lombok.Getter;
import lombok.Setter;

/**
 * @ClassName: OperateProfitDetail
 * @description: 经营利润表
 * @author: gary
 * @date: Created in 08:14 2021-01-17
 * @Version: 1.0
 **/
@Getter
@Setter
public class OperateProfitReportDTO extends BaseOperateProfitDTO implements IOperateProfitDetailDTO {


    private String     quarterName;


    /**
     * 计算净利润/收入(净利润率)
     * 
     * @return 净利润/收入(净利润率)
     */
    @Override
    public BigDecimal getAnnualRevenueGrowth() {
        if (getTOTAL_OPERATE_INCOME() == null) {
            return BigDecimal.ZERO;
        }
        return getNETPROFIT().divide(getTOTAL_OPERATE_INCOME(), 7, RoundingMode.HALF_UP);
    }

    public String getFmtDate() {
        return getREPORT_DATE().replace(" 00:00:00", "");
    }


    public String getQuarterName() {
        String q1 = "3/31";
        String q2 = "6/30";
        String q3 = "9/30";
        if (getREPORT_DATE().contains(q1)) {
            return "一季报";
        }
        if (getREPORT_DATE().contains(q2)) {
            return "二季报";
        }
        if (getREPORT_DATE().contains(q3)) {
            return "三季报";
        }
        return "四季报";
    }

    @Override
    public Integer getLast() {
        String q1 = "03-31";
        String q2 = "06-30";
        String q3 = "09-30";
        Integer yearMonth = KeyUtils.dateKey(getREPORT_DATE());
        if (getREPORT_DATE().contains(q1)) {
            return yearMonth - 9100;
        }
        if (getREPORT_DATE().contains(q2)) {
            return yearMonth - 299;
        }
        if (getREPORT_DATE().contains(q3)) {
            return yearMonth - 300;
        }
        return yearMonth - 301;
    }
}
