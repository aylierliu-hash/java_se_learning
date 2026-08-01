package com.itheima.polymorphismDemo.polymorphismDemo3;

public class Test {
    static void main(String[] args) {
        Animal dog = new Dog();
        System.out.println(dog.name);
        dog.show();

        Animal cat = new Cat();
        System.out.println(cat.name);
        cat.show();

        if(dog instanceof Dog){
            Dog dog1 = (Dog)dog;
            System.out.println(dog1.name);
        }
        if(dog instanceof Dog d){
            System.out.println(d.name);
        }else if(dog instanceof Cat c){
            System.out.println(c.name);
        }else {
            System.out.println("没有匹配的");
        }
    }
}
class Animal{
    String name = "动物";
    public void show(){
        System.out.println("animal----show方法");
    }
}

class Dog extends Animal{
    String name = "狗";
    @Override
    public void show(){
        System.out.println("Dog----show方法");
    }
}

class Cat extends Animal{
    String name = "猫";
    @Override
    public void show(){
        System.out.println("Cat----show方法");
    }
}