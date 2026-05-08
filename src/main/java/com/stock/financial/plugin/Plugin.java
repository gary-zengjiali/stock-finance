package com.stock.financial.plugin;

import java.util.List;

import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.dto.ResponseDTO;

/**
 * @ClassName: Plugin
 * @description: TODO
 * @author: gary
 * @date: Created in 2024/10/21
 * @Version: 1.0
 **/
public interface Plugin<K> {

    ResponseDTO<List<K>> onSubscribe(StockQuery query);
}
