package com.stock.financial.utils;

import java.beans.PropertyDescriptor;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import com.stock.financial.model.OperateProfitReport;

/**
 * Excel 写入工具类
 */
public final class ExcelExportUtils {

    /** LOG */
    private final static Logger                                                LOG                     = LoggerFactory.getLogger(ExcelExportUtils.class);
    /** xls 格式每个sheet的容量 */
    private final static int                                                   XLS_SIZE                = ConstantUtils.getConstantValue(60000);
    /** xlsx 格式每个sheet的容量 */
    private final static int                                                   XLSX_SIZE               = ConstantUtils.getConstantValue(1000000);
    /** 单元格 字体的大小 */
    private final static short                                                 FONT_SIZE               = ConstantUtils.getConstantValue((short) 10);
    /** 模板路径 */
    private final static String                                                TEMPLATE_BASE_PATH      = ConstantUtils.getConstantValue("template/xls/");
    /** 临时文件的前缀 */
    private final static String                                                TEMP_FILE_PREFIX        = ConstantUtils.getConstantValue("stock/finance");
    /** 正则匹配 属性名不要为数字，全为字母 */
    private final static String                                                REGEXP                  = "[$][{][^}][a-zA-Z]+[}]";
    private final static Pattern                                               PATTERN                 = Pattern.compile(REGEXP);
    /** 报表模型Class缓存 */
    private final static ConcurrentMap<Class, Map<String, PropertyDescriptor>> PROPERTY_ACCESSOR_CACHE = new ConcurrentHashMap<>();

    private final static String[]                                              cells                   = { "主营收入(万元)",
                                                                                                           "占年度比重",
                                                                                                           "净利润(万元)",
                                                                                                           "占年度比重" };

    /**
     * 将对象值转换为相应的String
     *
     * @param obj 对象
     * @return 单元格内容文本格式
     */
    private static void setCellContent(Object obj, Cell cell) {
        if (obj instanceof BigDecimal) {
            cell.setCellValue(NumberUtils.amountConversion((BigDecimal) obj));
        } else {// 还有blob的需要处理
            cell.setCellValue((String) obj);
        }
    }

    /**
     * 将一个bean集合写入一个workbook
     *
     * @param workbook excel工作簿
     * @param listMap bean集合
     * @param type class类型
     * @param <T> 泛型
     * @throws InvocationTargetException 反射时抛的异常
     * @throws IllegalAccessException 反射时抛的异常
     */
    public static <T> void write(Workbook workbook, Map<Integer, List<OperateProfitReport>> listMap,
                                 final Class<T> type) throws InvocationTargetException, IllegalAccessException {
        if (CollectionUtils.isEmpty(listMap)) {
            return;
        }
        Sheet sheet = workbook.getSheetAt(4);

        // 表头占的行数
        final int maxRowNum;
        // 表头开始列
        final int minColNum;

        String[] fields;
        if (sheet == null) {
            throw new IllegalArgumentException("模板有误！");
        } else {
            // 模板最后一行
            maxRowNum = sheet.getLastRowNum();
            // 取最后一行
            Row row = sheet.getRow(maxRowNum);
            // 从Excel中读取最后一行，解析出bean的属性名
            fields = getBeanPropertyNames(row);
            // 内容开始列
            minColNum = row.getFirstCellNum();
            if (LOG.isDebugEnabled()) {
                LOG.debug("last rowNum == " + maxRowNum + " first column no. == " + minColNum);
            }
        }

        // 当前报表的Class有没有被缓存
        Map<String, PropertyDescriptor> propertyDescriptors = PROPERTY_ACCESSOR_CACHE.get(type);
        if (propertyDescriptors == null) {
            propertyDescriptors = new HashMap<>();
            PropertyDescriptor[] descriptors = PropertyUtils.getPropertyDescriptors(type);
            for (PropertyDescriptor descriptor : descriptors) {
                propertyDescriptors.put(descriptor.getName(), descriptor);
            }
            PROPERTY_ACCESSOR_CACHE.put(type, propertyDescriptors);
        }

        int rowNum = 0;
        for (Map.Entry<Integer, List<OperateProfitReport>> m : listMap.entrySet()) {
            createHeadline(sheet, rowNum, m.getKey());
            rowNum = rowNum + 1;
            List<OperateProfitReport> list = m.getValue();
            // 遍历List集合
            for (OperateProfitReport bean : list) {
                Row row = sheet.createRow(rowNum);
                // 按每个ResultVO属性顺序往excel单元格进行填充
                for (int j = 0; j < fields.length; j++) {
                    String fieldName = fields[j];
                    PropertyDescriptor descriptor = propertyDescriptors.get(fieldName);
                    // 属性配置时给的默认值
                    Object fieldValue = "error";
                    if (descriptor != null) {
                        fieldValue = descriptor.getReadMethod().invoke(bean);
                    }
                    Cell cell = row.createCell(minColNum + j);
                    // 将bean属性内容转换成相应的String类型
                    setCellContent(fieldValue, cell);
                }
                rowNum++;
            }
            rowNum++;

        }
    }

    /**
     * 创建标题
     * 
     * @param sheet 工作博
     * @param rowNum 行号
     * @param key 年份
     */
    private static void createHeadline(Sheet sheet, int rowNum, Integer key) {
        Row row = sheet.createRow(rowNum);
        Cell cell = row.createCell(0);
        cell.setCellValue(key + "年度");
        for (int i = 0; i < cells.length; i++) {
            cell = row.createCell(i + 1);
            cell.setCellValue(cells[i]);
        }
    }

    /**
     * 创建第一行
     * 
     * @param sheet 工作博
     * @param key key值
     */
    private static void setHeadRow(Sheet sheet, Integer key) {
        Row row = sheet.getRow(0);
        Cell cell = row.getCell(0);
        cell.setCellValue(key);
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
        // cellStyle.setFillForegroundColor(IndexedColors.AQUA.index);
        cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        // cellStyle.setBorderBottom(BorderStyle.THIN);
        // cellStyle.setBorderLeft(BorderStyle.THIN);
        // cellStyle.setBorderRight(BorderStyle.THIN);
        // cellStyle.setBorderTop(BorderStyle.THIN);
        cellStyle.setAlignment(HorizontalAlignment.CENTER);

        // 设置字体
        Font font = wk.createFont();
        font.setColor(IndexedColors.BLUE_GREY.index);
        font.setFontHeightInPoints(FONT_SIZE);
        // 把字体应用到当前的样式
        cellStyle.setFont(font);
        // 生成并设置另一个样式
        return cellStyle;
    }

    /**
     * 根据已有的Excel模板，往里面填充内容
     *
     * @param list 待写入的集合
     * @param clazz VO类型
     * @param template 模板文件名
     * @param <T> class
     * @exception Exception 抛出异常
     * @return File 临时文件
     */
    public static <T> File generateExcel(List<T> list, final Class<T> clazz, String template) throws Exception {
        int rowCount = list.size();

        if (rowCount == 0) {
            throw new IllegalArgumentException("记录数为空");
        }
        // 文件名为空的话，抛出异常，不往下执行
        if (StringUtils.isBlank(template)) {
            throw new IllegalArgumentException("前端传入文件为空");
        }
        if (clazz == null) {
            throw new IllegalArgumentException("VO类型不能为空");
        }
        // 文件后缀
        String suffix = template.substring(template.lastIndexOf(".") + 1).toUpperCase();
        // 模板输入流
        InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(TEMPLATE_BASE_PATH
                                                                                            + template);
        if (is == null) {
            throw new IllegalArgumentException("模板输入流为空");
        }
        // 利用模板创建excel工作簿
        Workbook workbook = WorkbookFactory.create(is);

        final int sheetSize = "XLS".equals(suffix) ? XLS_SIZE : XLSX_SIZE;
        if (rowCount > sheetSize) {
            throw new IllegalArgumentException("数据量超过上限，不能生成XLS。");
        }

        write(workbook, null, clazz);

        // 临时文件 report
        File output = File.createTempFile(TEMP_FILE_PREFIX, template);
        try (FileOutputStream out = new FileOutputStream(output)) {
            workbook.write(out);
        }

        if (LOG.isDebugEnabled()) {
            LOG.debug("导出完毕！");
        }

        return output;
    }

    /**
     * @param row excel属性配置行
     * @return bean的属性集合
     */
    private static String[] getBeanPropertyNames(Row row) {
        String[] propertyNames = new String[row.getLastCellNum()];
        // 遍历表头bean属性的正则表达式列
        for (int i = 0; i < row.getLastCellNum(); i++) {
            Cell cell = row.getCell(i);
            if (cell == null) {
                continue;
            }
            Matcher matcher = PATTERN.matcher(cell.getStringCellValue());
            if (matcher.find()) {
                // 取第一个匹配组
                String cellProperty = matcher.group();
                propertyNames[i] = matcher.group().substring(2, cellProperty.length() - 1);
            } else {
                propertyNames[i] = null;
            }
        }
        return propertyNames;
    }

}
