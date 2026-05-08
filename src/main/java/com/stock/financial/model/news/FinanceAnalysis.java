package com.stock.financial.model.news;

import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FinanceAnalysis {

    private Map<Integer, CashFlowData> cashFlowMap;
}
