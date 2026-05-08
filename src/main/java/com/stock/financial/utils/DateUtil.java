package com.stock.financial.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

/**
 * java8日期工具
 *
 * @author pitt
 * @version $Id: LocalDateTimeUtil.java, v 0.1 2018年10月27日 00:10 AM pitt Exp $
 **/
public final class DateUtil {

    private static final String            DEFAULT_PATTERN   = "yyyy-MM-dd HH:mm:ss";
    private static final DateTimeFormatter DEFAULT_FORMATTER = DateTimeFormat.forPattern(DEFAULT_PATTERN);

    private DateUtil(){

    }

    /**
     * String → DateTime
     */
    public static DateTime parse(String dateStr) {
        if (isBlank(dateStr)) {
            return null;
        }
        return DateTime.parse(dateStr, DEFAULT_FORMATTER);
    }

    /**
     * 判空
     */
    private static boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * parse data to yyyy/MM/dd
     * 
     * @param date the date
     * @return yyyy/MM/dd
     */
    public static String dateToYyyyMMdd(Date date) {
        if (date == null) {
            return "";
        }
        return new DateTime(date).toString("yyyy-MM-dd");
    }

    /**
     * parse date
     * 
     * @param date the timestamp
     * @return the date
     */
    public static String parseToString(long date) {
        DateTime dateTime = new DateTime(date);
        return dateTime.toString("yyyy-MM-dd");
    }

    /**
     * Date转换为LocalDateTime.
     *
     * @param date 时间
     * @return java.time.LocalDateTime
     */
    public static LocalDateTime convertDateToLDT(Date date) {
        return LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
    }

    /**
     * LocalDateTime转换为Date.
     *
     * @param time 时间
     * @return java.util.Date
     */
    public static Date convertLDTToDate(LocalDateTime time) {
        return Date.from(time.atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     * 获取指定日期的毫秒.
     *
     * @param time 时间
     * @return java.lang.Long
     */
    public static Long getMilliByTime(LocalDateTime time) {
        return time.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    /**
     * 获取指定日期的秒.
     *
     * @param time 时间
     * @return java.lang.Long
     */
    public static Long getSecondsByTime(LocalDateTime time) {
        return time.atZone(ZoneId.systemDefault()).toInstant().getEpochSecond();
    }

    /**
     * 获取指定时间的指定格式.
     *
     * @param time 时间
     * @param pattern 格式
     * @return java.lang.String
     */
    public static String formatTime(LocalDateTime time, String pattern) {
        if (StringUtils.isBlank(pattern)) {
            pattern = "";
        }
        return time.format(java.time.format.DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 获取当前时间的指定格式.
     *
     * @param pattern 格式
     * @return java.lang.String
     */
    public static String formatNow(String pattern) {
        return formatTime(LocalDateTime.now(), pattern);
    }

    /**
     * 日期加上一个数,根据field不同加不同值,field为ChronoUnit.*.
     *
     * @param time 时间
     * @param number 数量
     * @param field 字段
     * @return java.time.LocalDateTime
     */
    public static LocalDateTime plus(LocalDateTime time, long number, TemporalUnit field) {
        return time.plus(number, field);
    }

    /**
     * 日期减去一个数,根据field不同减不同值,field参数为ChronoUnit.*.
     *
     * @param time 时间
     * @param number 数量
     * @param field 字段
     * @return java.time.LocalDateTime
     */
    public static LocalDateTime minu(LocalDateTime time, long number, TemporalUnit field) {
        return time.minus(number, field);
    }

    /**
     * 获取两个日期的差 field参数为ChronoUnit.*.
     *
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param field 字段
     * @return long 结果
     */
    public static long betweenTwoTime(LocalDateTime startTime, LocalDateTime endTime, ChronoUnit field) {
        Period period = Period.between(LocalDate.from(startTime), LocalDate.from(endTime));
        if (field == ChronoUnit.YEARS) {
            return period.getYears();
        }
        if (field == ChronoUnit.MONTHS) {
            return period.getYears() * 12L + period.getMonths();
        }
        return field.between(startTime, endTime);
    }

    /**
     * 获取一天的开始时间，2018,10,22 00:00.
     *
     * @param time 时间
     * @return java.time.LocalDateTime
     */
    public static LocalDateTime getDayStart(LocalDateTime time) {
        return time.withHour(0).withMinute(0).withSecond(0).withNano(0);
    }

    /**
     * 获取一天的结束时间，2018,10,22 23:59:59.999999999.
     *
     * @param time 时间
     * @return java.time.LocalDateTime
     */
    public static LocalDateTime getDayEnd(LocalDateTime time) {
        return time.withHour(23).withMinute(59).withSecond(59).withNano(999999999);
    }

}
