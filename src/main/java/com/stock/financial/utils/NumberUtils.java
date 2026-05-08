package com.stock.financial.utils;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;

import org.apache.commons.lang3.StringUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * @ClassName: NumberUtils
 * @description: TODO
 * @author: gary
 * @date: Created in 14:56 2021-02-24
 * @Version: 1.0
 **/
@Slf4j
public class NumberUtils {

    private static final int          DEFAULT_SCALE = 2;

    /**
     * 转换为百分比
     */
    private static final NumberFormat NUMBER_FORMAT = NumberFormat.getPercentInstance();
    /**
     * 一百
     */
    private static final BigDecimal   HUNDRED       = new BigDecimal(100);
    /**
     * 一千
     */
    private static final BigDecimal   THOUSAND      = new BigDecimal("1000.0");
    /**
     * 一万
     */
    private static final BigDecimal   TEN_THOUSAND  = new BigDecimal("10000.0");
    private static final BigDecimal   MILLION       = new BigDecimal("10000.0");
    private static final BigDecimal   MILLIONS      = new BigDecimal("1000000.0");
    private static final BigDecimal   TEN_MILLION   = new BigDecimal("10000000.0");
    private static final BigDecimal   BILLION       = new BigDecimal("100000000.0");
    private static final String       MILLION_UNIT  = "万";
    private static final String       BILLION_UNIT  = "亿";

    static {
        // 保留两位小数
        NUMBER_FORMAT.setMaximumFractionDigits(2);
    }

    /**
     * 可续数字转换为亿
     *
     * @param scientificNotation 可续数字
     * @return 亿
     */
    public static BigDecimal scientificToBillion(String scientificNotation) {
        if (StringUtils.isBlank(scientificNotation)) {
            log.warn("scientificNotation is empty.");
            return BigDecimal.ZERO;
        }
        BigDecimal num = new BigDecimal(scientificNotation);
        BigDecimal hundredMillion = new BigDecimal("1E8");
        return num.divide(hundredMillion, 2, RoundingMode.HALF_UP);
    }

    /**
     * 将数字转换成以万为单位或者以亿为单位，因为在前端数字太大显示有问题
     *
     * @param amount 金额
     * @return result
     * @date 2018年1月18日
     */
    public static String amountConversion(BigDecimal amount) {
        if (amount == null) {
            return "-";
        }
        // 最终返回的结果值
        String result;
        // 四舍五入后的值
        BigDecimal value;
        // 转换后的值
        BigDecimal tempValue;

        // 默认非负数值
        boolean negative = amount.compareTo(BigDecimal.ZERO) < 0;
        // 小于0是负数,先转正数
        if (negative) {
            amount = amount.abs();
        }

        // 金额大于1百万小于1千万并保留1位小数点
        if (amount.compareTo(MILLIONS) > 0 && amount.compareTo(TEN_MILLION) < 0) {
            tempValue = amount.divide(MILLION, 2, RoundingMode.HALF_UP);
            value = formatNumber(tempValue, 1);
            if (negative) {
                value = value.negate();
            }
            result = formatWithThousandSeparator(value) + MILLION_UNIT;
            return result;
        }

        // 金额大于1千万小于1亿
        if (amount.compareTo(TEN_MILLION) > 0 && amount.compareTo(BILLION) < 0) {
            if (negative) {
                amount = amount.negate();
            }
            tempValue = amount.divide(MILLION, 2, RoundingMode.HALF_UP);

            // 大于等于一千万并小于一亿不显示小数点，并四舍五入
            if (tempValue.compareTo(THOUSAND) > 0 && tempValue.compareTo(TEN_THOUSAND) < 0) {
                value = formatNumber(tempValue, 2);
                // value = formatNumber(tempValue, 0);
            } else {
                value = formatNumber(tempValue, 3);
            }

            // 如果值刚好是10000万，则要变成1亿
            if (value.compareTo(MILLION) == 0) {
                result = formatWithThousandSeparator(value.divide(MILLION, 2, RoundingMode.HALF_UP)) + BILLION_UNIT;
            } else {
                result = formatWithThousandSeparator(value) + MILLION_UNIT;
            }
        }
        // 金额大于1亿
        else if (amount.compareTo(BILLION) > 0) {
            if (negative) {
                amount = amount.negate();
            }
            tempValue = amount.divide(BILLION, new MathContext(RoundingMode.UNNECESSARY.ordinal()));
            // 大于10或等于10个亿的保留两位小数
            int decimal = 3;
            if (amount.compareTo(BILLION.multiply(BigDecimal.TEN)) >= 0) {
                decimal = 2;
            }

            value = formatNumber(tempValue, decimal);
            result = formatWithThousandSeparator(value) + BILLION_UNIT;
        }
        // 大于一千小于1万
        else if (amount.compareTo(THOUSAND) > 0 && amount.compareTo(TEN_THOUSAND) < 0) {
            if (negative) {
                amount = amount.negate();
            }
            result = formatWithThousandSeparator(amount) + MILLION_UNIT;
        }
        // 大于一千小于一百万
        else if (amount.compareTo(THOUSAND) > 0 && amount.compareTo(MILLIONS) < 0) {
            if (negative) {
                amount = amount.negate();
            }
            tempValue = formatNumber(amount.divide(MILLION, new MathContext(RoundingMode.UNNECESSARY.ordinal())), 2);
            result = formatWithThousandSeparator(tempValue) + MILLION_UNIT;
        }
        // 小于一百的话
        else if (amount.compareTo(HUNDRED) < 0) {
            if (negative) {
                amount = amount.negate();
            }
            tempValue = formatNumber(amount, 2);
            result = formatWithThousandSeparator(tempValue);

        }
        // 大于100
        else if (amount.compareTo(HUNDRED) > 0) {
            if (negative) {
                amount = amount.negate();
            }
            tempValue = formatNumber(amount, 2);
            result = formatWithThousandSeparator(tempValue);
        } else {
            if (negative) {
                amount = amount.negate();
            }
            tempValue = amount.divide(MILLION, new MathContext(RoundingMode.UNNECESSARY.ordinal()));
            if (tempValue.compareTo(MILLIONS) >= 0) {
                value = formatNumber(tempValue, 1);
            } else {
                value = formatNumber(tempValue, 2);
            }
            result = formatWithThousandSeparator(value) + MILLION_UNIT;
        }
        return result;
    }

    /**
     * 格式化数字带千分位
     * 
     * @param value the value
     * @return value
     */
    private static String formatWithThousandSeparator(BigDecimal value) {
        DecimalFormat decimalFormat = new DecimalFormat("#,###.##");
        return decimalFormat.format(value);
    }

    /**
     * 对数字进行四舍五入，保留2位小数
     *
     * @param number 要四舍五入的数字
     * @param decimal 保留的小数点数
     * @return amount
     */
    private static BigDecimal formatNumber(BigDecimal number, int decimal) {
        return number.setScale(decimal, RoundingMode.HALF_UP);
    }

    /**
     * 保留N位小数（不四舍五入，直接截断）
     */
    public static String formatDecimalDown(BigDecimal value, int scale) {
        if (value == null) {
            return "0.00";
        }
        return value.setScale(scale, RoundingMode.DOWN).toPlainString();
    }

    /**
     * 保留2位小数（默认）
     */
    public static String formatDecimalDown(BigDecimal value) {
        return formatDecimalDown(value, DEFAULT_SCALE);
    }

    /**
     * 百分数（值本身就是 12.25 这种，不需要 ×100）
     * 
     * @return 非四舍五入版本
     */
    public static String formatPercentDirect(BigDecimal value) {
        return formatPercentDirect(value, DEFAULT_SCALE, RoundingMode.DOWN);
    }

    /**
     * 百分数（值本身就是 12.25 这种，不需要 ×100）
     * 
     * @return 四舍五入版本
     */
    public static String formatPercentDirectRounded(BigDecimal value) {
        return formatPercentDirect(value, DEFAULT_SCALE, RoundingMode.HALF_UP);
    }

    public static String formatPercentDirect(BigDecimal value, int scale, RoundingMode roundingMode) {
        if (value == null) {
            return "0.00%";
        }

        // 构造格式：#,##0.00
        StringBuilder pattern = new StringBuilder("#,##0");
        if (scale > 0) {
            pattern.append(".");
            pattern.append("0".repeat(scale));
        }

        DecimalFormat df = new DecimalFormat(pattern.toString());
        df.setRoundingMode(roundingMode);

        return df.format(value) + "%";
    }

    /**
     * 除法（避免 ArithmeticException）
     */
    public static BigDecimal safeDivide(BigDecimal a, BigDecimal b, int scale) {
        if (a == null || b == null || BigDecimal.ZERO.compareTo(b) == 0) {
            return BigDecimal.ZERO;
        }
        return a.divide(b, scale, RoundingMode.HALF_UP);
    }

    /**
     * 增长率计算 (同比/环比) (current - previous) / previous
     */
    public static BigDecimal calcGrowthRate(BigDecimal current, BigDecimal previous) {
        if (current == null || previous == null || BigDecimal.ZERO.compareTo(previous) == 0) {
            return BigDecimal.ZERO;
        }
        return current.subtract(previous).divide(previous, 6, RoundingMode.HALF_UP);
    }

    /**
     * 增长率直接输出百分比（截断）
     */
    public static String formatGrowthRate(BigDecimal current, BigDecimal previous) {
        BigDecimal rate = calcGrowthRate(current, previous);
        return formatPercentFromRatio(rate);
    }

    public static String formatPercentFromRatio(BigDecimal value) {
        return formatPercentFromRatio(value, DEFAULT_SCALE, RoundingMode.DOWN);
    }

    /**
     * 比例转百分比（0.123 → 12.30%）
     */
    public static String formatPercentFromRatio(BigDecimal value, int scale, RoundingMode mode) {
        if (value == null) {
            return "0.00%";
        }
        return value.multiply(BigDecimal.valueOf(100)).setScale(scale, mode).toPlainString() + "%";
    }

    public static String formatPercentFromRatioRounded(BigDecimal value) {
        return formatPercentFromRatio(value, DEFAULT_SCALE, RoundingMode.HALF_UP);
    }

    /**
     * 测试方法入口
     *
     * @param args main
     * @date 2018年1月18日
     */
    public static void main(String[] args) {
        System.out.println(formatPercentFromRatio(BigDecimal.valueOf(-30.9091714049696).divide(new BigDecimal(100), 7,
                                                                                               RoundingMode.HALF_UP)));
        System.out.println(new BigDecimal(-100).abs());
        System.out.println(new BigDecimal(-100).multiply(new BigDecimal(-1)));
    }
}
