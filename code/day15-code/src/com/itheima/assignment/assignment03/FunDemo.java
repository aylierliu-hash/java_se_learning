package com.itheima.assignment.assignment03;

public class FunDemo {
    static void main(String[] args) {
        new Fun(){
            @Override
            public void fun(){
                System.out.println("fun");
            }
        }.fun();
    }
}
