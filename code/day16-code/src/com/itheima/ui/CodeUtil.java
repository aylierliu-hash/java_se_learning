package com.itheima.ui;

public class CodeUtil {
    public static String getCode() {
        StringBuffer code = new StringBuffer();
        String alphabetSet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        String numberSet = "0123456789";

        int numberIndex = (int) (Math.random() * 5);
        for (int i = 0; i < 5; i++) {
            if(i == numberIndex){
                code.append(numberSet.charAt((int) (Math.random() * numberSet.length())));
            }
            else{
                code.append(alphabetSet.charAt((int) (Math.random() * alphabetSet.length())));
            }
        }
        return code.toString();
    }
}
