package com.stock.financial.dongcai.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.JSON;
import com.stock.financial.dto.dc.*;
import com.stock.financial.model.*;
import com.stock.financial.model.enums.DateReportType;
import com.stock.financial.model.enums.DcCompanyType;
import com.stock.financial.model.enums.KeyIndicatorType;
import com.stock.financial.model.enums.ReportDateType;
import com.stock.financial.model.enums.ReportType;
import com.stock.financial.utils.BeanUtils;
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
public class DcService {

    private static final String F10_BASE_URL = "http://f10.eastmoney.com/NewFinanceAnalysis/";

    @Resource
    private RestTemplate           restTemplate;

    @Resource
    private FinanceAnalysisService financeAnalysisService;

    private final Map<String, DcCompanyType> companyTypeCache = new ConcurrentHashMap<>();

    /**
     * 资产负债表
     *
     * @return vo
     */
    FinanceAnalysis findAll(String code) {
        FinanceAnalysis financeAnalysis = new FinanceAnalysis();
        // 按年度
        DateDTO annualDate = getDates(DateReportType.ANNUAL, code);
        // 按报告期
        DateDTO defaultDate = getDates(DateReportType.DEFAULT, code);
        // 利润表查询（按年度）
        List<OperateProfitDetailDTO> operateProfitDetails = findLr(annualDate, code, ReportDateType.ANNUAL,
                                                                   ReportType.DEFAULT);
        setOperateProfitDetails(financeAnalysis, operateProfitDetails);
        // 利润表查询（按报告期）
        List<OperateProfitReportDTO> operateProfitReportingDetails = findLrReport(defaultDate, code,
                                                                                  ReportDateType.DEFAULT,
                                                                                  ReportType.DEFAULT);
        setOperateProfitReports(financeAnalysis, operateProfitReportingDetails);

        // 利润表查询（按单季度）
        List<OperateProfitReportDTO> operateProfitQuarterDetails = findLrReport(defaultDate, code,
                                                                                ReportDateType.DEFAULT,
                                                                                ReportType.QUARTER);
        setOperateProfitQuarterDetails(financeAnalysis, operateProfitQuarterDetails);

        // 资产负债表查询（按年度）
        List<BalanceSheetDetailDTO> balanceSheetDetails = findZcfz(annualDate, ReportDateType.ANNUAL,
                                                                   ReportType.DEFAULT, code);
        setBalanceSheetDetails(financeAnalysis, balanceSheetDetails);

        // 资产负债表查询（按报告期）
        List<BalanceSheetReportDTO> balanceSheetReports = findZcfzReport(defaultDate, ReportDateType.DEFAULT,
                                                                         ReportType.DEFAULT, code);
        setBalanceSheetReports(financeAnalysis, balanceSheetReports);

        // 现金流量表查询（按年度）
        List<CashFlowDetailDTO> cashFlowDetails = findXjll(annualDate, ReportDateType.ANNUAL, ReportType.DEFAULT, code);
        setCashFlowDetails(financeAnalysis, cashFlowDetails);

        // 现金流量表查询（按报告期）
        List<CashFlowDetailDTO> cashFlowReports = findXjll(defaultDate, ReportDateType.DEFAULT, ReportType.DEFAULT,
                                                           code);
        setCashFlowReports(financeAnalysis, cashFlowReports);

        // 主要指标（报告期）
        List<KeyIndicatorsDTO> mainIndicators = findKeyIndicators(code, KeyIndicatorType.DEFAULT);
        setMainIndicators(financeAnalysis, mainIndicators);

        // 主要指标（按年度）
        List<KeyIndicatorsDTO> mainIndicatorsYear = findKeyIndicators(code, KeyIndicatorType.ANNUAL);
        setMainIndicatorsYear(financeAnalysis, mainIndicatorsYear);

        // 主要指标（按季度）
        List<KeyIndicatorsDTO> mainIndicatorsQuarter = findKeyIndicators(code, KeyIndicatorType.QUARTER);
        setMainIndicatorsQuarter(financeAnalysis, mainIndicatorsQuarter);

        // 分析计算
        financeAnalysisService.calculate(financeAnalysis);
        return financeAnalysis;
    }

    private void setMainIndicatorsQuarter(FinanceAnalysis financeAnalysis, List<KeyIndicatorsDTO> list) {
        List<MainIndicators> mainIndicators = new ArrayList<>();
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        for (KeyIndicatorsDTO dto : list) {
            MainIndicators o = new MainIndicators();
            BeanUtils.copy(dto, o);
            mainIndicators.add(o);
        }
        financeAnalysis.setMainIndicatorsQuarter(mainIndicators);
    }

    private void setMainIndicatorsYear(FinanceAnalysis financeAnalysis, List<KeyIndicatorsDTO> list) {
        List<MainIndicators> mainIndicators = new ArrayList<>();
        for (KeyIndicatorsDTO dto : list) {
            MainIndicators o = new MainIndicators();
            BeanUtils.copy(dto, o);
            mainIndicators.add(o);
        }
        financeAnalysis.setMainIndicatorsYear(mainIndicators);
    }

    private void setMainIndicators(FinanceAnalysis financeAnalysis, List<KeyIndicatorsDTO> list) {
        List<MainIndicators> mainIndicators = new ArrayList<>();
        for (KeyIndicatorsDTO dto : list) {
            MainIndicators o = new MainIndicators();
            BeanUtils.copy(dto, o);
            mainIndicators.add(o);
        }
        financeAnalysis.setMainIndicators(mainIndicators);
    }

    private void setCashFlowReports(FinanceAnalysis financeAnalysis, List<CashFlowDetailDTO> list) {
        List<CashFlowDetail> cashFlowReports = new ArrayList<>();
        for (CashFlowDetailDTO dto : list) {
            CashFlowDetail cashFlowDetail = new CashFlowDetail();
            BeanUtils.copy(dto, cashFlowDetail);
            cashFlowReports.add(cashFlowDetail);
        }
        financeAnalysis.setCashFlowReports(cashFlowReports);
    }

    private void setCashFlowDetails(FinanceAnalysis financeAnalysis, List<CashFlowDetailDTO> list) {
        List<CashFlowDetail> cashFlowDetails = new ArrayList<>();
        for (CashFlowDetailDTO dto : list) {
            CashFlowDetail cashFlowDetail = new CashFlowDetail();
            BeanUtils.copy(dto, cashFlowDetail);
            cashFlowDetails.add(cashFlowDetail);
        }
        financeAnalysis.setCashFlowDetails(cashFlowDetails);
    }

    private void setBalanceSheetReports(FinanceAnalysis financeAnalysis, List<BalanceSheetReportDTO> list) {
        List<BalanceSheetReport> balanceSheetReports = new ArrayList<>();
        for (BalanceSheetReportDTO dto : list) {
            BalanceSheetReport balanceSheetReport = new BalanceSheetReport();
            BeanUtils.copy(dto, balanceSheetReport);
            balanceSheetReport.setContractLiab(dto.getCONTRACT_LIAB());
            balanceSheetReport.setContractAsset(dto.getCONTRACT_ASSET());
            balanceSheetReports.add(balanceSheetReport);
        }
        financeAnalysis.setBalanceSheetReports(balanceSheetReports);
    }

    private void setBalanceSheetDetails(FinanceAnalysis financeAnalysis, List<BalanceSheetDetailDTO> list) {
        List<BalanceSheetDetail> balanceSheetDetails = new ArrayList<>();
        for (BalanceSheetDetailDTO dto : list) {
            BalanceSheetDetail balanceSheetDetail = new BalanceSheetDetail();
            BeanUtils.copy(dto, balanceSheetDetail);
            balanceSheetDetail.setContractLiab(dto.getCONTRACT_LIAB());
            balanceSheetDetail.setContractAsset(dto.getCONTRACT_ASSET());
            balanceSheetDetails.add(balanceSheetDetail);
        }
        financeAnalysis.setBalanceSheetDetails(balanceSheetDetails);
    }

    private void setOperateProfitQuarterDetails(FinanceAnalysis financeAnalysis, List<OperateProfitReportDTO> list) {
        financeAnalysis.setOperateProfitQuarterDetails(new ArrayList<>());
        for (OperateProfitReportDTO dto : list) {
            OperateProfitReport operateProfitReport = new OperateProfitReport();
            BeanUtils.copy(dto, operateProfitReport);
            operateProfitReport.setTotalOperateIncome(dto.getTOTAL_OPERATE_INCOME());
            financeAnalysis.getOperateProfitQuarterDetails().add(operateProfitReport);
        }
    }

    private void setOperateProfitReports(FinanceAnalysis financeAnalysis, List<OperateProfitReportDTO> list) {
        financeAnalysis.setOperateProfitReports(new ArrayList<>());
        for (OperateProfitReportDTO dto : list) {
            OperateProfitReport operateProfitReport = new OperateProfitReport();
            BeanUtils.copy(dto, operateProfitReport);
            operateProfitReport.setTotalOperateIncome(dto.getTOTAL_OPERATE_INCOME());
            financeAnalysis.getOperateProfitReports().add(operateProfitReport);
        }
    }

    private void setOperateProfitDetails(FinanceAnalysis financeAnalysis, List<OperateProfitDetailDTO> list) {
        List<FinancialStatement> operateProfitDetails = new ArrayList<>();
        for (OperateProfitDetailDTO dto : list) {
            FinancialStatement operateProfitDetail = new FinancialStatement();
            BeanUtils.copy(dto, operateProfitDetail);
            operateProfitDetail.setTotalOperateIncome(dto.getTOTAL_OPERATE_INCOME());
            operateProfitDetails.add(operateProfitDetail);
        }
        financeAnalysis.setOperateProfitDetails(operateProfitDetails);
    }

    /**
     * 获取所有年份
     *
     * @param code 代码
     * @return 年份
     */
    public DateDTO getDates(DateReportType reportDateType, String code) {
        DcCompanyType companyType = resolveCompanyType(reportDateType, code);
        return getDates(reportDateType, code, companyType);
    }

    private DateDTO getDates(DateReportType reportDateType, String code, DcCompanyType companyType) {
        String url = F10_BASE_URL + "lrbDateAjaxNew?companyType=%s&reportDateType=%s&code=%s";
        String result = restTemplate.getForObject(String.format(url, companyType.getVal(), reportDateType.getCode(),
                                                                code), String.class);
        DongcaiResponseDTO<DateDataDTO> response = JSON.parseObject(result, DongcaiResponseDTO.class);
        assert response != null;
        checkResponse(response, code);
        return JSON.parseObject(result, DateDTO.class);
    }

    private DcCompanyType resolveCompanyType(DateReportType reportDateType, String code) {
        return companyTypeCache.computeIfAbsent(code, stockCode -> {
            for (DcCompanyType companyType : DcCompanyType.values()) {
                DateDTO dateDTO = getDates(reportDateType, stockCode, companyType);
                if (dateDTO != null && !CollectionUtils.isEmpty(dateDTO.getData())) {
                    return companyType;
                }
            }
            return DcCompanyType.GENERAL;
        });
    }

    private DcCompanyType resolveCompanyType(ReportDateType reportDateType, String code) {
        DateReportType dateReportType = ReportDateType.ANNUAL.equals(reportDateType) ? DateReportType.ANNUAL
                                                                                     : DateReportType.DEFAULT;
        return resolveCompanyType(dateReportType, code);
    }

    /**
     * 主要指标
     *
     * @return 主要指标
     */
    public List<KeyIndicatorsDTO> findKeyIndicators(String code, KeyIndicatorType type) {
        // 每股收益
        String url = "http://f10.eastmoney.com/NewFinanceAnalysis/ZYZBAjaxNew?type=%s&code=%s";
        return getRequest(String.format(url, type.getVal(), code), KeyIndicatorsDTO.class);
    }

    /**
     * 现金流量表
     *
     * @return 现金流量表
     */
    public List<CashFlowDetailDTO> findXjll(DateDTO dateVO, ReportDateType reportDateType, ReportType reportType,
                                            String code) {
        // 现金流量
        String url = F10_BASE_URL + "xjllbAjaxNew?companyType=%s&reportDateType=%s&reportType=%s&dates=%s&code=%s";
        DcCompanyType companyType = resolveCompanyType(reportDateType, code);
        List<CashFlowDetailDTO> list = new ArrayList<>();
        List<String> dates = new ArrayList<>();
        for (int i = 0; i < dateVO.getData().size(); i++) {
            DateDataDTO date = dateVO.getData().get(i);
            String lastDate = DateUtil.formatTime(date.getReportDate(), "yyyy-MM-dd");
            dates.add(lastDate);
            if (dates.size() == 5) {
                String requestUrl = String.format(url, companyType.getVal(), reportDateType.getVal(), reportType.getVal(),
                                                  StringUtils.join(dates, "%2C"), code);
                List<CashFlowDetailDTO> cashFlowDetails = getRequest(requestUrl, CashFlowDetailDTO.class);
                if (CollectionUtils.isEmpty(cashFlowDetails)) {
                    continue;
                }
                list.addAll(cashFlowDetails);
                dates.clear();
                continue;
            }
            if ((i + 1) == dateVO.getData().size()) {
                String requestUrl = String.format(url, companyType.getVal(), reportDateType.getVal(), reportType.getVal(),
                                                  StringUtils.join(dates, "%2C"), code);
                List<CashFlowDetailDTO> cashFlowDetails = getRequest(requestUrl, CashFlowDetailDTO.class);
                if (CollectionUtils.isEmpty(cashFlowDetails)) {
                    continue;
                }
                list.addAll(cashFlowDetails);
            }
        }
        return list;
    }

    /**
     * 利润表
     *
     * @param code 代码
     * @param reportDateType 报告期类型
     * @return 利润表
     */
    private List<OperateProfitDetailDTO> findLr(DateDTO dateVO, String code, ReportDateType reportDateType,
                                                ReportType reportType) {

        if (dateVO.getData() == null) {
            return Collections.emptyList();
        }
        // 利润表
        String url = F10_BASE_URL + "lrbAjaxNew?companyType=%s&reportDateType=%s&reportType=%s&dates=%s&code=%s";
        DcCompanyType companyType = resolveCompanyType(reportDateType, code);
        List<OperateProfitDetailDTO> list = new ArrayList<>();
        List<String> dates = new ArrayList<>();
        for (int i = 0; i < dateVO.getData().size(); i++) {
            DateDataDTO date = dateVO.getData().get(i);
            String lastDate = DateUtil.formatTime(date.getReportDate(), "yyyy-MM-dd");
            dates.add(lastDate);
            if (dates.size() == 5) {
                getLrUrl(code, companyType, reportDateType, reportType, url, list, dates);
                dates.clear();
                continue;
            }
            if ((i + 1) == dateVO.getData().size()) {
                getLrUrl(code, companyType, reportDateType, reportType, url, list, dates);
            }
        }
        return list;
    }

    /**
     * 利润表
     *
     * @param code 代码
     * @param dateType 报告期类型
     * @return 利润表
     */
    public List<OperateProfitDetailDTO> findLr(String code, DateReportType dateType, ReportType reportType) {
        DateDTO defaultDate = getDates(dateType, code);
        // 利润表
        return findLr(defaultDate, code, dateType.getReportDateType(), reportType);
    }

    private void getLrUrl(String code, DcCompanyType companyType, ReportDateType reportDateType, ReportType reportType, String url,
                          List<OperateProfitDetailDTO> list, List<String> dates) {
        String requestUrl = String.format(url, companyType.getVal(), reportDateType.getVal(), reportType.getVal(),
                                          StringUtils.join(dates, "%2C"), code);
        List<OperateProfitDetailDTO> operateProfitDetails = getRequest(requestUrl, OperateProfitDetailDTO.class);
        if (CollectionUtils.isEmpty(operateProfitDetails)) {
            return;
        }
        list.addAll(operateProfitDetails);
    }

    /**
     * 利润表
     *
     * @param code 代码
     * @param reportDateType 报告期类型
     * @return 利润表
     */
    private List<OperateProfitReportDTO> findLrReport(DateDTO dateVO, String code, ReportDateType reportDateType,
                                                      ReportType reportType) {

        // 利润表
        String url = F10_BASE_URL + "lrbAjaxNew?companyType=%s&reportDateType=%s&reportType=%s&dates=%s&code=%s";
        DcCompanyType companyType = resolveCompanyType(reportDateType, code);
        List<OperateProfitReportDTO> list = new ArrayList<>();
        List<String> dates = new ArrayList<>();
        for (int i = 0; i < dateVO.getData().size(); i++) {
            DateDataDTO date = dateVO.getData().get(i);
            String lastDate = DateUtil.formatTime(date.getReportDate(), "yyyy-MM-dd");
            dates.add(lastDate);
            if (dates.size() == 5) {
                String requestUrl = String.format(url, companyType.getVal(), reportDateType.getVal(), reportType.getVal(),
                                                  StringUtils.join(dates, "%2C"), code);
                List<OperateProfitReportDTO> operateProfitDetails = getRequest(requestUrl,
                                                                               OperateProfitReportDTO.class);
                if (CollectionUtils.isEmpty(operateProfitDetails)) {
                    dates.clear();
                    dates.add(lastDate);
                    continue;
                }
                list.addAll(operateProfitDetails);
                dates.clear();
                continue;
            }

            if (i + 1 == dateVO.getData().size()) {
                String requestUrl = String.format(url, companyType.getVal(), reportDateType.getVal(), reportType.getVal(),
                                                  StringUtils.join(dates, "%2C"), code);
                List<OperateProfitReportDTO> operateProfitDetails = getRequest(requestUrl,
                                                                               OperateProfitReportDTO.class);
                if (CollectionUtils.isEmpty(operateProfitDetails)) {
                    continue;
                }
                list.addAll(operateProfitDetails);
            }
        }
        return list;
    }

    /**
     * 资产负债表
     *
     * @return 资产负债表
     */
    public List<BalanceSheetDetailDTO> findZcfz(DateDTO dateVO, ReportDateType reportDateType, ReportType reportType,
                                                String code) {
        // 资产负债
        String url = F10_BASE_URL + "zcfzbAjaxNew?companyType=%s&reportDateType=%s&reportType=%s&dates=%s&code=%s";
        DcCompanyType companyType = resolveCompanyType(reportDateType, code);
        List<BalanceSheetDetailDTO> list = new ArrayList<>();
        List<String> dates = new ArrayList<>();
        for (int i = 0; i < dateVO.getData().size(); i++) {
            DateDataDTO date = dateVO.getData().get(i);
            String lastDate = DateUtil.formatTime(date.getReportDate(), "yyyy-MM-dd");
            dates.add(lastDate);
            if (dates.size() == 5) {
                getZcfzUrl(companyType, reportDateType, reportType, code, url, list, dates);
                dates.clear();
                continue;
            }
            if ((i + 1) == dateVO.getData().size()) {
                getZcfzUrl(companyType, reportDateType, reportType, code, url, list, dates);
            }
        }

        return list;
    }

    /**
     * example:http://f10.eastmoney.com/NewFinanceAnalysis/zcfzbAjaxNew?companyType={companyType}&reportDateType=1&reportType=1&dates=2025-12-31%2C2024-12-31%2C2023-12-31%2C2022-12-31%2C2021-12-31&code=SH688016
     * 
     * @param reportDateType
     * @param reportType
     * @param code
     * @param url
     * @param list
     * @param dates
     */
    private void getZcfzUrl(DcCompanyType companyType, ReportDateType reportDateType, ReportType reportType, String code, String url,
                            List<BalanceSheetDetailDTO> list, List<String> dates) {
        String requestUrl = String.format(url, companyType.getVal(), reportDateType.getVal(), reportType.getVal(),
                                          StringUtils.join(dates, "%2C"), code);
        List<BalanceSheetDetailDTO> balanceSheetDetails = getRequest(requestUrl, BalanceSheetDetailDTO.class);
        if (CollectionUtils.isEmpty(balanceSheetDetails)) {
            return;
        }
        list.addAll(balanceSheetDetails);
    }

    /**
     * 资产负债表
     *
     * @return 资产负债表
     */
    List<BalanceSheetReportDTO> findZcfzReport(DateDTO dateVO, ReportDateType reportDateType, ReportType reportType,
                                               String code) {
        // 资产负债
        String url = F10_BASE_URL + "zcfzbAjaxNew?companyType=%s&reportDateType=%s&reportType=%s&dates=%s&code=%s";
        DcCompanyType companyType = resolveCompanyType(reportDateType, code);
        List<BalanceSheetReportDTO> list = new ArrayList<>();
        List<String> dates = new ArrayList<>();
        for (int i = 0; i < dateVO.getData().size(); i++) {
            DateDataDTO date = dateVO.getData().get(i);
            String lastDate = DateUtil.formatTime(date.getReportDate(), "yyyy-MM-dd");
            dates.add(lastDate);
            if (dates.size() == 5) {
                getZcfzReportUrl(companyType, reportDateType, reportType, code, url, list, dates);
                dates.clear();
                continue;
            }
            if ((i + 1) == dateVO.getData().size()) {
                getZcfzReportUrl(companyType, reportDateType, reportType, code, url, list, dates);
            }
        }

        return list;
    }

    private void getZcfzReportUrl(DcCompanyType companyType, ReportDateType reportDateType, ReportType reportType, String code, String url,
                                  List<BalanceSheetReportDTO> list, List<String> dates) {
        String requestUrl = String.format(url, companyType.getVal(), reportDateType.getVal(), reportType.getVal(),
                                          StringUtils.join(dates, "%2C"), code);
        List<BalanceSheetReportDTO> balanceSheetReports = getRequest(requestUrl, BalanceSheetReportDTO.class);
        if (CollectionUtils.isEmpty(balanceSheetReports)) {
            return;
        }
        list.addAll(balanceSheetReports);
    }

    /**
     * 请求
     *
     * @param url 地址
     * @return result
     */
    private <T> List<T> getRequest(String url, Class<T> clazz) {
        String strJson;
        try {
            strJson = HttpClientUtils.get(url);
        } catch (Exception e) {
            log.error("get request occurred Exception.url:{}", url, e);
            throw e;
        }
        ResultDTO resultVO;
        try {
            resultVO = JSON.parseObject(strJson, ResultDTO.class);
        } catch (Exception e) {
            log.error("get result occurred Exception.json:{},url:{}", strJson, url, e);
            throw new RuntimeException("parse json error", e);
        }
        if (resultVO.getStatus() != null && resultVO.getStatus() == -1) {
            log.warn("request.status:{},message:{},url:{}", resultVO.getStatus(), resultVO.getMessage(), url);
            throw new RuntimeException(resultVO.getMessage());
        }
        return JSON.parseArray(resultVO.getData(), clazz);
    }

    private String subDates(String dates) {
        return dates.substring(0, dates.lastIndexOf("%2C"));
    }

    private void checkResponse(DongcaiResponseDTO response, String code) {
        if (response.getStatus() == null) {
            return;
        }
        if (response.getStatus() == -1) {
            log.warn("request.stockCode:{},status:{},message:{}", code, response.getStatus(), response.getMessage());
            throw new RuntimeException("stockCode:" + code + "->" + response.getMessage());
        }
    }
}
