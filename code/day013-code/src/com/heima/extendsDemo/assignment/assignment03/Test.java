package com.heima.extendsDemo.assignment.assignment03;

/**
 * 完成代码(按照标准格式写)，然后在测试类中测试。
 *
 * ​	1.手机类Phone
 *
 * ​	  属性:品牌brand,价格price
 *
 * ​	  无参构造,有参构造
 *
 * ​	  行为:打电话call,发短信sendMessage,玩游戏playGame
 *
 * ​	2.测试类
 *
 * ​	  创建Phone类对象,调用Phone类中的方法
 *
 * ### 思考:
 *
 * ​	假设所有的手机都有属性屏幕的尺寸(int size),而且假设所有手机的屏幕尺寸为6,应该如何实现?
 *
 */
public class Test {
    static void main(String[] args) {
        Phone phone1 = new Phone("小米", 1000);
        Phone phone2 = new Phone("苹果", 8000);
        Phone phone3 = new Phone("锤子", 2999);

        System.out.println("所有手机的尺寸是："+Phone.getSize());

        phone1.call();
        phone1.sendMessage();
        phone1.playGame();

        phone2.call();
        phone2.sendMessage();
        phone2.playGame();

        phone3.call();
        phone3.sendMessage();
        phone3.playGame();

    }
}
