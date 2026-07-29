package com.heima.extendsDemo.assignment.assignment04;

public class Student extends  Person{
    private String school;
    private String stuNumber;

    public Student() {
        super();
    }

    public Student(String name, String gender, int age, String nationality, String school, String stuNumber) {
        super(name, gender, age, nationality);
        this.school = school;
        this.stuNumber = stuNumber;
    }

    @Override
    public void work() {
        System.out.println("学生"+getName()+"需要学习");
    }

    /**
     * 获取
     * @return school
     */
    public String getSchool() {
        return school;
    }

    /**
     * 设置
     * @param school
     */
    public void setSchool(String school) {
        this.school = school;
    }

    /**
     * 获取
     * @return stuNumber
     */
    public String getStuNumber() {
        return stuNumber;
    }

    /**
     * 设置
     * @param stuNumber
     */
    public void setStuNumber(String stuNumber) {
        this.stuNumber = stuNumber;
    }

    public String toString() {
        return "Student{school = " + school + ", stuNumber = " + stuNumber + "}";
    }
}
