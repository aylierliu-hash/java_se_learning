package com.itheima.innerClassDemo.innerClassDemo3;

public class Test {
    static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();

        inner.show();
    }
}
