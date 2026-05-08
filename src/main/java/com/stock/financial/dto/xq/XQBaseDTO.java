package com.stock.financial.dto.xq;

import com.stock.financial.dto.BaseDTO;

/**
 * @ClassName: XQBaseDTO
 * @description: TODO
 * @author: gary
 * @date: Created in 2026/3/31
 * @Version: 1.0
 **/
public class XQBaseDTO extends BaseDTO {

    private Long reportDate;

    public Long getReportDate() {
        return reportDate;
    }

    public BaseDTO setReportDate(Long reportDate) {
        this.reportDate = reportDate;
        return this;
    }
}
