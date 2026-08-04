package com.itheima.abstrsctDemo.abstrsctDemo1;

/**
 * 练习
 * 编写带有抽象类的标准Javabean类
 * 青蛙frog
 * 狗Dog山羊Sheep
 * 属性:名字，年龄
 * 属性:名字，年龄
 * 属性:名字，年龄
 * 行为:吃虫子，喝水
 * 行为:吃骨头，喝水
 * 行为:吃艹，喝水
 */
public abstract class Animal {
    String name;
    int age;


    public Animal() {
    }

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract void eat();

    public void drink(){
        System.out.println("喝水");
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
        return "Animal{name = " + name + ", age = " + age + "}";
    }
}
