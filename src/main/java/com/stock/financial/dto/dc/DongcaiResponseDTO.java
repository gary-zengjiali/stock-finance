package com.stock.financial.dto.dc;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

/**
 * @description: todo
 * @author: gary
 * @date: Created in 7/16/21
 * @version: 1.0.0
 */
@Getter
@Setter
public class DongcaiResponseDTO<T> implements Serializable {

    private Integer status;

    private String  message;

    private Integer pages;

    private T       data;
}
