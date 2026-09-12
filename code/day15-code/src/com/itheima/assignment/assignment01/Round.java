package com.itheima.assignment.assignment01;

public class Round extends Shape {
    double radius;
    final double PI = 3.14;

    public Round() {
    }

    public Round(double radius) {
        this.radius = radius;
    }

    @Override
    public void getArea() {
        System.out.println("面积是：" + PI * radius * radius);
    }

    public void getPerimeter() {
        System.out.println("周长是：" + 2 * PI * radius);
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getPI() {
        return PI;
    }
}
