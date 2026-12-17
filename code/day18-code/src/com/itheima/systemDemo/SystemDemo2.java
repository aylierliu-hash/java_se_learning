package com.itheima.systemDemo;
/**
 * System 类常用方法：
 *
 * public static void exit(int status)
 *      终止当前运行的 Java 虚拟机，0 表示正常退出
 *
 * public static long currentTimeMillis()
 *      获取当前系统时间（毫秒值）
 *
 * public static void arraycopy(Object src, int srcPos, Object dest, int destPos, int length)
 *      数组复制
 */

public class SystemDemo2 {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        for (int i = 1; i < 10000; i++) {
            isPrimeImproved(i);
        }
        System.out.println();
        long endTime = System.currentTimeMillis();
        System.out.println("isPrimeImproved 耗时：" + (endTime - startTime) + "ms");

        long startTime2 = System.currentTimeMillis();
        for (int i = 1; i < 10000; i++) {
            isPrime(i);
        }
        System.out.println();
        long endTime2 = System.currentTimeMillis();
        System.out.println("isPrime 耗时：" + (endTime2 - startTime2) + "ms");

    }
    public static boolean isPrimeImproved(int num) {
        int sqrt = (int) Math.sqrt(num);
        for (int i = 2; i <= sqrt; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        System.out.print(num + " ");
        return true;
    }
    public static boolean isPrime(int num) {
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        System.out.print(num + " ");
        return true;
    }
}
