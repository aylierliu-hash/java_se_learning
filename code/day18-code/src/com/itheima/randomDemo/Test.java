package com.itheima.randomDemo;

import java.security.SecureRandom;
import java.util.Random;

public class Test {
    static void main(String[] args) {
        Random r1 = new Random(100);
        Random r2 = new Random(100);
        Random r3 = new Random(200);

        for (int i = 0; i < 5; i++) {
//            System.out.println("["+r1.nextInt(100)+","+r2.nextInt(100)+","+r3.nextInt(100)+"]");
            //等价于
            System.out.printf("[%d,%d,%d]%n", r1.nextInt(100), r2.nextInt(100), r3.nextInt(100));

        }
        System.out.println("==================================");

        for (int i = 0; i < 5; i++) {
            SecureRandom random = new SecureRandom();
            int num1 = random.nextInt(100);
            int num2 = random.nextInt(100);

            System.out.println(num1 + ", " + num2);
        }
    }
}
