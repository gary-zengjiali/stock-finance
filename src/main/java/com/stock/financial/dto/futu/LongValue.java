package com.stock.financial.dto.futu;

import lombok.Getter;

@Getter
public class LongValue implements ILongValue {

    private String value;

    private Long   rawValue;

    private String ratio;

    private String ringRatio;

    public LongValue(){
    }

    public LongValue(Long value){
        this.value = value.toString();
        this.rawValue = value;
        this.ratio = value.toString();
        this.ringRatio = value.toString();
    }

    public LongValue(String value, Long rawValue, String ratio, String ringRatio){
        this.value = value;
        this.rawValue = rawValue;
        this.ratio = ratio;
        this.ringRatio = ringRatio;
    }

    public LongValue setValue(String value) {
        this.value = value;
        return this;
    }

    @Override
    public LongValue setRawValue(Long rawValue) {
        this.rawValue = rawValue;
        return this;
    }

    public LongValue setRatio(String ratio) {
        this.ratio = ratio;
        return this;
    }

    public LongValue setRingRatio(String ringRatio) {
        this.ringRatio = ringRatio;
        return this;
    }
}
