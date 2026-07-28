package com.heima.extendsDemo.test1;

public class Employee {
    String workId;
    String name;
    double salary;

    public Employee() {
    }

    public Employee(String name, String workId, double salary) {
        this.name = name;
        this.workId = workId;
        this.salary = salary;
    }



    public void work(){
        System.out.println("员工" + name + "正在工作");
    }

    public void eat(){
        System.out.println("员工" + name + "正在吃米饭");
    }

    /**
     * 获取
     * @return workId
     */
    public String getWorkId() {
        return workId;
    }

    /**
     * 设置
     * @param workId
     */
    public void setWorkId(String workId) {
        this.workId = workId;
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
     * @return salary
     */
    public double getSalary() {
        return salary;
    }

    /**
     * 设置
     * @param salary
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String toString() {
        return "Employee{workId = " + workId + ", name = " + name + ", salary = " + salary + "}";
    }
}
