package com.heima.extendsDemo.test2;

public class Parent {
    private String name;
    private int age;

    public void eat(){
        System.out.println("Parent-------eat");
    }


    public Parent() {
    }

    public Parent(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    public String toString() {
        return "Parent{name = " + name + ", age = " + age + "}";
    }
}
