package com.tkming.practice.cglibproxy;

import net.sf.cglib.proxy.MethodInterceptor;
import net.sf.cglib.proxy.MethodProxy;

import java.lang.reflect.Method;

/**
 * @author 赵明
 * @version 1.0
 * @date 2025/10/24 14:56
 */
public class SecurityProxy implements MethodInterceptor {
    @Override
    public Object intercept(Object o, Method method, Object[] args, MethodProxy methodProxy) throws Throwable {
        System.out.println("身份校验开始，" + method.getName() + " 被调用");
        Object object = methodProxy.invokeSuper(o, args);
        System.out.println("身份校验结束，" + method.getName() + " 被调用");
        return object;
    }
}
