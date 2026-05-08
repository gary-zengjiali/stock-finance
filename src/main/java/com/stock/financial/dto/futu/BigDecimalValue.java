package com.stock.financial.dto.futu;

import java.math.BigDecimal;

import com.stock.financial.utils.NumberUtils;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BigDecimalValue implements IBigDecimalValue {

    /**
     * 展示值
     */
    private String              value;

    /**
     * 原始值
     */
    private BigDecimal          rawValue;

    /**
     * 同比/增长率
     */
    private String              ratio;

    /**
     * 环比
     */
    private String              ringRatio;

    private String              twoYearRatio;

    private String              triennialRatio;

    private String              quadrenniumRatio;

    private static final String DEFAULT_EMPTY      = "-";
    private static final String DEFAULT_RING_RATIO = "0";

    public static BigDecimalValue ofRaw(String value, BigDecimal rawValue, String ratio, String ringRatio) {
        BigDecimalValue vo = new BigDecimalValue();
        vo.value = value;
        vo.rawValue = rawValue;
        vo.ratio = ratio;
        vo.ringRatio = ringRatio;
        return vo;
    }

    /**
     * 金额：值按金额格式化；同比按比例转百分比 例： value = 502100205.69 yoy = 1.9633637693 -> 196.33%
     */
    public static BigDecimalValue ofAmount(BigDecimal value, BigDecimal yoy) {
        BigDecimalValue vo = new BigDecimalValue();
        vo.rawValue = value;
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.amountConversion(value);
        vo.ratio = yoy == null ? DEFAULT_EMPTY : NumberUtils.formatPercentFromRatio(yoy);
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 单值金额
     */
    public static BigDecimalValue ofAmount(BigDecimal value) {
        return ofAmount(value, null);
    }

    /**
     * 百分数值：值本身就是 12.29 这种；同比也是 21.30 这种 例： value = 10.9312541412 -> 10.93% yoy = 21.3074032718 -> 21.30%
     */
    public static BigDecimalValue ofPercentDirect(BigDecimal value, BigDecimal yoy) {
        BigDecimalValue vo = new BigDecimalValue();
        vo.rawValue = value;
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.formatPercentDirect(value);
        vo.ratio = yoy == null ? DEFAULT_EMPTY : NumberUtils.formatPercentDirect(yoy);
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    public static BigDecimalValue ofAmountWithPercentDirect(BigDecimal value, BigDecimal yoy) {
        BigDecimalValue vo = new BigDecimalValue();
        vo.rawValue = value;
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.amountConversion(value);
        vo.ratio = yoy == null ? DEFAULT_EMPTY : NumberUtils.formatPercentDirect(yoy);
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 金额 + 四舍五入百分数同比</br>
     * value -> amountConversion</br>
     * ratio -> formatPercentDirect</br>
     */
    public static BigDecimalValue ofAmountWithPercentRounded(BigDecimal value, BigDecimal yoyPercent) {
        BigDecimalValue vo = new BigDecimalValue();
        vo.rawValue = value;
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.amountConversion(value);
        vo.ratio = yoyPercent == null ? DEFAULT_EMPTY : NumberUtils.formatPercentDirectRounded(yoyPercent);
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 单值百分数
     */
    public static BigDecimalValue ofPercentDirect(BigDecimal value) {
        return ofPercentDirect(value, null);
    }

    /**
     * 百分数值：值本身就是 12.29 这种；同比是比例值，需要 *100 例： value = 13.22 -> 13.22% yoy = -0.499810821037 -> -49.98%
     */
    public static BigDecimalValue ofPercentDirectWithRatio(BigDecimal value, BigDecimal yoyRatio) {
        BigDecimalValue vo = new BigDecimalValue();
        vo.rawValue = value;
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.formatPercentDirect(value);
        vo.ratio = yoyRatio == null ? DEFAULT_EMPTY : NumberUtils.formatPercentFromRatio(yoyRatio);
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 比例值：值本身是 0.12 / 1.96 这种，需要 *100 例： value = 1.9633637693 -> 196.33%
     */
    public static BigDecimalValue ofPercentRatio(BigDecimal value) {
        BigDecimalValue vo = new BigDecimalValue();
        vo.rawValue = value;
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.formatPercentFromRatio(value);
        vo.ratio = DEFAULT_EMPTY;
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 比例值：值本身是 0.12 / 1.96 这种，需要 *100 例： value = 1.9633637693 -> 196.33%
     * 
     * @return 四舍五入
     */
    public static BigDecimalValue ofPercentRatioRounded(BigDecimal value) {
        BigDecimalValue vo = new BigDecimalValue();
        vo.rawValue = value;
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.formatPercentFromRatioRounded(value);
        vo.ratio = DEFAULT_EMPTY;
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 比例值：值和同比都需要 *100
     */
    public static BigDecimalValue ofPercentRatio(BigDecimal value, BigDecimal yoyRatio) {
        BigDecimalValue vo = new BigDecimalValue();
        vo.rawValue = value;
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.formatPercentFromRatio(value);
        vo.ratio = yoyRatio == null ? DEFAULT_EMPTY : NumberUtils.formatPercentFromRatio(yoyRatio);
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 比例值：值和同比都需要 *100
     */
    public static BigDecimalValue ofPercentRatioRound(BigDecimal value, BigDecimal yoyRatio) {
        BigDecimalValue vo = new BigDecimalValue();
        vo.rawValue = value;
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.formatPercentFromRatioRounded(value);
        vo.ratio = yoyRatio == null ? DEFAULT_EMPTY : NumberUtils.formatPercentFromRatioRounded(yoyRatio);
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 数组场景：金额 [当前值, 同比]
     */
    public static BigDecimalValue ofAmount(BigDecimal[] values) {
        return ofAmount(get(values, 0), get(values, 1));
    }

    /**
     * 数组场景：百分数 [当前值, 同比]，两者都不需要 *100
     */
    public static BigDecimalValue ofPercentDirect(BigDecimal[] values) {
        return ofPercentDirect(get(values, 0), get(values, 1));
    }

    /**
     * 数组场景：当前值是百分数，同比是比例
     */
    public static BigDecimalValue ofPercentDirectWithRatio(BigDecimal[] values) {
        return ofPercentDirectWithRatio(get(values, 0), get(values, 1));
    }

    /**
     * 数组场景：当前值和同比都需要 *100
     */
    public static BigDecimalValue ofPercentRatio(BigDecimal[] values) {
        return ofPercentRatio(get(values, 0), get(values, 1));
    }

    public static BigDecimalValue empty() {
        BigDecimalValue vo = new BigDecimalValue();
        vo.rawValue = null;
        vo.value = "-";
        vo.ratio = "-";
        vo.ringRatio = "0";
        return vo;
    }

    private static BigDecimal get(BigDecimal[] values, int index) {
        if (values == null || values.length <= index) {
            return null;
        }
        return values[index];
    }

    @Override
    public BigDecimalValue setValue(String value) {
        this.value = value;
        return this;
    }

    @Override
    public BigDecimalValue setRawValue(BigDecimal rawValue) {
        this.rawValue = rawValue;
        return this;
    }

    @Override
    public BigDecimalValue setRatio(String ratio) {
        this.ratio = ratio;
        return this;
    }

    @Override
    public BigDecimalValue setRingRatio(String ringRatio) {
        this.ringRatio = ringRatio;
        return this;
    }
}
