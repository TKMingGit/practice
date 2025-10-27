package com.tkming.practice.juc;

import sun.misc.Unsafe;

import java.lang.reflect.Field;

/**
 * @author 赵明
 * @version 1.0
 * @date 2025/10/24 16:32
 */
public class UnsafeUtil {
    private static volatile Unsafe instance = null;

    private UnsafeUtil() {}

    public static Unsafe getInstance() {
        if (instance == null) {
            synchronized (UnsafeUtil.class) {
                if (instance == null) {
                    try {
                        Class<Unsafe> unsafeClass = Unsafe.class;
                        Field theUnsafe = unsafeClass.getDeclaredField("theUnsafe");
                        theUnsafe.setAccessible(true);
                        return (Unsafe) theUnsafe.get(null);
                    } catch (NoSuchFieldException | IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }

        return instance;
    }
}
