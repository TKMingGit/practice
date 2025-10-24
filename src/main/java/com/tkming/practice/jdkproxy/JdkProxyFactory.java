package com.tkming.practice.jdkproxy;

import java.lang.reflect.Proxy;

/**
 * @author 赵明
 * @version 1.0
 * @date 2025/10/24 13:53
 */
public class JdkProxyFactory {
    public static Object createProxy(Object target) {
        return Proxy.newProxyInstance(target.getClass().getClassLoader(), target.getClass().getInterfaces(), new LogProxy(target));
    }
}
