package com.heima.extendsDemo.extendsDemo05;

public class Person {
    String name;
    int age;

    public Person() {
        System.out.println("父类无参构造方法");
    }

    public Person(String name, int age) {
        System.out.println("父类有参构造方法");
        this.name = name;
        this.age = age;
    }

}
