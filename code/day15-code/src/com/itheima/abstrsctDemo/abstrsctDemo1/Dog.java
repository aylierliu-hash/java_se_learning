package com.itheima.abstrsctDemo.abstrsctDemo1;

public class Dog extends  Animal{
    public Dog() {
    }

    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("吃骨头");
    }

    public String toString() {
        return "Dog{}";
    }
}
