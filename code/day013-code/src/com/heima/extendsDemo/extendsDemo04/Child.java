package com.heima.extendsDemo.extendsDemo04;

public class Child extends Parent {
    String name = "child";

    public void childShow(){
        String name = "childShow";
        System.out.println(name);//childShow
        System.out.println(super.name);//parent
        System.out.println(this.name);//child
    }
}
