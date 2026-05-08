package com.stock.financial.dto.dc;

import com.stock.financial.model.enums.PluginType;
import com.stock.financial.model.enums.QuarterType;

import lombok.Getter;
import lombok.Setter;

/**
 * @ClassName: StockQuery
 * @description: TODO
 * @author: gary
 * @date: Created in 13:28 2021-01-25
 * @Version: 1.0
 **/
@Getter
@Setter
public class StockQuery {

    private String      code;

    private String      name;

    private QuarterType quarterType;

    private PluginType  pluginType;

    public StockQuery(String code, String name){
        this.code = code;
        this.name = name;
    }

    public StockQuery(String code, String name, QuarterType quarterType){
        this.code = code;
        this.name = name;
        this.quarterType = quarterType;
    }

    public StockQuery(String code, String name, QuarterType quarterType, PluginType pluginType){
        this.code = code;
        this.name = name;
        this.quarterType = quarterType;
        this.pluginType = pluginType;
    }

    @Override
    public String toString() {
        return "StockQuery{" + "code='" + code + '\'' + ", name='" + name + '\'' + ", quarterType=" + quarterType + '}';
    }
}
