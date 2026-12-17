package com.itheima.MathDemo;


import java.util.ArrayList;

public class MathDemo3 {
    public static void main(String[] args) {
        System.out.println("------Narcissistic numbers-------");
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 100; i < 1000; i++) {
            list.add(i);
        }
        countNarcissisticNumber(list);
    }

    // 统计水仙花数的数量并输出水仙花数列表
    public static void countNarcissisticNumber(ArrayList<Integer> list) {
        int count = 0;
        ArrayList <Integer> narcissisticNumbers = new ArrayList<>();
        for(Integer num : list){
            if(isNarcissisticNumber(num)){
                count++;
                narcissisticNumbers.add(num);
            }
        }
        System.out.println(" Narcissistic numbers: " + narcissisticNumbers);
        System.out.println(" Count: " + count);
    }

    // 判断一个数是否是水仙花数
    private static boolean isNarcissisticNumber(Integer num) {
        int originalNum = num;
        ArrayList<Integer> digits = new ArrayList<>();
        if(originalNum>999 || originalNum<100) return false;
        while (originalNum > 0) {
            digits.add(originalNum % 10);
            originalNum /= 10;
        }
        int sum = 0;
        for (int digit : digits) {
            sum += Math.pow(digit, 3);
        }
        return sum == num;
    }
}
