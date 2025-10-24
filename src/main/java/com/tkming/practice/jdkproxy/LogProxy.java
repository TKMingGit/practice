package com.tkming.practice.jdkproxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/**
 * @author 赵明
 * @version 1.0
 * @date 2025/10/24 13:51
 */
public class LogProxy implements InvocationHandler {
    private final Object target;
    public LogProxy(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        System.out.println("日志开始," + method.getName() + " 被调用");
        Object invoke = method.invoke(target, args);
        System.out.println("日志结束," + method.getName() + " 调用结束");
        return invoke;
    }
}
