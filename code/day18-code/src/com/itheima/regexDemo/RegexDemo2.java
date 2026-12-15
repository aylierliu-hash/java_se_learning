package com.itheima.regexDemo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo2 {
    static void main(String[] args) {
//        Pattern pattern = Pattern.compile("([a-z])+(\\d)+");
        Pattern pattern = Pattern.compile("([a-z]{2})+(\\d)+");
        Matcher matcher = pattern.matcher("abcab123def456ghi789*****");

        while (matcher.find()) {
            System.out.println("整体：" + matcher.group(0));
            System.out.println("字母组：" + matcher.group(1));
            System.out.println("数字组：" + matcher.group(2));
        }
    }
}
