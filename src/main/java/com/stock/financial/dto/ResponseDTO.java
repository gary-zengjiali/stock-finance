package com.stock.financial.dto;

import java.util.ArrayList;
import java.util.List;

import com.stock.financial.model.news.Title;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseDTO<T> {

    private T           data;

    private List<Title> titles;

    public ResponseDTO(T data){
        this.data = data;
    }

    public ResponseDTO(){
        titles = new ArrayList<>();
    }
}
