package com.stock.financial.dto.futu;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DataDTO<T> {

    private boolean    hasMore;

    private ListDTO<T> list;

    @Override
    public String toString() {
        return "DataDTO{" +
               "hasMore=" + hasMore +
               ", list=" + list +
               '}';
    }

}
