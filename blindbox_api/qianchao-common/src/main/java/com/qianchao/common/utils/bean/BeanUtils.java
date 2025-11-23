package com.qianchao.common.utils.bean;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.lang.Nullable;
import org.springframework.util.Assert;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Bean 工具类
 * 
 * @author jyc
 */
public class BeanUtils extends org.springframework.beans.BeanUtils {
    /** Bean方法名中属性名开始的下标 */
    private static final int BEAN_METHOD_PROP_INDEX = 3;

    /** * 匹配getter方法的正则表达式 */
    private static final Pattern GET_PATTERN = Pattern.compile("get(\\p{javaUpperCase}\\w*)");

    /** * 匹配setter方法的正则表达式 */
    private static final Pattern SET_PATTERN = Pattern.compile("set(\\p{javaUpperCase}\\w*)");

    /**
     * Bean属性复制工具方法。
     * 
     * @param dest 目标对象
     * @param src 源对象
     */
    public static void copyBeanProp(Object dest, Object src) {
        try {
            copyProperties(src, dest);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 获取对象的setter方法。
     * 
     * @param obj 对象
     * @return 对象的setter方法列表
     */
    public static List<Method> getSetterMethods(Object obj) {
        // setter方法列表
        List<Method> setterMethods = new ArrayList<Method>();

        // 获取所有方法
        Method[] methods = obj.getClass().getMethods();

        // 查找setter方法

        for (Method method : methods) {
            Matcher m = SET_PATTERN.matcher(method.getName());
            if (m.matches() && (method.getParameterTypes().length == 1)) {
                setterMethods.add(method);
            }
        }
        // 返回setter方法列表
        return setterMethods;
    }

    /**
     * 获取对象的getter方法。
     * 
     * @param obj 对象
     * @return 对象的getter方法列表
     */

    public static List<Method> getGetterMethods(Object obj) {
        // getter方法列表
        List<Method> getterMethods = new ArrayList<Method>();
        // 获取所有方法
        Method[] methods = obj.getClass().getMethods();
        // 查找getter方法
        for (Method method : methods) {
            Matcher m = GET_PATTERN.matcher(method.getName());
            if (m.matches() && (method.getParameterTypes().length == 0)) {
                getterMethods.add(method);
            }
        }
        // 返回getter方法列表
        return getterMethods;
    }

    /**
     * 检查Bean方法名中的属性名是否相等。<br>
     * 如getName()和setName()属性名一样，getName()和setAge()属性名不一样。
     * 
     * @param m1 方法名1
     * @param m2 方法名2
     * @return 属性名一样返回true，否则返回false
     */

    public static boolean isMethodPropEquals(String m1, String m2) {
        return m1.substring(BEAN_METHOD_PROP_INDEX).equals(m2.substring(BEAN_METHOD_PROP_INDEX));
    }

    public static <T, S> T copy(S src, Class<T> clazz) {
        if (src == null || clazz == null) {
            return null;
        }
        T tar = null;
        try {
            tar = clazz.newInstance();
            org.springframework.beans.BeanUtils.copyProperties(src, tar);
        } catch (Exception e) {
            //log
        } finally {
            return tar;
        }
    }

    public static <T, S> List<T> copyList(List<S> list, Class<T> clazz) {
        if (CollectionUtils.isEmpty(list) || clazz == null) {
            return Collections.emptyList();
        }
        return list.stream()
                .map(item -> copy(item, clazz))
                .collect(Collectors.toList());
    }

    public static <T, S> T copy(S src, Class<T> clazz, @Nullable String... copyProperties) {
        Assert.notNull(src, "Src must not be null");
        Assert.notNull(clazz, "TargetClass must not be null");
        T target = null;
        try {
            target = clazz.newInstance();
            copy(src, target, copyProperties);
        } catch (Exception e) {
        }finally {
            return target;
        }
    }


    public static <T, S> T copy(S src, T target, @Nullable String... copyProperties) {
        Assert.notNull(src, "Src must not be null");
        Assert.notNull(target, "target must not be null");

        try {
            Class srcClass = src.getClass();
            Class targetClass = target.getClass();
            for (int i = 0; i < copyProperties.length; i++) {
                String field = StringUtils.capitalize(copyProperties[i]);
                Method getMethod = srcClass.getMethod("get" + field);
                Method setMethod = targetClass.getMethod("set" + field, getMethod.getReturnType());
                if (getMethod != null && setMethod != null) {
                    setMethod.invoke(target, getMethod.invoke(src));
                }
            }
        } catch (Exception e) {
            //反射出错
        } finally {
            return target;
        }
    }
}
