package com.itheima.interfaceDemo.test;

public class Coach extends  Person{
    public Coach() {
    }

    public Coach(String name, int age) {
        super(name, age);
    }

    public void teach(){
        System.out.println(this+"教某项体育运动");
    }


}
