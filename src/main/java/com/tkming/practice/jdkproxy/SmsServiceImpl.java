package com.tkming.practice.jdkproxy;

/**
 * @author 赵明
 * @version 1.0
 * @date 2025/10/24 13:51
 */
public class SmsServiceImpl implements SmsService {
    @Override
    public void send(String message) {
        System.out.println("发送短信: " + message);
    }
}
