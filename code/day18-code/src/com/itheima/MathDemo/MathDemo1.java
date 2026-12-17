package com.itheima.MathDemo;
/*
 * Math 类常用方法：
 *
 * public static int abs(int a)
 *      获取参数绝对值
 *
 * public static double ceil(double a)
 *      向上取整
 *
 * public static double floor(double a)
 *      向下取整
 *
 * public static int round(float a)
 *      四舍五入
 *
 * public static int max(int a, int b)
 *      获取两个 int 值中的较大值
 *
 * public static double pow(double a, double b)
 *      返回 a 的 b 次幂的值
 *
 * public static double random()
 *      返回 double 类型的随机值，范围 [0.0, 1.0)
 */

public class MathDemo1 {
    public static void main(String[] args) {
        // 获取参数绝对值
        System.out.println(Math.abs(-10));
        System.out.println(Math.abs(10));
        System.out.println(Math.abs(-10.5));
        System.out.println(Math.abs(10.5));
        //不过这里的传入的参数，无论是什么类型，都是有范围的
        //以int为例，int的范围是 -2147483648 ~ 2147483647；超出这个范围，会报错
        //除了这个之外，负数-2147483648没有对应的正数，还是会输出-2147483648，这时没有错误提示
        System.out.println(Math.abs(-2147483648));
        System.out.println(Math.abs(-2147483640L));

        System.out.println(Math.ceil(10.1));//11.0
        System.out.println(Math.ceil(10.9));//11.0
        System.out.println(Math.ceil(-10.1));//-10.0
        System.out.println(Math.ceil(-10.9));//-10.0

        System.out.println(Math.floor(10.1));//10.0
        System.out.println(Math.floor(10.9));//10.0
        System.out.println(Math.floor(-10.1));//-11.0
        System.out.println(Math.floor(-10.9));//-11.0


        System.out.println("-----四舍五入-----");
        System.out.println(Math.round(10.6));//11
        System.out.println(Math.round(10.5));//10
        System.out.println(Math.round(10.4));//10
        System.out.println(Math.round(-10.6));//-11
        System.out.println(Math.round(-10.5));//-10
        System.out.println(Math.round(-10.4));//-10

        System.out.println("-----求最大值-----");
        System.out.println(Math.max(10, 20));//20
        System.out.println(Math.max(10.5, 20.5));//20.5
        System.out.println(Math.max(10, 20.5));//20.5

        System.out.println("-----求最小值-----");
        System.out.println(Math.min(10, 20));//10
        System.out.println(Math.min(10.5, 20.5));//10.5
        System.out.println(Math.min(10, 20.5));//10

        System.out.println("-----求幂-----");
        System.out.println(Math.pow(2, 3)); // 8.0
        System.out.println(Math.pow(16, 0.5)); // 4.0
        System.out.println(Math.pow(2, -1)); // 0.5
        System.out.println(Math.pow(2, -2)); // 0.25

        System.out.println("-----求平方根-----");
        System.out.println(Math.sqrt(16));//4.0
        System.out.println("-----求立方根-----");
        System.out.println(Math.cbrt(64)); // 4.0

        System.out.println("-----求随机数-----");
        for (int i = 0; i < 10; i++) {
            System.out.println(Math.random());
        }


    }
}
