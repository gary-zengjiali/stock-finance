package com.stock.financial.mongdb;

import lombok.Getter;
import lombok.Setter;

/**
 * @ClassName: DynamicField
 * @description: TODO
 * @author: gary
 * @date: Created in 2024/6/4
 * @Version: 1.0
 **/
@Getter
@Setter
public class DynamicField<T> {
    private String fieldName;
    private T value;

    public DynamicField(String fieldName, T value) {
        this.fieldName = fieldName;
        this.value = value;
    }
}
