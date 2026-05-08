package com.stock.financial.dto.futu;

import com.stock.financial.model.news.CurrentValue;

public interface IStringValue extends CurrentValue {

    IStringValue setRawValue(String rawValue);
}
