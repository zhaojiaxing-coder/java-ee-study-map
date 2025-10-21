package com.aura.springbook.common.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 管理员权限检查注解
 * <p>
 * 用于标记需要管理员权限才能访问的接口或类
 * <p>
 * 使用方式：
 * 1. 标记在类上：该类下的所有接口都需要管理员权限
 * 2. 标记在方法上：仅该方法需要管理员权限
 * <p>
 * 权限检查由AdminPermissionInterceptor拦截器处理
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface AdminRequired {

}