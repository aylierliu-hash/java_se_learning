package com.itheima.abstrsctDemo.abstrsctDemo1;

public class Test {
    public static void main(String[] args) {
        Dog dog = new Dog("小狗", 3);
        dog.eat();
        dog.drink();

        Frog frog = new Frog("小青蛙", 1);
        frog.eat();
        frog.drink();

        Sheep sheep = new Sheep("小羊", 2);
        sheep.eat();
        sheep.drink();
    }
}
