package com.itheima.interfaceDemo.interfaceDemo5;

public class Test {
    static void main(String[] args) {
        InterImp interImp = new InterImp();
        interImp.nonStaticMethod();
        interImp.staticMethod();
        Inter.staticMethod();
    }
}
