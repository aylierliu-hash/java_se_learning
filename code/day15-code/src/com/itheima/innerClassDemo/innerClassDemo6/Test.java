package com.itheima.innerClassDemo.innerClassDemo6;

public class Test {
    static void main(String[] args) {
        new Swim() {
            @Override
            public void swim() {
                System.out.println("new Swimming");
            }
        };

        new Animal() {
            @Override
            public void eat() {
                System.out.println("new Animal");
            }
        };
    }
}
