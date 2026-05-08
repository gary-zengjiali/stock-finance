package com.stock.financial.core.chain;

import com.stock.financial.cache.CashFlowDataCache;
import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.model.enums.GrowthType;
import com.stock.financial.model.news.BalanceSheetData;
import com.stock.financial.model.news.CashFlowData;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

/**
 * 计算经营活动产生的现金流量净额增速
 */
@Service
public class NetOperateCashFlowRatioChain extends AbstractGrowthChain {

    @Override
    public void execute(CalculateContext context) {
        BalanceSheetData balanceSheetData = context.getBalanceSheet();
        if (balanceSheetData == null) {
            return;
        }
        String                    cashFlowKey = balanceSheetData.getEndDate().getDate();
        Map<String, CashFlowData> map         = CashFlowDataCache.getInstance().obtainMap(context.getBalanceSheet().getCode());
        //获取利润表
        CashFlowData cashFlowData = map.get(cashFlowKey);
        if (cashFlowData == null) {
            return;
        }
        //获取经营活动产生的现金流量净额增速
        BigDecimalValue value         = cashFlowData.getNetOperateCashFlow();
        BigDecimal      currentAmount = value.getRawValue();
        //获取前年的林润表
        Map<GrowthType, String> lastDateMap = cashFlowData.getEndDate().getLastDateMap();

        //循环获取前年的利润表：如：当前是2021年12月31号，往前推两年得到20191231、20181231...
        lastDateMap.forEach((key, date) -> {
            //后去前年的利润表
            CashFlowData last = map.get(date);
            if (last == null) {
                return;
            }
            //获取前年的经营活动产生的现金流量净额增速
            BigDecimal lastAmount = last.getNetOperateCashFlow().getRawValue();
            BigDecimal result     = calculate(currentAmount, lastAmount);
            setValue(key, result, value);
        });
    }
}
