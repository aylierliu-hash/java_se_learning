package com.example.jdkDemo;

//import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class StandardTest {

    public static void main(String[] args) {

        java.util.ArrayList<Integer> list = new java.util.ArrayList<>();


        Random random = new Random();

        list.add(random.nextInt(100));

        System.out.println(list);

        Scanner scanner = new Scanner(System.in);

        System.out.println("请输入一个数字：");

        int number = scanner.nextInt();

        System.out.println("你输入的是：" + number);

        scanner.close();
    }

}
