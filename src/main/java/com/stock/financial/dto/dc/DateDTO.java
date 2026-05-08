package com.stock.financial.dto.dc;

import java.util.List;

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
public class DateDTO {

    private Integer        count;

    private List<DateDataDTO> data;

}
