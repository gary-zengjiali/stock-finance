package com.stock.financial.dongcai.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.JSON;
import com.stock.financial.dto.dc.*;
import com.stock.financial.model.enums.DcCompanyType;
import com.stock.financial.model.enums.IncomeQueryType;
import com.stock.financial.utils.DateUtil;
import com.stock.financial.utils.HttpClientUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * @ClassName: DongcaiService
 * @description: TODO
 * @author: gary
 * @date: Created in 12:30 2021-01-14
 * @Version: 1.0
 **/
@Slf4j
@Service
public class DcHttpClientService {

    private static final String F10_BASE_URL = "http://f10.eastmoney.com/NewFinanceAnalysis/";

    @Resource
    private RestTemplate restTemplate;

    private final Map<String, DcCompanyType> companyTypeCache = new ConcurrentHashMap<>();

    /**
     * 利润表
     *
     * @param code 代码
     * @return 利润表
     */
    public List<OperateProfitDetailDTO> findLrReport(String code, IncomeQueryType type) {
        DateDTO dateVO = getDates(type, code);

        if (dateVO.getData() == null || dateVO.getData().isEmpty()) {
            return Collections.emptyList();
        }

        List<OperateProfitDetailDTO> list = new ArrayList<>();
        List<String> dates = new ArrayList<>();

        for (int i = 0; i < dateVO.getData().size(); i++) {
            DateDataDTO date = dateVO.getData().get(i);
            String reportDate = DateUtil.formatTime(date.getReportDate(), "yyyy-MM-dd");
            dates.add(reportDate);

            if (dates.size() == 5 || i == dateVO.getData().size() - 1) {
                String url = EastMoneyApiBuilder.build(type, code, new ArrayList<>(dates), 1, dates.size());

                List<OperateProfitDetailDTO> result = getRequest(url);
                list.addAll(result);
                dates.clear();
            }
        }

        return list;
    }

    /**
     * 获取所有年份
     *
     * @param code 代码
     * @return 年份
     */
    public DateDTO getDates(IncomeQueryType type, String code) {
        DcCompanyType companyType = resolveCompanyType(type, code);
        return getDates(type, code, companyType);
    }

    private DateDTO getDates(IncomeQueryType type, String code, DcCompanyType companyType) {
        String url = F10_BASE_URL + "lrbDateAjaxNew?companyType=%s&reportDateType=%s&code=%s";
        String result = restTemplate.getForObject(String.format(url, companyType.getVal(), type.ordinal(), code),
                                                  String.class);
        DongcaiResponseDTO<DateDataDTO> response = JSON.parseObject(result, DongcaiResponseDTO.class);
        assert response != null;
        checkResponse(response, code);
        return JSON.parseObject(result, DateDTO.class);
    }

    private DcCompanyType resolveCompanyType(IncomeQueryType type, String code) {
        return companyTypeCache.computeIfAbsent(code, stockCode -> {
            for (DcCompanyType companyType : DcCompanyType.values()) {
                DateDTO dateDTO = getDates(type, stockCode, companyType);
                if (dateDTO != null && dateDTO.getData() != null && !dateDTO.getData().isEmpty()) {
                    return companyType;
                }
            }
            return DcCompanyType.GENERAL;
        });
    }

    /**
     * 请求
     *
     * @param url 地址
     * @return result
     */
    private List<OperateProfitDetailDTO> getRequest(String url) {
        String strJson;
        try {
            strJson = HttpClientUtils.get(url);
        } catch (Exception e) {
            log.error("get request occurred Exception.url:{}", url, e);
            throw e;
        }
        NewResultDTO result;
        try {
            result = JSON.parseObject(strJson, NewResultDTO.class);
        } catch (Exception e) {
            log.error("get result occurred Exception.json:{},url:{}", strJson, url, e);
            throw new RuntimeException("parse json error", e);
        }
        if (result.getCode() != 0) {
            log.warn("request.status:{},message:{},url:{}", result.getCode(), result.getMessage(), url);
            return new ArrayList<>();
        }
        return JSON.parseArray(result.getResult().getData(), OperateProfitDetailDTO.class);
    }

    private void checkResponse(DongcaiResponseDTO<?> response, String code) {
        if (response.getStatus() == null) {
            return;
        }
        if (response.getStatus() == -1) {
            log.warn("request.stockCode:{},status:{},message:{}", code, response.getStatus(), response.getMessage());
            throw new RuntimeException("stockCode:" + code + "->" + response.getMessage());
        }
    }
}
