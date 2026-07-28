package com.heima.extendsDemo.extendsDemo3;

public class Test {
    static void main(String[] args) {
        Child child = new Child();

//        System.out.println(Long.toHexString(VM.current().addressOf(child)));
    }
}


class Parent {
    private int a = 0x111;
    int b = 0x222;

    public void parentShow(){
        System.out.println("public parentShow");
    }

    private void parentShow2(){
        System.out.println("private parentShow2");
    }
}

class Child extends Parent{

    int c = 0x333;

    public void childShow(){
        System.out.println("public childShow");
    }
}