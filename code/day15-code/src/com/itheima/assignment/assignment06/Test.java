package com.itheima.assignment.assignment06;

public class Test {
    static void main(String[] args) {
        //在构造方法中传入匿名内部类
        B b = new B(new InterB() {
            @Override
            public void showB() {
                System.out.println("hello, world");
            }
        });
        b.methodB();
    }
}
