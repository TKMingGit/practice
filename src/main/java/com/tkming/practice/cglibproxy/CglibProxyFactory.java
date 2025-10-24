package com.tkming.practice.cglibproxy;

import net.sf.cglib.proxy.Enhancer;

/**
 * @author 赵明
 * @version 1.0
 * @date 2025/10/24 14:58
 */
public class CglibProxyFactory {
    public static Object getProxy(Class<?> clazz) {
        Enhancer enhancer = new Enhancer();
        enhancer.setClassLoader(clazz.getClassLoader());
        enhancer.setSuperclass(clazz);
        enhancer.setCallback(new SecurityProxy());
        return enhancer.create();
    }
}
