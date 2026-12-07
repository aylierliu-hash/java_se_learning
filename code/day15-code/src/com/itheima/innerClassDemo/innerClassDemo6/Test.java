package com.itheima.innerClassDemo.innerClassDemo6;

public class Test {
    static void main(String[] args) {
        new Swim() {
            @Override
            public void swim() {
                System.out.println("new Swimming");
            }
        };
        //等价于
        SwimImp swimImp = new SwimImp();
        swimImp.swim();

        new Animal() {
            @Override
            public void eat() {
                System.out.println("new Animal");
            }
        };
        //等价于
        NewAnimal newAnimal = new NewAnimal();
        newAnimal.eat();
    }
}
