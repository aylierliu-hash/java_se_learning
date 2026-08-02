package com.itheima.finalDemo2;

public class Test {
    public static void main(String[] args) {
        final StringBuilder str1 = new StringBuilder("hello, ");
        StringBuilder str2 = new StringBuilder("world");

        str1.append(str2);
        System.out.println(str1);



        String str3 = "world";

    }
}
