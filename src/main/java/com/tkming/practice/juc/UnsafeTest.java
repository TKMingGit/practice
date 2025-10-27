package com.tkming.practice.juc;

import sun.misc.Unsafe;

/**
 * @author 赵明
 * @version 1.0
 * @date 2025/10/24 16:47
 */
public class UnsafeTest {
    public static void main(String[] args) {
        Unsafe instance = UnsafeUtil.getInstance();

        int size = 4;
        long addr = instance.allocateMemory(size);
        long addr3 = instance.reallocateMemory(addr, size*2);
        System.out.println("addr: " + addr);
        System.out.println("addr3: " + addr3);

        try {
            instance.setMemory(null, addr, size, (byte) 1);
            for (int i = 0; i < 2; i++) {
               instance.copyMemory(null, addr, null, addr3 + i * size, size);
            }
            System.out.println(instance.getInt(addr));
            System.out.println(instance.getLong(addr3));
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            instance.freeMemory(addr);
            instance.freeMemory(addr3);
        }
    }
}
