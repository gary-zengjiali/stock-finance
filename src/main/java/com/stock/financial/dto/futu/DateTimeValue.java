package com.stock.financial.dto.futu;

import java.util.HashMap;
import java.util.Map;

import org.joda.time.DateTime;
import org.joda.time.LocalDate;

import com.stock.financial.model.enums.GrowthType;

/**
 * 年度
 */
public class DateTimeValue implements IDateTimeValue {

    /**
     * yyyMMdd
     */
    private String                  date;

    /**
     * yyyyMMdd
     */
    private String                  lastDate;

    /*** yyyyMMdd 用来计算两年增长速度，三年增长速度 */
    private Map<GrowthType, String> lastDateMap;

    private int                     month;

    private String                  value;

    private DateTime                rawValue;

    private String                  ratio;

    private String                  ringRatio;

    public DateTimeValue(DateTime rawValue){
        this.value = String.valueOf(rawValue.getMillis());
        this.rawValue = rawValue;
        this.date = rawValue.toString("yyyyMMdd");
        this.month = rawValue.getMonthOfYear();
        LocalDate localDate = rawValue.toLocalDate();
        setLastDate(localDate);
    }

    public String getNextQuarter() {
        LocalDate localDate = rawValue.toLocalDate();
        return localDate.plusMonths(3).toString("yyyyMMdd");
    }

    private void setLastDate(LocalDate localDate) {
        Map<GrowthType, String> lastDatesMap = new HashMap<>();
        // 统计2-3年度或者季度的增长速度
        // <p>起始从第二年开始计算，本身数据同居同比（ratio）就是统计去年到今年的增长速度</p>
        // <p>我们要从前年到现在的增长速度：如目前是2021-12，那2019-2021，2018-2021的增长速度，想算更多年份的统计就以此类推,</p>
        int begin = 1;
        // 设置上一年
        this.lastDate = localDate.plusYears(-1).toString("yyyyMMdd");
        for (int i = 1; i <= GrowthType.values().length; i++) {
            // 新增三个年度：20191231、20181231、20171231
            GrowthType value = GrowthType.values()[i - 1];
            lastDatesMap.put(value, localDate.plusYears((begin + i) * -1).toString("yyyyMMdd"));
        }
        setLastDateMap(lastDatesMap);
    }

    public static void main(String[] args) {
        for (int i = 1; i <= GrowthType.values().length; i++) {
            GrowthType value = GrowthType.values()[i - 1];
            System.out.println(value);
        }
    }

    public String getLastDate() {
        return lastDate;
    }

    public void setLastDate(String lastDate) {
        this.lastDate = lastDate;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public String getValue() {
        return value;
    }

    public DateTimeValue setValue(String value) {
        this.value = value;
        return this;
    }

    @Override
    public DateTimeValue setRawValue(DateTime rawValue) {
        this.rawValue = rawValue;
        return this;
    }

    public DateTime getRawValue() {
        return rawValue;
    }

    public String getRatio() {
        return ratio;
    }

    public DateTimeValue setRatio(String ratio) {
        this.ratio = ratio;
        return this;
    }

    public String getRingRatio() {
        return ringRatio;
    }

    public DateTimeValue setRingRatio(String ringRatio) {
        this.ringRatio = ringRatio;
        return this;
    }

    @Override
    public Map<GrowthType, String> getLastDateMap() {
        return lastDateMap;
    }

    public void setLastDateMap(Map<GrowthType, String> lastDateMap) {
        this.lastDateMap = lastDateMap;
    }
}
