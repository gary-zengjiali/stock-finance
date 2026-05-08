package com.stock.financial.core.chain;

import com.stock.financial.cache.BalanceSheetDataCache;
import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.model.enums.GrowthType;
import com.stock.financial.model.news.BalanceSheetData;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

/**
 * 计算总负债增速
 */
@Service
public class TotalLiabilityRatioChain extends AbstractGrowthChain {

    @Override
    public void execute(CalculateContext context) {
        //获取利润表
        BalanceSheetData balanceSheet = context.getBalanceSheet();
        if (balanceSheet == null) {
            return;
        }
        //获取总负债增速
        BigDecimalValue value         = balanceSheet.getTotalLiability();
        BigDecimal      currentAmount = value.getRawValue();
        //获取前年的林润表
        Map<GrowthType, String> lastDateMap = balanceSheet.getEndDate().getLastDateMap();

        Map<String, BalanceSheetData> map = BalanceSheetDataCache.getInstance().obtainMap(balanceSheet.getCode());
        //循环获取前年的利润表：如：当前是2021年12月31号，往前推两年得到20191231、20181231...
        lastDateMap.forEach((key, date) -> {
            //后去前年的利润表
            BalanceSheetData last = map.get(date);
            if (last == null) {
                return;
            }
            //获取前年的总负债增速
            BigDecimal lastAmount = last.getTotalLiability().getRawValue();
            BigDecimal result     = calculate(currentAmount, lastAmount);
            setValue(key, result, value);
        });
    }
}
