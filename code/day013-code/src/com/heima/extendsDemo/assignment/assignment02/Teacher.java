package com.heima.extendsDemo.assignment.assignment02;

public class Teacher extends  Role{
    private String department;

    public Teacher() {
        super();
    }

    public Teacher(int age, String name, String department) {
        super(age, name);
        this.department = department;
    }

    public void publishForm(){
        System.out.println("老师"+super.getName() +"发布问题");
    }

    @Override
    public void checkSchedule() {
        System.out.println("老师" + super.getName() + "的课表");
    }

    public String getDepartment() {
        return department;
    }
}
