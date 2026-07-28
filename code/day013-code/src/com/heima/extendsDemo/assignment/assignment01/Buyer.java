package com.heima.extendsDemo.assignment.assignment01;

public class Buyer extends AdminStaff{
    public Buyer(){}

    public Buyer(String id, String name){
        super(id, name);
    }
    @Override
    public void work(){
        System.out.println("采购员工" + getName() + "正在工作：买东西");
    }
}
