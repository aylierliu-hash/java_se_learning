package com.itheima.innerClassDemo.innerClassDemo4;

public class Outer {

    int a = 10;
    static int b = 20;

    public static void outerStaticMethid(){
        System.out.println("Outer staticMethod");
    }

    public void outerNonStaticMethod(){
        System.out.println("Outer nonStaticMethod");
    }

    static class Inner {
        public void nonStaticShow() {
            System.out.println("Inner nonStaticShow");
//            System.out.println(a);
            Outer outer = new Outer();
            System.out.println(outer.a);

            outerStaticMethid();
//            outerNonStaticMethod();
            outer.outerNonStaticMethod();

            System.out.println(b);
        }

        public static void staticShow() {
            System.out.println("Inner staticShow");
//            System.out.println(a);
            System.out.println(b);
        }
    }
}
