package com.itheima.assignment.assignment04;

public class OuterDemo {
    public static void main(String[] args) {
        //在成员方法中作为返回值使用匿名内部类
        Outer.method().show();
    }
}
