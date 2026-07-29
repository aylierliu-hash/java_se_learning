package com.heima.extendsDemo.assignment.assignment04;

public class StudentLeader extends  Student{
    private String job;

    public StudentLeader() {
        super();
    }

    public StudentLeader(String name, String gender, int age, String nationality, String school, String stuNumber, String job) {
        super(name, gender, age, nationality,school, stuNumber);
        this.job = job;
    }


    public void meeting(){
        System.out.println("学生干部"+getName()+"喜欢开会");
    }

    /**
     * 获取
     * @return job
     */
    public String getJob() {
        return job;
    }

    /**
     * 设置
     * @param job
     */
    public void setJob(String job) {
        this.job = job;
    }

    public String toString() {
        return "StudentLeader{job = " + job + "}";
    }
}
