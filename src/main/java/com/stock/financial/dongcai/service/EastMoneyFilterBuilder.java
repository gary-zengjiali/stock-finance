package com.stock.financial.dongcai.service;

import java.util.ArrayList;
import java.util.List;
public class EastMoneyFilterBuilder {

    private String secuCode;
    private List<String> reportDates = new ArrayList<>();

    public EastMoneyFilterBuilder secuCode(String secuCode) {
        this.secuCode = secuCode;
        return this;
    }

    public EastMoneyFilterBuilder reportDates(List<String> dates) {
        this.reportDates = dates;
        return this;
    }

    public String build() {
        StringBuilder sb = new StringBuilder();

        if (secuCode != null) {
            sb.append("(SECUCODE=\"").append(secuCode).append("\")");
        }

        if (reportDates != null && !reportDates.isEmpty()) {
            String dateStr = reportDates.stream()
                    .map(d -> "'" + d + "'")
                    .reduce((a, b) -> a + "," + b)
                    .orElse("");

            sb.append("(REPORT_DATE in (").append(dateStr).append("))");
        }

        return sb.toString();
    }
}