package com.itheima.regexDemo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo2 {
    static void main(String[] args) {
        Pattern pattern = Pattern.compile("([a-z])+");
        Matcher matcher = pattern.matcher("abc");

        if (matcher.find()) {
            System.out.println(matcher.group(0)); //
            System.out.println(matcher.group(1)); //
        }
    }
}
