package com.tkming.practice.cglibproxy;

/**
 * @author 赵明
 * @version 1.0
 * @date 2025/10/24 15:01
 */
public class CglibProxyTest {
    public static void main(String[] args) {
        SmsService smsService = (SmsService) CglibProxyFactory.getProxy(SmsService.class);
        smsService.send("Hello, Cglib Proxy!");
    }
}
