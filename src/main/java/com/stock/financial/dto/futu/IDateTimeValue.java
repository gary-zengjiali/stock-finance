package com.stock.financial.dto.futu;

import com.stock.financial.model.enums.GrowthType;
import com.stock.financial.model.news.CurrentValue;
import org.joda.time.DateTime;

import java.util.List;
import java.util.Map;

public interface IDateTimeValue extends CurrentValue {

    String getDate();

    String getLastDate();

    Map<GrowthType, String> getLastDateMap();

    int getMonth();


    IDateTimeValue setRawValue(DateTime rawValue);
}
