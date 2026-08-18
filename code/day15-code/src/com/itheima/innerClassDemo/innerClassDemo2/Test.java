package com.itheima.innerClassDemo.innerClassDemo2;

public class Test {
    static void main(String[] args) {

        //创建方法一
        Outer.PublicInner publicInner1 = new Outer().new PublicInner();
        //等价于
        Outer outer1 = new Outer();
        Outer.PublicInner publicInner2 = outer1.new PublicInner();

        //创建方法二
        Outer outer2 = new Outer();
        //方式一：使用Object接收
        Object privateInner1 = outer2.getInstance();
        //方式二：不接收，直接调用
        System.out.println(outer2.getInstance());

        //补充，关于向上转型的调用
        Object publicInner3 = outer1.new PublicInner();
//        System.out.println(publicInner3.a);
        System.out.println(((Outer.PublicInner)publicInner3).a);


    }
}
