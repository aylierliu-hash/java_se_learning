package com.heima.extendsDemo.assignment.assignment02;

public class Student extends  Role {
    private String className;
    
    public Student() {
        super();
    }
    
    public Student(int age, String name, String className) {
        super(age, name);
        this.className = className;
    }

    public void fillForm(){
        System.out.println("学生"+super.getName()+"填写表单");
    }
    
    @Override
    public void checkSchedule() {
        System.out.println("学生" + super.getName() + "的课表" );
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }
}
