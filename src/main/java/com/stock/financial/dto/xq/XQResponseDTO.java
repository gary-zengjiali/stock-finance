package com.stock.financial.dto.xq;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Getter;

@Getter
public class XQResponseDTO<T> {

    @JSONField(name = "error_code")
    private int          code;

    @JSONField(name = "error_description")
    private String       message;

    private XQDataDTO<T> data = new XQDataDTO<>();

    public int getCode() {
        return code;
    }

    public XQResponseDTO<T> setCode(int code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public XQResponseDTO<T> setMessage(String message) {
        this.message = message;
        return this;
    }

    public XQDataDTO<T> getData() {
        return data;
    }

    public XQResponseDTO<T> setData(XQDataDTO<T> data) {
        this.data = data;
        return this;
    }

    @Override
    public String toString() {
        return "XQResponseDTO{" + "code=" + code + ", message='" + message + '\'' + ", data=" + data + '}';
    }
}
