package com.heima.extendsDemo.assignment.assignment01;

public class Teacher extends Employee{

    public Teacher() {
    }

    public Teacher(String id, String name) {
        super(id, name);
    }

    @Override
    public void work() {
        System.out.println("老师" + getName() + "正在教课");
    }
}
