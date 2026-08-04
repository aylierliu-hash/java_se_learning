package com.itheima.abstrsctDemo.abstrsctDemo1;

public class Frog extends  Animal{


    public Frog() {
        super();
    }

    public Frog(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("吃虫子");
    }

    public String toString() {
        return "Frog{}";
    }
}
