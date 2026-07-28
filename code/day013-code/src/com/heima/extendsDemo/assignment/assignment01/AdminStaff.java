package com.heima.extendsDemo.assignment.assignment01;

public class AdminStaff extends Employee{
    public AdminStaff() {
    }

    public AdminStaff(String id, String name) {
        super(id, name);
    }

    @Override
    public void work() {
        System.out.println("行政员工" + getName() + "正在工作：处理事务");
    }
}
