package com.stock.financial.utils;

import java.text.SimpleDateFormat;

import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

/**
 * @ClassName: KeyUtils
 * @description: key值工具
 * @author: gary
 * @date: Created in 15:13 2021-01-21
 * @Version: 1.0
 **/
public final class KeyUtils {

    private final static DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormat.forPattern("yyyy-MM-dd");
    private final static SimpleDateFormat  SDF                 = new SimpleDateFormat("yyyyMMdd");

    private KeyUtils(){

    }

    /**
     * 时间转换为yyyyMMdd格式
     *
     * @param reportDate 时间（格式为yyyy/MM/dd 00:00:00）
     * @return key
     */
    public static Integer dateKey(String reportDate) {
        DateTime date = DATE_TIME_FORMATTER.parseDateTime(getDate(reportDate));
        return Integer.valueOf(SDF.format(date.toDate()));
    }

    /**
     * 获取year key
     * 
     * @param reportDate date
     * @return year
     */
    public static Integer yearKey(String reportDate) {
        DateTime date = DATE_TIME_FORMATTER.parseDateTime(getDate(reportDate));
        return date.getYear();
    }

    /**
     * 转换string date
     * 
     * @param reportDate date
     * @return date
     */
    private static String getDate(String reportDate) {
        reportDate = reportDate.replace(" 00:00:00", "");
        reportDate = reportDate.replace("/", "-");
        return reportDate;
    }

}
