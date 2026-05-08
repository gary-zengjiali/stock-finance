package com.stock.financial.dto.futu;

import com.stock.financial.model.news.CurrentValue;

public interface ILongValue extends CurrentValue {

    ILongValue setRawValue(Long rawValue);
}
