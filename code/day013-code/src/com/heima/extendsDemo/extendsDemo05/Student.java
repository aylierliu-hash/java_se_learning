package com.heima.extendsDemo.extendsDemo05;

public class Student extends Person{
    public Student() {
        //子类构造方法默认一个父类构造方法，而且必须在有效语句的第一行
        super();
        System.out.println("子类无参构造方法");
    }

    public Student(String name, int age) {
        super(name, age);
        System.out.println("子类有参构造方法");
    }
}
