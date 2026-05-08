package com.stock.financial.dto.dc;

import java.time.LocalDateTime;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Getter;
import lombok.Setter;

/**
 * @description: TODO
 * @author: gary
 * @date: Created in 11:58 AM 6/2/21
 * @Version: 1.0
 **/
@Getter
@Setter
public class DateDataDTO {

    /** 代码 */
    @JSONField(name = "SECURITY_CODE")
    private String        securityCode;

    /** 报告期 */
    @JSONField(name = "REPORT_DATE")
    private LocalDateTime reportDate;

    /** 报告类型 */
    @JSONField(name = "REPORT_TYPE")
    private String        reportType;

    /** 报告期名称 */
    @JSONField(name = "REPORT_DATE_NAME")
    private String        reportDateName;

}
