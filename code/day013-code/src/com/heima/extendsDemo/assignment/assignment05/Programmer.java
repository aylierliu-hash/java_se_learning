package com.heima.extendsDemo.assignment.assignment05;

public class Programmer extends Employee{

    public Programmer() {
        super();
    }

    public Programmer(String name, String workId, double salary) {
        super(name, workId, salary);
    }


    @Override
    public void work() {
        System.out.println("程序员" + getName() + "正在写代码");
    }

    public String toString() {
        return "Programmer{}";
    }
}
