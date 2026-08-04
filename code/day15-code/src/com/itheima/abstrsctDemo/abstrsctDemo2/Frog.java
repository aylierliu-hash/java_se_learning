package com.itheima.abstrsctDemo.abstrsctDemo2;


public class Frog extends Animal implements Swim{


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

    @Override
    public void swim() {
        System.out.println("蛙泳");
    }

    public String toString() {
        return "Frog{}";
    }
}
