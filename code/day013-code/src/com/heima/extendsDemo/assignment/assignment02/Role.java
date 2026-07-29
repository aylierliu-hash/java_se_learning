package com.heima.extendsDemo.assignment.assignment02;

public class Role {
    private String name;
    private int age;

    public Role() {
    }

    public Role(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public void checkSchedule() {
        System.out.println("查看课表");
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
