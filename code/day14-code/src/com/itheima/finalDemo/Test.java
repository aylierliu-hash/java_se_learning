package com.itheima.finalDemo;

public class Test {
    static void main(String[] args) {
        final int a;
        System.out.println();
    }
}

class Parent {
    final void show() {
        System.out.println("父类方法");
    }
}

class Child extends Parent {

}