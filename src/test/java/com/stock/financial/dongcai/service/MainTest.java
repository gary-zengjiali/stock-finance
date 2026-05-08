package com.stock.financial.dongcai.service;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;

/**
 * @ClassName: MainTest
 * @description: TODO
 * @author: gary
 * @date: Created in 20:55 2021-01-17
 * @Version: 1.0
 **/
public class MainTest {

    public static void main(String[] args) throws InvocationTargetException, IllegalAccessException {

    }

    private static void processCollection() {

    }

    private static Object getCollectionFirstNotNullElement(Object collectionObj) {
        if (collectionObj == null) {
            return null;
        }
        Class collectionClass = collectionObj.getClass();
        Object firstElement = null; // 集合中第一个元素
        if (collectionClass.isArray()) {
            int len = Array.getLength(collectionObj);
            for (int j = 0; j < len && firstElement == null; j++) {// first not
                // null
                firstElement = Array.get(collectionObj, j);
            }
        } else {
            Iterator iterator = ((Collection) collectionObj).iterator();
            while (iterator.hasNext() && firstElement == null) {// first not
                // null
                firstElement = iterator.next();
            }
        }
        return firstElement;
    }

    /**
     * 字段描述静态类：FieldDesc
     */
    private static class FieldDesc {

        // 是否为集合
        private Integer firstPageSize = null;
        // 第一页分页大小
        private boolean isCollection  = false;
        // 分页大小
        private Method  readMethod;
        // property 对应getter方法
        private Integer otherPageSize = null;

        public FieldDesc(){
            super();
        }

        public FieldDesc(boolean isCollection, Integer otherPageSize, Method readMethod){
            this.isCollection = isCollection;
            this.otherPageSize = otherPageSize;
            this.readMethod = readMethod;
        }

        public boolean isCollection() {
            return isCollection;
        }

        public void setCollection(boolean isCollection) {
            this.isCollection = isCollection;
        }

        public Integer getFirstPageSize() {
            return firstPageSize;
        }

        public void setFirstPageSize(Integer firstPageSize) {
            this.firstPageSize = firstPageSize;
        }

        public Integer getOtherPageSize() {
            return otherPageSize;
        }

        public void setOtherPageSize(Integer otherPageSize) {
            this.otherPageSize = otherPageSize;
        }

        public Method getReadMethod() {
            return readMethod;
        }

        public void setReadMethod(Method readMethod) {
            this.readMethod = readMethod;
        }

    }
}
