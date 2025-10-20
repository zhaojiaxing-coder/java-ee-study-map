package com.aura.springbook.common.util;

import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Bean工具类
 */
public class BeanUtil {
    
    /**
     * 复制对象属性
     * @param source 源对象
     * @param targetClass 目标类
     * @param <T> 目标类型
     * @return 目标对象
     */
    public static <T> T copyProperties(Object source, Class<T> targetClass) {
        try {
            T target = targetClass.getDeclaredConstructor().newInstance();
            BeanUtils.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            throw new RuntimeException("Failed to copy properties", e);
        }
    }
    
    /**
     * 复制对象列表属性
     * @param sourceList 源对象列表
     * @param targetClass 目标类
     * @param <T> 目标类型
     * @return 目标对象列表
     */
    public static <T> List<T> copyPropertiesList(List<?> sourceList, Class<T> targetClass) {
        return sourceList.stream()
                .map(source -> copyProperties(source, targetClass))
                .collect(Collectors.toList());
    }
}