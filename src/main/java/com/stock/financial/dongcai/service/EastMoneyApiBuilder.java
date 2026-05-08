package com.stock.financial.dongcai.service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

import com.stock.financial.model.enums.IncomeQueryType;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class EastMoneyApiBuilder {

    private static final String BASE_URL =
            "https://datacenter.eastmoney.com/securities/api/data/get";

    public static String build(IncomeQueryType queryType,
                               String secuCode,
                               List<String> dates,
                               int page,
                               int pageSize) {

        String filter = new EastMoneyFilterBuilder()
                .secuCode(secuCode)
                .reportDates(dates)
                .build();

        Map<String, String> params = new LinkedHashMap<>();
        params.put("type", queryType.getType());
        params.put("sty", queryType.getSty());
        params.put("filter", filter);
        params.put("p", String.valueOf(page));
        params.put("ps", String.valueOf(pageSize));
        params.put("sr", "-1");
        params.put("st", "REPORT_DATE");
        params.put("source", "HSF10");
        params.put("client", "PC");
        params.put("v", String.valueOf(System.currentTimeMillis()));

        return BASE_URL + "?" + buildQuery(params);
    }

    private static String buildQuery(Map<String, String> params) {
        return params.entrySet().stream()
                .map(e -> encode(e.getKey()) + "=" + encode(e.getValue()))
                .collect(Collectors.joining("&"));
    }

    private static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8)
                .replace("+", "%20");
    }
}