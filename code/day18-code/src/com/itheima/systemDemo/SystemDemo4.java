package com.itheima.systemDemo;
/**
 * System 类常用方法：
 *
 * public static void exit(int status)
 *      终止当前运行的 Java 虚拟机，0 表示正常退出
 *
 * public static long currentTimeMillis()
 *      获取当前系统时间（毫秒值）
 *
 * public static void arraycopy(Object src, int srcPos, Object dest, int destPos, int length)
 *      数组复制
 */

public class SystemDemo4 {
    public static void main(String[] args) {
        Student s1 = new Student("张三", 18);
        Student s2 = new Student("李四", 20);
        Student s3 = new Student("王五", 22);
        Student[] students = {s1, s2, s3};

        Person[] persons = new Person[students.length];
        System.arraycopy(students, 0, persons, 0, students.length);

        persons[0].setName("张三丰");

        for (Person person : persons) {
            person.print();
        }
        for (Student student : students) {
            student.print();
        }
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void print() {
        System.out.println("name: " + name + ", age: " + age);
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

class Student extends Person {
    public Student(String name, int age) {
        super(name, age);
    }

    @Override
    public String getName() {
        return super.getName();
    }

    @Override
    public void setName(String name) {
        super.setName(name);
    }

    @Override
    public int getAge() {
        return super.getAge();
    }

    @Override
    public void setAge(int age) {
        super.setAge(age);
    }
}
