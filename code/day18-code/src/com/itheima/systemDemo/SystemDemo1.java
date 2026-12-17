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

public class SystemDemo1 {
    public static void main(String[] args) {
        System.out.println("开始");
        System.exit(0);
        System.out.println("结束");//不会执行

        long startTime = System.currentTimeMillis();
        System.out.println("开始计时：" + startTime);
    }
}
