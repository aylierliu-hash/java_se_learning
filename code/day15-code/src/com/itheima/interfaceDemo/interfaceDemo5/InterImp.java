package com.itheima.interfaceDemo.interfaceDemo5;

public class InterImp implements Inter {
    @Override
    public void nonStaticMethod() {
        System.out.println("非静态方法必须重写");
    }
//    @Override
//    public void staticMethod() {
//        System.out.println("静态方法不需要重写");
//    }

    public void staticMethod() {
        System.out.println("易混点：这样不算重写，只是重名方法");
    }
}
