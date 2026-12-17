package com.itheima.MathDemo;
/**
 * 各个位数的自幂数统计
 */

import java.util.ArrayList;

public class MathDemo4 {
    public static void main(String[] args) {
        System.out.println("------Narcissistic numbers-------");
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i < 100000; i++) {
            list.add(i);
        }
        for (int i = 1; i < 6; i++) {
            countNarcissisticNumber(list, i);
        }
    }

    // 统计水仙花数的数量并输出水仙花数列表
    public static void countNarcissisticNumber(ArrayList<Integer> list, int exponent) {
        int count = 0;
        ArrayList <Integer> narcissisticNumbers = new ArrayList<>();
        for(Integer num : list){
            if(isNarcissisticNumber(num, exponent)){
                count++;
                narcissisticNumbers.add(num);
            }
        }
        System.out.println(exponent + "位的自幂数有：" + narcissisticNumbers);
        System.out.println(" Count: " + count);
    }

    // 判断一个数是否是水仙花数
    private static boolean isNarcissisticNumber(Integer num, int exponent) {
        int originalNum = num;
        ArrayList<Integer> digits = new ArrayList<>();
        if(originalNum >= Math.pow(10, exponent) || originalNum <= Math.pow(10, exponent-1)) return false;
        while (originalNum > 0) {
            digits.add(originalNum % 10);
            originalNum /= 10;
        }
        int sum = 0;
        for (int digit : digits) {
            sum += Math.pow(digit, exponent);
        }
        return sum == num;
    }
}
