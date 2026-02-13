package com.tkming.practice;

import java.util.stream.Stream;

/**
 * @author 赵明
 * @version 1.0
 * @date 2026/2/13 8:37
 */
public class AAA {
    public static void main(String[] args) {
        Stream.of("aaa", "bbb", "ccc").forEach(item -> {
            System.out.println(item);
            if ("bbb".equals(item)) {
                // return 不会阻断后续元素的遍历
                return;
            }
            System.out.println(item);
        });

        System.out.println("end");
    }
}
