package com.stock.financial.model.news;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Title {

    private String name;

    public Title(String name){
        this.name = name;
    }
}
