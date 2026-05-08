package com.stock.financial.plugin.futu;

import com.stock.financial.dto.dc.OperateProfitDetailDTO;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.ResponseDTO;

import java.util.List;

public interface IDcIncomeStatementPlugin {

    ResponseDTO<List<OperateProfitDetailDTO>> list(StockQuery query);
}
