package com.stock.financial.model.enums;

/**
 * @ClassName: ReportDateType
 * @description: 报告期
 * @author: gary
 * @date: Created in 10:23 2021-01-22
 * @Version: 1.0
 **/
public enum PluginType implements QuarterType {

                                               /** defined */
                                               XQ("XQ", "xqBalanceSheetPlugin", "xqCashFlowPlugin",
                                                  "xqIncomeStatementPlugin", "xqKeyIndicatorPlugin", "雪球"),

                                               DC("DC", "dcBalanceSheetPlugin", "dcCashFlowPlugin",
                                                  "dcIncomeStatementPlugin", "dcKeyIndicatorsPlugin", "东财"),

                                               FUTU("FUTU", "futuBalanceSheetPlugin", "futuCashFlowPlugin",
                                                    "futuIncomeStatementPlugin", "futuKeyIndicatorsPlugin", "富途牛牛");

    private final String code;

    private final String balanceSheetPlugin;

    private final String cashFlowPlugin;

    private final String incomeStatementPlugin;

    private final String keyIndicatorsPlugin;

    private final String desc;

    PluginType(String code, String balanceSheetPlugin, String cashFlowPlugin, String incomeStatementPlugin,
               String keyIndicatorsPlugin, String desc){
        this.balanceSheetPlugin = balanceSheetPlugin;
        this.cashFlowPlugin = cashFlowPlugin;
        this.incomeStatementPlugin = incomeStatementPlugin;
        this.keyIndicatorsPlugin = keyIndicatorsPlugin;
        this.code = code;
        this.desc = desc;
    }

    public static PluginType getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (PluginType value : values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }

    public String getBalanceSheetPlugin() {
        return balanceSheetPlugin;
    }

    public String getCashFlowPlugin() {
        return cashFlowPlugin;
    }

    public String getIncomeStatementPlugin() {
        return incomeStatementPlugin;
    }

    public String getKeyIndicatorsPlugin() {
        return keyIndicatorsPlugin;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

}
