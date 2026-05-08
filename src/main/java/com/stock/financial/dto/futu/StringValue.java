package com.stock.financial.dto.futu;

import java.math.BigDecimal;

import com.stock.financial.utils.NumberUtils;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class StringValue implements IStringValue {

    private static final String DEFAULT_EMPTY      = "-";
    private static final String DEFAULT_RING_RATIO = "0";

    private String              value;
    private String              rawValue;
    private String              ratio;
    private String              ringRatio;

    public StringValue(String value, String ratio){
        this.value = value;
        this.rawValue = value;
        this.ratio = ratio;
        this.ringRatio = DEFAULT_RING_RATIO;
    }

    public StringValue(String value, String rawValue, String ratio, String ringRatio){
        this.value = value;
        this.rawValue = rawValue;
        this.ratio = ratio;
        this.ringRatio = ringRatio;
    }

    /**
     * 普通字符串值
     */
    public static StringValue of(String value, String ratio) {
        StringValue vo = new StringValue();
        vo.value = value == null ? DEFAULT_EMPTY : value;
        vo.rawValue = value == null ? DEFAULT_EMPTY : value;
        vo.ratio = ratio == null ? DEFAULT_EMPTY : ratio;
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 金额 + 比例同比</br>
     * value -> amountConversion</br>
     * ratio -> formatPercentFromRatio</br>
     */
    public static StringValue ofAmount(BigDecimal value, BigDecimal yoyRatio) {
        StringValue vo = new StringValue();
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.amountConversion(value);
        vo.rawValue = value == null ? DEFAULT_EMPTY : value.toPlainString();
        vo.ratio = yoyRatio == null ? DEFAULT_EMPTY : NumberUtils.formatPercentFromRatio(yoyRatio);
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 金额 + 百分数同比</br>
     * value -> amountConversion</br>
     * ratio -> formatPercentDirect</br>
     */
    public static StringValue ofAmountWithPercent(BigDecimal value, BigDecimal yoyPercent) {
        StringValue vo = new StringValue();
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.amountConversion(value);
        vo.rawValue = value == null ? DEFAULT_EMPTY : value.toPlainString();
        vo.ratio = yoyPercent == null ? DEFAULT_EMPTY : NumberUtils.formatPercentDirect(yoyPercent);
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 金额 + 四舍五入百分数同比</br>
     * value -> amountConversion</br>
     * ratio -> formatPercentDirect</br>
     */
    public static StringValue ofAmountWithPercentRounded(BigDecimal value, BigDecimal yoyPercent) {
        StringValue vo = new StringValue();
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.amountConversion(value);
        vo.rawValue = value == null ? DEFAULT_EMPTY : value.toPlainString();
        vo.ratio = yoyPercent == null ? DEFAULT_EMPTY : NumberUtils.formatPercentDirectRounded(yoyPercent);
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 百分数 + 百分数同比</br>
     * value -> formatPercentDirect</br>
     * ratio -> formatPercentDirect</br>
     */
    public static StringValue ofPercentDirect(BigDecimal value, BigDecimal yoyPercent) {
        StringValue vo = new StringValue();
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.formatPercentDirect(value);
        vo.rawValue = value == null ? DEFAULT_EMPTY : value.toPlainString();
        vo.ratio = yoyPercent == null ? DEFAULT_EMPTY : NumberUtils.formatPercentDirect(yoyPercent);
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 百分数 + 比例同比</br>
     * value -> formatPercentDirect</br>
     * ratio -> formatPercentFromRatio</br>
     */
    public static StringValue ofPercentDirectWithRatio(BigDecimal value, BigDecimal yoyRatio) {
        StringValue vo = new StringValue();
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.formatPercentDirect(value);
        vo.rawValue = value == null ? DEFAULT_EMPTY : value.toPlainString();
        vo.ratio = yoyRatio == null ? DEFAULT_EMPTY : NumberUtils.formatPercentFromRatio(yoyRatio);
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 比例 + 比例同比</br>
     * value -> formatPercentFromRatio</br>
     * ratio -> formatPercentFromRatio</br>
     */
    public static StringValue ofPercentRatio(BigDecimal value, BigDecimal yoyRatio) {
        StringValue vo = new StringValue();
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.formatPercentFromRatio(value);
        vo.rawValue = value == null ? DEFAULT_EMPTY : value.toPlainString();
        vo.ratio = yoyRatio == null ? DEFAULT_EMPTY : NumberUtils.formatPercentFromRatio(yoyRatio);
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 单值：比例转百分比</br>
     */
    public static StringValue ofPercentRatio(BigDecimal value) {
        StringValue vo = new StringValue();
        vo.value = value == null ? DEFAULT_EMPTY : NumberUtils.formatPercentFromRatio(value);
        vo.rawValue = value == null ? DEFAULT_EMPTY : value.toPlainString();
        vo.ratio = DEFAULT_EMPTY;
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 空对象
     */
    public static StringValue empty() {
        StringValue vo = new StringValue();
        vo.value = DEFAULT_EMPTY;
        vo.rawValue = DEFAULT_EMPTY;
        vo.ratio = DEFAULT_EMPTY;
        vo.ringRatio = DEFAULT_RING_RATIO;
        return vo;
    }

    /**
     * 数组场景：金额 + 比例同比
     */
    public static StringValue ofAmount(BigDecimal[] values) {
        return ofAmount(get(values, 0), get(values, 1));
    }

    /**
     * 数组场景：金额 + 百分数同比
     */
    public static StringValue ofAmountWithPercent(BigDecimal[] values) {
        return ofAmountWithPercent(get(values, 0), get(values, 1));
    }

    /**
     * 数组场景：百分数 + 百分数同比
     */
    public static StringValue ofPercentDirect(BigDecimal[] values) {
        return ofPercentDirect(get(values, 0), get(values, 1));
    }

    /**
     * 数组场景：百分数 + 比例同比
     */
    public static StringValue ofPercentDirectWithRatio(BigDecimal[] values) {
        return ofPercentDirectWithRatio(get(values, 0), get(values, 1));
    }

    /**
     * 数组场景：比例 + 比例同比
     */
    public static StringValue ofPercentRatio(BigDecimal[] values) {
        return ofPercentRatio(get(values, 0), get(values, 1));
    }

    private static BigDecimal get(BigDecimal[] values, int index) {
        if (values == null || values.length <= index) {
            return null;
        }
        return values[index];
    }

    public StringValue setValue(String value) {
        this.value = value;
        return this;
    }

    public StringValue setRawValue(String rawValue) {
        this.rawValue = rawValue;
        return this;
    }

    public StringValue setRatio(String ratio) {
        this.ratio = ratio;
        return this;
    }

    public StringValue setRingRatio(String ringRatio) {
        this.ringRatio = ringRatio;
        return this;
    }
}
