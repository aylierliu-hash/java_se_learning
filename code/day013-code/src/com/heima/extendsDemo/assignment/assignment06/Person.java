package com.heima.extendsDemo.assignment.assignment06;

public class Person {
    private String name;
    private int age;

    public Person() {
    }
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void keepPet(Dog dog, String something){
        System.out.println(dog.getColor()+"的"+dog.getAge()+"岁的狗"+"，在吃"+something);
    }

    public void keepPet(Cat cat, String something){
        System.out.println(cat.getColor()+"的"+cat.getAge()+"岁的猫"+"，在吃"+something);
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
        return "Person{name = " + name + ", age = " + age + "}";
    }
}
