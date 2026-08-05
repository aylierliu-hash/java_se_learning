package com.itheima.interfaceDemo.interfaceDemo4;

public interface InterB {

    public default void defaultMethod() {
        System.out.println("默认方法不强制重写");
    }

    public void nonDefaultMethod();
}
