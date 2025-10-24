package com.tkming.practice.jdkproxy;

/**
 * @author 赵明
 * @version 1.0
 * @date 2025/10/24 13:50
 */
public interface SmsService {
    /**
     * 发送短信
     * @param message 短信内容
     */
    void send(String message);
}
