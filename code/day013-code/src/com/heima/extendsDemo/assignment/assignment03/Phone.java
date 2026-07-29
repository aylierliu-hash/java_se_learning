package com.heima.extendsDemo.assignment.assignment03;

public class Phone {
    private String brand;
    private double price;
    private static final int size = 6;

    public Phone() {
    }

    public Phone(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    public void call(){
        System.out.println(getBrand() + "打电话");
    }

    public void sendMessage(){
        System.out.println(getBrand() + "手机发短信");
    }

    public void playGame(){
        System.out.println(getBrand() + "打游戏");
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public static int getSize() {
        return size;
    }


}
