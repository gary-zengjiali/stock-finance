package com.stock.financial.controller;

import lombok.Getter;
import lombok.Setter;

/**
 * @ClassName: TestDTO
 * @description: TODO
 * @author: gary
 * @date: Created in 2024/5/10
 * @Version: 1.0
 **/
@Getter
@Setter
public class TestDTO {

    private String name;

    @Override
    public String toString() {
        return "TestDTO{" +
                "name=\"" + name + '"' +
                '}';
    }
}
