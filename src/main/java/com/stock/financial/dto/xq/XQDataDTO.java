package com.stock.financial.dto.xq;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

public class XQDataDTO<T> {

    @JSONField(name = "quote_name")
    private String  quoteName;

    @JSONField(name = "currency_name")
    private String  currencyName;

    @JSONField(name = "org_type")
    private String  orgType;


    @JSONField(name = "last_report_name")
    private String  lastReportName;

    @JSONField(name = "statuses")
    private String  statuses;

    @JSONField(name = "currency")
    private String  currency;

    @JSONField(name = "list")
    private List<T> list;

    public String getQuoteName() {
        return quoteName;
    }

    public XQDataDTO<T> setQuoteName(String quoteName) {
        this.quoteName = quoteName;
        return this;
    }

    public String getCurrencyName() {
        return currencyName;
    }

    public XQDataDTO<T> setCurrencyName(String currencyName) {
        this.currencyName = currencyName;
        return this;
    }

    public String getOrgType() {
        return orgType;
    }

    public XQDataDTO<T> setOrgType(String orgType) {
        this.orgType = orgType;
        return this;
    }

    public String getLastReportName() {
        return lastReportName;
    }

    public XQDataDTO<T> setLastReportName(String lastReportName) {
        this.lastReportName = lastReportName;
        return this;
    }

    public String getStatuses() {
        return statuses;
    }

    public XQDataDTO<T> setStatuses(String statuses) {
        this.statuses = statuses;
        return this;
    }

    public String getCurrency() {
        return currency;
    }

    public XQDataDTO<T> setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    public List<T> getList() {
        return list;
    }

    public XQDataDTO<T> setList(List<T> list) {
        this.list = list;
        return this;
    }
}
