package com.tkming.practice.jdkproxy;

/**
 * @author 赵明
 * @version 1.0
 * @date 2025/10/24 13:58
 */
public class JdkProxyTest {
    public static void main(String[] args) {
        SmsService smsService = (SmsService) JdkProxyFactory.createProxy(new SmsServiceImpl());
        smsService.send("Hello, Jdk Proxy!");
    }
}
