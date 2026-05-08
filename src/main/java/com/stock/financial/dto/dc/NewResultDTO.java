package com.stock.financial.dto.dc;

import lombok.Getter;
import lombok.Setter;

/**
 * @ClassName: NewResultDTO
 * @description: TODO
 * @author: gary
 * @date: Created in 2026/4/1
 * @Version: 1.0
 **/
@Getter
@Setter
public class NewResultDTO {

    private ResultDTO result;

    private String    success;

    private String    message;

    private int       code;
}
