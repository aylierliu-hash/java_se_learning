package com.itheima.innerClassDemo.innerClassDemo4;

public class Outer {

    int a = 10;
    static int b = 20;

    static class Inner {
        public void show() {
            System.out.println("Inner show");
//            System.out.println(a);
            System.out.println(b);
        }

        public static void staticShow() {
            System.out.println("Inner staticShow");
//            System.out.println(a);
            System.out.println(b);
        }
    }
}
