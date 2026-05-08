package com.stock.financial.plugin;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;

import com.stock.financial.dto.ResponseDTO;
import com.stock.financial.plugin.futu.IFUTUIncomeStatementPlugin;
import com.stock.financial.plugin.futu.IFUTUKeyIndicatorPlugin;
import org.joda.time.DateTime;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.stock.financial.StockFinanceApplication;
import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.futu.*;
import com.stock.financial.model.enums.FUTUQuarterType;
import com.stock.financial.model.news.BalanceSheetData;
import com.stock.financial.model.news.IncomeStatementData;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest(classes = StockFinanceApplication.class)
public class FUTUPluginTest {

    @Resource
    private IFUTUKeyIndicatorPlugin keyIndicatorPlugin;

    @Resource
    private Plugin<BalanceSheetDTO>    futuBalanceSheetPlugin;

    @Resource
    private IFUTUIncomeStatementPlugin incomeStatementPlugin;

    @Test
    public void keyIndicatorsTest() {
        StockQuery query = new StockQuery("002821", "凯莱英", FUTUQuarterType.Q4);

        ResponseDTO<List<KeyIndicators>> response = keyIndicatorPlugin.list(query);
        log.info("{}", response);
    }

    @Test
    public void getBalanceSheets() {
        StockQuery query = new StockQuery("002821", "凯莱英", FUTUQuarterType.Q4);
        ResponseDTO<List<BalanceSheetDTO>> balanceSheetResponse = futuBalanceSheetPlugin.onSubscribe(query);
        List<BalanceSheetData> balanceSheets = new ArrayList<>();
        for (BalanceSheetDTO source : balanceSheetResponse.getData()) {
            BalanceSheetData target = new BalanceSheetData(query.getCode());
            target.setEndDate(new DateTimeValue(new DateTime(source.getEndDate().getRawValue() * 1000)));
            target.setCashEquivalents(source.getCashEquivalents());
            target.setBillReceivable(source.getBillReceivable());
            target.setAccountReceivable(source.getAccountReceivable());
            target.setOtherReceivable(source.getOtherReceivable());
            target.setAdvancePayment(source.getAdvancePayment());
            target.setInventories(source.getInventories());
            target.setTotalCurrentAssets(source.getTotalCurrentAssets());
            target.setHoldForSaleAssets(source.getHoldForSaleAssets());
            target.setFixedAssets(source.getFixedAssets());
            target.setConstruInProcess(source.getConstruInProcess());
            target.setGoodWill(source.getGoodWill());
            target.setTotalAssets(source.getTotalAssets());
            target.setAdvanceReceipts(source.getAdvanceReceipts());
            target.setTotalCurrentLiability(source.getTotalCurrentLiability());
            target.setTotalNonCurrentLiability(source.getTotalNonCurrentLiability());
            target.setTotalLiability(source.getTotalLiability());
            target.setSurplusReserveFund(source.getSurplusReserveFund());
            target.setRetainedProfit(source.getRetainedProfit());
            target.setSEWithoutMI(source.getSEWithoutMI());
            target.setMinorityInterests(source.getMinorityInterests());
            target.setTotalShareholderEquity(source.getTotalShareholderEquity());
            target.setBillAccReceivable(source.getBillAccReceivable());
            target.setContractLiability(source.getContractLiability());
            target.setContractualAssets(source.getContractualAssets());
            target.setNotAccountsPayable(source.getNotAccountsPayable());

            balanceSheets.add(target);
        }
        log.info("{}", balanceSheets);
    }

    @Test
    public void getIncomeStatements() {
        StockQuery query = new StockQuery("002821", "凯莱英", FUTUQuarterType.Q4);

        ResponseDTO<List<IncomeStatementDTO>> incomeStateResponse = incomeStatementPlugin.list(query);
        List<IncomeStatementData> incomeStatements = new ArrayList<>();
        for (IncomeStatementDTO source : incomeStateResponse.getData()) {
            IncomeStatementData target = new IncomeStatementData(query.getCode());
            target.setEndDate(new DateTimeValue(new DateTime(source.getEndDate().getRawValue() * 1000)));
            target.setTotalOperatingRevenue(source.getTotalOperatingRevenue());
            target.setOperatingCost(source.getOperatingCost());
            target.setAdministrationExpense(source.getAdministrationExpense());
            target.setFinancialExpense(source.getFinancialExpense());
            target.setAssetImpairmentLoss(source.getAssetImpairmentLoss());
            target.setTotalOperatingCost(source.getTotalOperatingCost());
            target.setOtherNetRevenue(source.getOtherNetRevenue());
            target.setOperatingProfit(source.getOperatingProfit());
            target.setNonoperatingIncome(source.getNonoperatingIncome());
            target.setTotalProfit(source.getTotalProfit());
            target.setNetProfit(source.getNetProfit());
            target.setOperatingExpense(source.getOperatingExpense());
            target.setInvestIncome(source.getInvestIncome());
            incomeStatements.add(target);
        }
        log.info("{}", incomeStatements);
    }

}
