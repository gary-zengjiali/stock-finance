package com.stock.financial.core.chain;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.model.enums.GrowthType;
import com.stock.financial.utils.NumberUtils;

public abstract class AbstractGrowthChain extends AbstractCalculateChain {

    protected void setValue(GrowthType key, BigDecimal amount, BigDecimalValue value) {
        String percent = NumberUtils.formatPercentFromRatioRounded(amount);
        switch (key) {
            case TWO_YEAR_RATIO:
                value.setTwoYearRatio(percent);
                break;
            case TRIENNIAL_RATIO:
                value.setTriennialRatio(percent);
                break;
            case QUADRENNIUM_RATIO:
                value.setQuadrenniumRatio(percent);
                break;
            default:
                break;
        }
    }

    /**
     * 计算当前和前年的额度占比
     *
     * @param currentAmount 当前额度
     * @param lastAmount 去年额度
     * @return （当前额度-去年额度）/去年额度
     */
    protected BigDecimal calculate(BigDecimal currentAmount, BigDecimal lastAmount) {
        if (currentAmount == null) {
            return BigDecimal.ZERO;
        }
        if (lastAmount == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal amount = currentAmount.subtract(lastAmount);
        if (lastAmount.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return amount.divide(lastAmount, 7, RoundingMode.HALF_DOWN);
    }

}
