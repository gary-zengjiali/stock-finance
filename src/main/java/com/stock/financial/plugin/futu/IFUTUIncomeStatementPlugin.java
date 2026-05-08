package com.stock.financial.plugin.futu;

import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.futu.IncomeStatementDTO;
import com.stock.financial.dto.ResponseDTO;

import java.util.List;

public interface IFUTUIncomeStatementPlugin {

    ResponseDTO<List<IncomeStatementDTO>> list(StockQuery query);
}
