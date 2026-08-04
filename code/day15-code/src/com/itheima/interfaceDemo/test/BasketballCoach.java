package com.itheima.interfaceDemo.test;

public class BasketballCoach extends  Coach{
    public BasketballCoach() {
    }

    public BasketballCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void teach (){
        System.out.println(this+"教打篮球");
    }


}
