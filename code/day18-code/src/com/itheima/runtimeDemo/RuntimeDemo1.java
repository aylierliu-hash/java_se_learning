package com.itheima.runtimeDemo;

public class RuntimeDemo1 {
    public static void main(String[] args) {
        Runtime runtime1 = Runtime.getRuntime();
        Runtime runtime2 = Runtime.getRuntime();

        System.out.println(runtime1 == runtime2);//true
    }
}
