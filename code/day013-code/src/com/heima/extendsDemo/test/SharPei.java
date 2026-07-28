package com.heima.extendsDemo.test;

public class SharPei extends Dog {
    @Override
    public void eat(){
        super.eat();
        System.out.println("吃骨头");
    }
}
