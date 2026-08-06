package com.itheima.interfaceDemo.interfaceDemo7;

public class Test {
    static void main(String[] args) {

        test(new InterImp1());
        test(new InterImp2());
    }

    static void test(Inter inter) {
        inter.method1();
    }
}
