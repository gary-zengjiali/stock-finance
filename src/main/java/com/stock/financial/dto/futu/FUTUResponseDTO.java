package com.stock.financial.dto.futu;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FUTUResponseDTO<T> {

    @JSONField(name = "error_code")
    private int        code;

    @JSONField(name = "error_description")
    private String     message;

    private DataDTO<T> data;

    @Override
    public String toString() {
        return "FUTUResponseDTO{" +
               "code=" + code +
               ", message='" + message + '\'' +
               ", data=" + data +
               '}';
    }
}
