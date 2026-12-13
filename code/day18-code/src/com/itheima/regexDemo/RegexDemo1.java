package com.itheima.regexDemo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class RegexDemo1 {
    static void main(String[] args) {
        Pattern pattern = Pattern.compile("(ab)+");
        Matcher matcher = pattern.matcher("abab");

        if (matcher.find()) {
            System.out.println(matcher.group(0)); // abab
            System.out.println(matcher.group(1)); // ab
        }
    }
}
