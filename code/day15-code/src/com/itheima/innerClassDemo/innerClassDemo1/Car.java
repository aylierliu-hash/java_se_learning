package com.itheima.innerClassDemo.innerClassDemo1;

public class Car {
    String carName;
    private int carAge;
    String carColor;

    public Car() {
    }

    public Car(String carName, int carAge, String carColor) {
        this.carName = carName;
        this.carAge = carAge;
        this.carColor = carColor;
    }

    public void show(){
        System.out.println("车名："+carName);
//        System.out.println(engineAge);
    }

    class Engine{
        int engineAge;
        String engineColor;

        public void show(){
            //内部类可以访问外部类的成员变量，包括私有
            System.out.println("车名："+carName);
            System.out.println("车龄："+carAge);
        }
    }

    /**
     * 获取
     * @return carName
     */
    public String getCarName() {
        return carName;
    }

    /**
     * 设置
     * @param carName
     */
    public void setCarName(String carName) {
        this.carName = carName;
    }

    /**
     * 获取
     * @return carAge
     */
    public int getCarAge() {
        return carAge;
    }

    /**
     * 设置
     * @param carAge
     */
    public void setCarAge(int carAge) {
        this.carAge = carAge;
    }

    /**
     * 获取
     * @return carColor
     */
    public String getCarColor() {
        return carColor;
    }

    /**
     * 设置
     * @param carColor
     */
    public void setCarColor(String carColor) {
        this.carColor = carColor;
    }

    public String toString() {
        return "Car{carName = " + carName + ", carAge = " + carAge + ", carColor = " + carColor + "}";
    }


}
