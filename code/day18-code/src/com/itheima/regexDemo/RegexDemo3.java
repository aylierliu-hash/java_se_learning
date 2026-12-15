package com.itheima.regexDemo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo3 {
    static void main(String[] args) {
        String str = "helloworld";
        boolean result = str.matches("[a-z]+");
        System.out.println(result);//true
    }
}
