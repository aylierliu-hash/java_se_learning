package com.itheima.regexDemo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo8 {
    static void main(String[] args) {
        String str = "abc123def";

        System.out.println(str.matches("\\d"));//false
        System.out.println(str.matches("^\\d$"));//false

        Pattern pattern = Pattern.compile("\\d");
        Matcher matcher = pattern.matcher(str);
        System.out.println(matcher.find());//true
    }
}
