package com.itheima.innerClassDemo.innerClassDemo4;

public class Test {
    static void main(String[] args) {
        Outer.Inner inner = new Outer.Inner();
        inner.nonStaticShow();


        Outer.Inner.staticShow();
    }
}
