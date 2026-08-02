package com.itheima.codeBlockDemo2;

public class Student1 {
    private String name;
    private int age;

    public void printConstructor() {
        System.out.println("Student类构造方法执行");
    }
    public Student1() {
        printConstructor();
    }

    public Student1(String name, int age) {
        printConstructor();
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
        return "Student{name = " + name + ", age = " + age + "}";
    }
}
