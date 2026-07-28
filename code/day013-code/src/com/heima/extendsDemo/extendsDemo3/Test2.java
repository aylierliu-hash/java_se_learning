package com.heima.extendsDemo.extendsDemo3;

public class Test2 {
    public static void main(String[] args) {
        Student student = new Student();
        student.lunch();
        OverseaStudent overseaStudent = new OverseaStudent();
        overseaStudent.lunch();
    }
}


class Person{

    public void eat(){
        System.out.println("person eat");
    }

    public void drink(){
        System.out.println("person drink");
    }
}

class Student extends Person{
    public void lunch(){
        eat();
        drink();
        System.out.println("student-----lunch");

        this.eat();
        this.drink();
        System.out.println("student-----thislunch");

        super.eat();
        super.drink();
        System.out.println("student-----superlunch");

    }
}

class OverseaStudent extends Person{
    @Override
    public void eat(){
        System.out.println("oversea student eat");
    }
    @Override
    public void drink(){
        System.out.println("oversea student drink");
    }
    public void lunch(){
        eat();
        drink();

        System.out.println("oversea student-----lunch");

        this.eat();
        this.drink();
        System.out.println("oversea student-----thislunch");

        super.eat();
        super.drink();
        System.out.println("oversea student-----superlunch");
    }
}