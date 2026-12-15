package com.itheima.regexDemo;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo6 {
    static void main(String[] args) {
        Pattern pattern = Pattern.compile("(\\d+)");
        Matcher matcherLetterNumber = pattern.matcher("abc123def");
        Matcher matcherNumberLetter = pattern.matcher("123abc456");
        Matcher matcherPureLetter = pattern.matcher("abc");
        Matcher matcherPureNumber = pattern.matcher("123");

        ArrayList<Matcher> list = new ArrayList<>();
        list.add(matcherLetterNumber);
        list.add(matcherNumberLetter);
        list.add(matcherPureLetter);
        list.add(matcherPureNumber);

        ArrayList<String> nameList = new ArrayList<>();
        nameList.add("abc123abc");
        nameList.add("123abc123");
        nameList.add("abc");
        nameList.add("123");


        for (Matcher matcher : list) {
            System.out.println("====== " + nameList.get(list.indexOf(matcher)) + " ======");

            System.out.println("====== find ======");
            System.out.println(matcher.find());
            System.out.println(matcher.find());
            System.out.println(matcher.find());

            matcher.reset();

            System.out.println("====== matches ======");
            System.out.println(matcher.matches());

            matcher.reset();

            System.out.println("====== lookingAt ======");
            System.out.println(matcher.lookingAt());
        }

        System.out.println("+++++++++++++++++++++++++++++++++");


        for (Matcher matcher : list){
            matcher.reset();
            if(matcher.find()){
                matcher.reset();
                while (matcher.find()) {
                    System.out.println("====== " + nameList.get(list.indexOf(matcher)) + " ======");
                    System.out.println("====== group ======");
                    System.out.println(matcher.group(0));
                    System.out.println(matcher.group(1));

                    System.out.println("====== start & end ======");
                    System.out.println(matcher.start());
                    System.out.println(matcher.end());

                }
            }
        }

    }
}
