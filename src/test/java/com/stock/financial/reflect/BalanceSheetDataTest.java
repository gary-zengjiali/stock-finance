package com.stock.financial.reflect;

import com.stock.financial.model.enums.ParameterType;
import com.stock.financial.model.news.BalanceSheetData;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.junit.Test;

import java.lang.reflect.Field;

/**
 * @ClassName: BalanceSheetDataTest
 * @description: TODO
 * @author: gary
 * @date: Created in 2024/10/16
 * @Version: 1.0
 **/
@Slf4j
public class BalanceSheetDataTest {

    @Test
    public void getFieldTest() throws NoSuchFieldException {
        BalanceSheetData t = new BalanceSheetData("1111");
        Field field = t.getClass().getDeclaredField(StringUtils.uncapitalize("cashEquivalents"));
        ParameterType parameterType = ParameterType.getByCode(field.getType().getSimpleName());
        log.info("field:{}，parameterType：{}", field, parameterType);
    }

}
