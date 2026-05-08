package com.stock.financial.utils;

import java.beans.PropertyDescriptor;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.*;
import org.joda.time.LocalDate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;

import com.stock.financial.model.FinanceAnalysis;
import com.stock.financial.model.OperateProfitReport;

/**
 * Excel 写入工具类
 * 
 * @author gary
 */
public final class FinancialAnalysisExcelUtils {

    private static Logger         log                = LoggerFactory.getLogger(FinancialAnalysisExcelUtils.class);

    /** 模板路径 */
    private final static String   TEMPLATE_BASE_PATH = ConstantUtils.getConstantValue("template/xls/");
    /** 临时文件的前缀 */
    private final static String   TEMP_FILE_PREFIX   = ConstantUtils.getConstantValue("stock/finance");
    /** 正则匹配 属性名不要为数字，全为字母 */
    private final static String   REGEXP             = "[$][{][^}]*[}]";
    private final static Pattern  PATTERN            = Pattern.compile(REGEXP);

    private final static String[] percentFieldNames  = { "getTOTALOPERATEREVETZ", "getPARENTNETPROFITTZ",
                                                         "getKCFJCXSYJLRTZ", "getZCFZL" };

    /**
     * 根据已有的Excel模板，往里面填充内容
     *
     * @param vo 数据对象
     * @param template 模板文件名
     * @param <T> class
     * @exception Exception 抛出异常
     * @return File 临时文件
     */
    public static <T> File generateExcel(FinanceAnalysis vo, String template) throws Exception {
        // 文件名为空的话，抛出异常，不往下执行
        if (StringUtils.isBlank(template)) {
            throw new IllegalArgumentException("模板为空");
        }
        if (vo == null) {
            throw new IllegalArgumentException("数据对象为空");
        }
        // 模板输入流
        InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(TEMPLATE_BASE_PATH
                                                                                            + template);
        if (is == null) {
            throw new IllegalArgumentException("模板输入流为空");
        }
        Workbook workbook = WorkbookFactory.create(is);
        // 利用模板创建excel工作簿
        write(workbook, vo);

        // 临时文件 report
        File output = File.createTempFile(TEMP_FILE_PREFIX, template);
        try (FileOutputStream out = new FileOutputStream(output)) {
            workbook.write(out);
        }
        return output;
    }

    /**
     * 写入sheet
     * 
     * @param workbook 工作博
     * @param vo 数据
     * @param <T> 泛型
     * @throws InvocationTargetException 异常
     * @throws IllegalAccessException 异常
     */
    private static <T> void write(Workbook workbook, FinanceAnalysis vo) throws InvocationTargetException,
                                                                         IllegalAccessException {
        CellStyle cellStyle = createCellStyle(workbook);
        // 报告期
        write(workbook.getSheetAt(0), cellStyle, vo, false);
        // 按年度
        write(workbook.getSheetAt(1), cellStyle, vo, false);
        // 按年度同比
        write(workbook.getSheetAt(2), cellStyle, vo, true);
        // 环比分析
        ExcelExportUtils.write(workbook, vo.getQuarterlyMap(), OperateProfitReport.class);
    }

    /**
     * 写入sheet
     * 
     * @param sheet 工作博
     * @param cellStyle 样式
     * @param t 数据
     * @param <T> 泛型
     * @throws InvocationTargetException 异常
     * @throws IllegalAccessException 异常
     */
    private static <T> void write(Sheet sheet, CellStyle cellStyle, T t,
                                  boolean percent) throws InvocationTargetException, IllegalAccessException {
        Map<String, Cell> propertyNameCellListMap = getPropertyNameCellListMap(sheet);
        Set<Map.Entry<String, Cell>> propertyNameCellListEntries = propertyNameCellListMap.entrySet();
        for (Map.Entry<String, Cell> entry : propertyNameCellListEntries) {
            String propertyName = entry.getKey();
            Cell cell = entry.getValue();
            FieldDesc[] fields = getFields(t, propertyName);
            Object retValue = t;
            for (int i = 0; i < fields.length; i++) {
                if (fields[i] == null) {
                    retValue = null;
                    break;
                }
                if (fields[i].isCollection()) {
                    Collection collectionVal;
                    if (fields[i].getReadMethod() == null) {
                        collectionVal = (Collection) retValue;
                    } else {
                        collectionVal = (Collection) fields[i].getReadMethod().invoke(retValue);
                    }
                    if (collectionVal == null || collectionVal.size() == 0) {
                        retValue = null;
                    } else {
                        processCollection(sheet, cell, cellStyle, collectionVal, fields, i, percent);
                    }
                    break;
                } else {
                    retValue = fields[i].getReadMethod().invoke(retValue);
                    if (retValue == null) {
                        break;
                    }
                }
            }
            setCellValue(cell, retValue, percent);
        }
    }

    /**
     * 处理excel sheet
     * 
     * @param sheet 工作簿
     * @param propertyNameCell 列属性
     * @param cellStyle 列样式
     * @param collectionVal 集合对象
     * @param fields 字段
     * @param startIndex 开始索引
     * @param percent 是否是百分比显示（true-百分比，false-不是百分比）
     */
    private static void processCollection(Sheet sheet, Cell propertyNameCell, CellStyle cellStyle,
                                          Collection collectionVal, FieldDesc[] fields, int startIndex,
                                          boolean percent) {
        int currentRowIndex = propertyNameCell.getRowIndex();
        int currentColIndex = propertyNameCell.getColumnIndex();
        for (Object item : collectionVal) {
            sheet.setColumnWidth(currentColIndex, 4050);
            Row row = sheet.getRow(currentRowIndex);
            if (row == null) {
                row = sheet.createRow(currentRowIndex);
                row.setHeight(propertyNameCell.getRow().getHeight());
            }
            Cell insertCell = row.getCell(currentColIndex);
            if (insertCell == null) {
                insertCell = row.createCell(currentColIndex);
                insertCell.setCellStyle(propertyNameCell.getCellStyle());
            }
            insertCell.setCellStyle(cellStyle);
            Object cellVal = item;
            if (item != null) {
                for (int j = startIndex + 1; j < fields.length; j++) {
                    if (cellVal == null) {
                        break;
                    }
                    try {
                        // 是否有字段需要按百分比输出
                        percent = Arrays.asList(percentFieldNames).contains(fields[j].getReadMethod().getName());
                        cellVal = fields[j].getReadMethod().invoke(cellVal);
                    } catch (Exception e) {
                        log.error("field invoke occurred Exception.field:{}", fields[j], e);
                    }
                }
            }

            setCellValue(insertCell, cellVal, percent);
            currentColIndex++;
        }
    }

    /**
     * 是否是百分比显示
     * 
     * @param cell 列
     * @param val 值
     * @param percent true-百分比，false-不是百分比
     */
    private static void setCellValue(Cell cell, Object val, boolean percent) {
        if (val != null) {
            Class valClz = val.getClass();
            if (valClz == String.class) {
                cell.setCellValue((String) val);
            } else
                if (valClz == Integer.class || valClz == Long.class || valClz == Float.class || valClz == Double.class
                    || valClz == int.class || valClz == long.class || valClz == float.class || valClz == double.class) {
                        cell.setCellValue(Double.valueOf(val.toString()));
                    } else if (valClz == BigDecimal.class) {
                        if (percent) {
                            cell.setCellValue(NumberUtils.formatPercentFromRatio(((BigDecimal) val).divide(new BigDecimal(100), 7,
                                                                                            RoundingMode.HALF_DOWN)));
                            return;
                        }
                        cell.setCellValue(NumberUtils.amountConversion((BigDecimal) val));
                    } else if (valClz == Timestamp.class || valClz == Date.class) {
                        cell.setCellValue(LocalDate.fromDateFields((Date) val).toString("yyyy-MM-dd"));
                    }
        } else {
            cell.setCellValue("");
        }
    }

    /**
     * @param t 对象
     * @return fields
     * @throws IllegalAccessException 异常
     * @throws InvocationTargetException 异常
     */
    private static <T> FieldDesc[] getFields(T t, String propertyName) throws IllegalAccessException,
                                                                       InvocationTargetException {
        if (t == null) {
            return new FieldDesc[0];
        }
        Class objClazz = t.getClass();
        String[] fieldNames = propertyName.split("[.]");
        FieldDesc[] fields = new FieldDesc[fieldNames.length];
        for (int i = 0; i < fieldNames.length; i++) {
            fields[i] = new FieldDesc();
            int leftBracketPos = fieldNames[i].indexOf("[");
            if (leftBracketPos >= 0) {
                fields[i].setCollection();
                fieldNames[i] = fieldNames[i].substring(0, leftBracketPos);
            }
            // 集合为根
            if ("".equals(fieldNames[i])) {
                Object firstElement = getCollectionFirstNotNullElement(t);
                if (firstElement != null) {
                    objClazz = firstElement.getClass();
                } else {
                    break;
                }
            } else {
                PropertyDescriptor descriptor = BeanUtils.getPropertyDescriptor(objClazz, fieldNames[i]);
                if (descriptor == null) {
                    continue;
                }
                fields[i].setReadMethod(descriptor.getReadMethod());
                Class propertyClass = descriptor.getPropertyType();
                // 集合
                if (propertyClass.isArray() || Collection.class.isAssignableFrom(propertyClass)) {
                    Object tmpObj = t;
                    for (int j = 0; j <= i; j++) {
                        tmpObj = fields[j].getReadMethod().invoke(tmpObj, null);
                        if (tmpObj == null) {
                            break;
                        }
                    }
                    Object firstElement = getCollectionFirstNotNullElement(tmpObj);
                    if (firstElement != null) {
                        objClazz = firstElement.getClass();
                    } else {
                        break;
                    }
                } else {
                    objClazz = propertyClass;
                }
            }
        }
        return fields;
    }

    private static Object getCollectionFirstNotNullElement(Object collectionObj) {
        if (collectionObj == null) {
            return null;
        }
        Class collectionClass = collectionObj.getClass();
        // 集合中第一个元素
        Object firstElement = null;
        if (collectionClass.isArray()) {
            int len = Array.getLength(collectionObj);
            // first not
            for (int j = 0; j < len && firstElement == null; j++) {
                // null
                firstElement = Array.get(collectionObj, j);
            }
        } else {
            Iterator iterator = ((Collection) collectionObj).iterator();
            // first not
            while (iterator.hasNext() && firstElement == null) {
                // null
                firstElement = iterator.next();
            }
        }
        return firstElement;
    }

    private static Map<String, Cell> getPropertyNameCellListMap(Sheet sheet) {

        Map<String, Cell> propertyNameCellListMap = new LinkedHashMap<>();
        // 获取最后一行的行数
        int maxRow = sheet.getLastRowNum();
        for (int i = 0; i <= maxRow; i++) {
            // 获取第一行
            Row currentRow = sheet.getRow(i);
            if (currentRow == null) {
                continue;
            }
            // 获取最大的列
            int maxCellNum = currentRow.getLastCellNum();
            // 循环每一列
            for (int colIndex = 0; colIndex < maxCellNum; colIndex++) {
                // 获取当前行的每一列
                Cell cell = currentRow.getCell(colIndex);
                if (cell == null) {
                    continue;
                }
                // 获取每列值
                String cellValue = cell.getStringCellValue();
                Matcher matcher = PATTERN.matcher(cellValue);
                if (matcher.find()) {
                    // 取第一个匹配组
                    String cellProperty = matcher.group();
                    String propertyName = cellProperty.substring(2, cellProperty.length() - 1);

                    propertyNameCellListMap.put(propertyName, cell);
                }
            }
        }
        return propertyNameCellListMap;
    }

    /**
     * 设置excel单元格样式
     * 
     * @param wk excel工作簿
     * @return 单元格样式
     */
    private static CellStyle createCellStyle(Workbook wk) {
        // 单元格样式
        CellStyle cellStyle = wk.createCellStyle();
        cellStyle.setAlignment(HorizontalAlignment.LEFT);
        cellStyle.setDataFormat((short) 10);
        // 生成并设置另一个样式
        return cellStyle;
    }

    /**
     * 字段描述静态类：FieldDesc
     */
    private static class FieldDesc {

        /** property 对应getter方法 */
        private Method          readMethod;
        /** 是否为集合 */
        private boolean         isCollection = false;

        private List<FieldDesc> fields;

        FieldDesc(){
            super();
        }

        public FieldDesc(boolean isCollection, Method readMethod){
            this.isCollection = isCollection;
            this.readMethod = readMethod;
        }

        public List<FieldDesc> getFields() {
            return fields;
        }

        public FieldDesc setFields(List<FieldDesc> fields) {
            this.fields = fields;
            return this;
        }

        boolean isCollection() {
            return isCollection;
        }

        void setCollection() {
            this.isCollection = true;
        }

        Method getReadMethod() {
            return readMethod;
        }

        void setReadMethod(Method readMethod) {
            this.readMethod = readMethod;
        }

    }
}
