package com.stock.financial.dto.futu;

import java.util.Arrays;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ListDTO<T> {

    private String[] keys;

    private T        values;

    private String[] title;

    @Override
    public String toString() {
        return "ListDTO{" +
               "keys=" + Arrays.toString(keys) +
               ", values=" + values +
               '}';
    }
}
