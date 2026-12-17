package com.itheima.MathDemo;


public class MathDemo2 {
    public static void main(String[] args) {
        System.out.println("------17-------");
        System.out.println(isPrimeImproved(17));
        System.out.println(isPrime(17));

        System.out.println("------171-------");
        System.out.println(isPrimeImproved(171));
        System.out.println(isPrime(171));

        System.out.println("------1711-------");
        System.out.println(isPrimeImproved(1711));
        System.out.println(isPrime(1711));

        System.out.println("------17117-------");
        System.out.println(isPrimeImproved(17117));
        System.out.println(isPrime(17117));


    }
    public static boolean isPrimeImproved(int num) {
        int count = 0;
        int sqrt = (int) Math.sqrt(num);
        for (int i = 2; i <= sqrt; i++) {
            count++;
            if (num % i == 0) {
                System.out.println("count = " + count);
                return false;
            }
        }
        System.out.println("count = " + count);
        return true;
    }
    public static boolean isPrime(int num) {
        int count = 0;
        for (int i = 2; i < num; i++) {
            count++;
            if (num % i == 0) {
                System.out.println("count = " + count);
                return false;
            }
        }
        System.out.println("count = " + count);
        return true;
    }
}
