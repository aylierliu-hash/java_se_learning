package com.itheima.assignment.assignment05;

public class Test {
    static void main(String[] args) {
        //作为方法参数，传入匿名内部类
        A a = new A();
        a.methodA(new InterA() {
            @Override
            public void showA() {
                System.out.println("方式一");
            }
        });

//        //方法二
//        ImpA impA = new ImpA();
//        //能传入实现类对象
//        a.methodA(impA);


        //关于方法一，补充一下，lambda表达式
        a.methodA(() -> System.out.println("方式三"));

    }
}
