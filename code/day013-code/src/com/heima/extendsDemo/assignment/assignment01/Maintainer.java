package com.heima.extendsDemo.assignment.assignment01;

public class Maintainer extends AdminStaff{
    public Maintainer (){}

    public Maintainer(String id , String name){
        super(id , name);
    }

    @Override
    public void work() {
        System.out.println("维护专员" + getName() + "正在工作：维护公司设备");
    }
}
