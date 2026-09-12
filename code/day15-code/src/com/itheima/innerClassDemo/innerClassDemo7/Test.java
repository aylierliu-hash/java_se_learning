package com.itheima.innerClassDemo.innerClassDemo7;

public class Test {
    static void main(String[] args) {

        new Animal() {
            @Override
            public void eat() {
                System.out.println("吃骨头");
            }
        }.eat();

        speak( new Animal(){
            @Override
            public void speak() {
                System.out.println("汪汪");
            }
        });

        Swim swim = new Swim() {
            @Override
            public void swim() {
                System.out.println("狗刨");
            }
        };
        swim.swim();

    }

    public static void speak(Animal animal) {
        animal.speak();
    }
}
