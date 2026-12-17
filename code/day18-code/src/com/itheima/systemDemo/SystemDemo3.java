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

public class SystemDemo3 {
    public static void main(String[] args) {
        int[] src = {1, 2, 3, 4, 5};
        int[] dest = new int[5];

        System.arraycopy(src, 0, dest, 1, 3);
        System.out.println(dest[0] + " " + dest[1] + " " + dest[2] + " " + dest[3] + " " + dest[4]);
        //0 1 2 3 0
    }
}
