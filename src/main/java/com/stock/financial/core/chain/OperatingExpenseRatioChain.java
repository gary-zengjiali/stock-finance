package com.stock.financial.core.chain;

import com.stock.financial.cache.IncomeStatementDataCache;
import com.stock.financial.dto.futu.BigDecimalValue;
import com.stock.financial.model.enums.GrowthType;
import com.stock.financial.model.news.IncomeStatementData;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

/**
 * 计算销售费用/营业费用
 */
@Service
public class OperatingExpenseRatioChain extends AbstractGrowthChain {

    @Override
    public void execute(CalculateContext context) {
        // 获取利润表
        IncomeStatementData incomeStatement = context.getIncomeStatement();
        if (incomeStatement == null) {
            return;
        }
        // 获取销售费用/营业费用
        BigDecimalValue value = incomeStatement.getOperatingExpense();
        BigDecimal operatingExpense = value.getRawValue();
        // 获取前年的林润表
        Map<GrowthType, String> lastDateMap = incomeStatement.getEndDate().getLastDateMap();

        Map<String, IncomeStatementData> map = IncomeStatementDataCache.getInstance().obtainMap(incomeStatement.getCode());
        // 循环获取前年的利润表：如：当前是2021年12月31号，往前推两年得到20191231、20181231...
        lastDateMap.forEach((key, date) -> {
            // 后去前年的利润表
            IncomeStatementData last = map.get(date);
            if (last == null) {
                return;
            }
            // 获取前年的销售费用/营业费用
            BigDecimal lastOperatingExpense = last.getOperatingExpense().getRawValue();
            BigDecimal amount = calculate(operatingExpense, lastOperatingExpense);
            setValue(key, amount, value);
        });
    }
}
