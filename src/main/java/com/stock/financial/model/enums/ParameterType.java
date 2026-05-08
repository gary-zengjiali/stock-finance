package com.stock.financial.model.enums;

import java.math.BigDecimal;

import com.stock.financial.dto.futu.*;
import com.stock.financial.model.news.CurrentValue;

import lombok.Getter;

@Getter
public enum ParameterType {

                           /**
                            * defined
                            */
                           LONG(LongValue.class.getSimpleName()),

                           STRING(StringValue.class.getSimpleName()),

                           BIG_DECIMAL(BigDecimalValue.class.getSimpleName()),

                           DATE(DateTimeValue.class.getSimpleName()),

                           QUARTER_DATE(QuarterDateTimeValue.class.getSimpleName()),

    ;

    private final String code;

    private CurrentValue currentValue;

    ParameterType(String code){
        this.code = code;
    }

    public static ParameterType getByCode(String code) {
        if (null == code || code.isEmpty()) {
            return null;
        }
        for (ParameterType value : values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }

    public void setCurrentValue(String value, Long rawValue, String ratio, String ringRatio) {
        setCurrentValue(new LongValue(value, rawValue, ratio, ringRatio));
    }

    public void setCurrentValue(String value, String rawValue, String ratio, String ringRatio) {
        setCurrentValue(new StringValue(value, rawValue, ratio, ringRatio));
    }

    public void setCurrentValue(String value, BigDecimal rawValue, String ratio, String ringRatio) {
        setCurrentValue(BigDecimalValue.ofRaw(value, rawValue, ratio, ringRatio));
    }

    public void setCurrentValue(CurrentValue currentValue) {
        this.currentValue = currentValue;
    }
}
