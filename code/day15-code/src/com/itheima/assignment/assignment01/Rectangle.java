package com.itheima.assignment.assignment01;

public class Rectangle extends Shape {
    double length;
    double width;

    public Rectangle() {
    }

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public void getArea() {
        System.out.println("面积是：" + length * width);
    }

    @Override
    public void getPerimeter() {
        System.out.println("周长是：" + 2 * (length + width));
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }
}