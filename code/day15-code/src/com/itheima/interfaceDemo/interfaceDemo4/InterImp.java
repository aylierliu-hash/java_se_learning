package com.itheima.interfaceDemo.interfaceDemo4;

public class InterImp implements InterA,  InterB{
    @Override
    public void nonDefaultMethod() {
        System.out.println("非默认的方法必须重写");
    }

    @Override
    public void defaultMethod() {
        System.out.println("默认方法不强制重写");
        System.out.println("注意重写默认方法时不要写default");
    }

}
