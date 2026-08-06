package com.itheima.interfaceDemo.interfaceDemo6;

public interface InterA {

    public default void show1(){
        System.out.println("show1");
//        System.out.println("假设这里有记录数据相关的100行代码");
        show3();
    }

    public default void show2(){
        System.out.println("show2");
//        System.out.println("假设这里有记录数据相关的100行代码");
        show3();
    }

    private void show3(){
        System.out.println("假设这里有记录数据相关的100行代码");
    }

    public static void staticShow1(){
        System.out.println("staticShow1");
//        System.out.println("假设这里有加载数据相关的200行代码");
        staticShow3();
    }

    public static void staticShow2(){
        System.out.println("staticShow2");
//        System.out.println("假设这里有加载数据相关的200行代码");
        staticShow3();
    }

    public static void staticShow3(){
        System.out.println("假设这里有加载数据相关的200行代码");
    }
}
