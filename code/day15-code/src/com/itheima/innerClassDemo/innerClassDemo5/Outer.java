package com.itheima.innerClassDemo.innerClassDemo5;

public class Outer {

    int b = 20;
    public void show() {
        int a = 10;

        class Inner{
            String name;
            public int age;

            public void innerMethod() {
                System.out.println(a);
                System.out.println(b);
                System.out.println("Inner method");
            }

            public static void innerStaticMethod() {
                System.out.println("Inner static method");
            }
        }

        //创建局部内部类的对象
        Inner inner = new Inner();
        System.out.println(inner.name);
        System.out.println();
        inner.innerMethod();
        Inner.innerStaticMethod();
    }
}
