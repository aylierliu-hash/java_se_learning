package com.itheima.accessDemo2;

import com.itheima.accessDemo1.Animal;

public class Dog extends Animal {

    public void setDog(){
//        this.name = "狗";
//        this.age = "2";
        this.sex = "公";
        this.color = "黑色";
    }


    public Dog() {
        super();
    }


    public Dog(String age, String sex, String color) {
        super("狗", age, sex, color);
    }

    public String toString() {
        return "Dog{}";
    }
}
