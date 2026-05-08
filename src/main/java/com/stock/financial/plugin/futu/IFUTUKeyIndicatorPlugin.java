package com.stock.financial.plugin.futu;

import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.futu.KeyIndicators;
import com.stock.financial.dto.ResponseDTO;

import java.util.List;

public interface IFUTUKeyIndicatorPlugin {

    ResponseDTO<List<KeyIndicators>> list(StockQuery query);

}
