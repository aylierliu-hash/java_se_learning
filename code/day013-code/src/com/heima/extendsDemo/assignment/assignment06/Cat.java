package com.heima.extendsDemo.assignment.assignment06;

public class Cat extends Animal{
    public Cat() {
        super();
    }
    public Cat(int age, String color) {
        super(age, color);
    }

    @Override
    public void eat(String something) {
        System.out.println("猫吃" + something);
    }

    public void catchMouse(){
        System.out.println("猫抓老鼠");
    }
}
