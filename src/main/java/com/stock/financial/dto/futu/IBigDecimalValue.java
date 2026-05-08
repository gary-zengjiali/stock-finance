package com.stock.financial.dto.futu;

import com.stock.financial.model.news.CurrentValue;

import java.math.BigDecimal;

public interface IBigDecimalValue extends CurrentValue {

    IBigDecimalValue setRawValue(BigDecimal rawValue);
}
