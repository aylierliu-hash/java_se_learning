package com.itheima.interfaceDemo.test;

public class Athlete extends  Person{
    public Athlete() {
    }

    public Athlete(String name, int age) {
        super(name, age);
    }

    public void learn(){
        System.out.println(this+"学习某项运动");
    }


}
