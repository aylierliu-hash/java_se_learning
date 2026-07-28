package com.heima.extendsDemo.test1;
/**
 * 练习：带有继承结构的标准JavaBean类
 *
 * 请根据以下要求设计出合理的继承体系，并为每个类写出标准的JavaBean类。
 *
 * 要求：
 * 1. 经理
 *    成员变量：工号，姓名，工资，管理奖金
 *    成员方法：
 *       工作（管理其他人）
 *       吃饭（吃米饭）
 *
 * 2. 厨师
 *    成员变量：工号，姓名，工资
 *    成员方法：
 *       工作（炒菜）
 *       吃饭（吃米饭）
 *
 * 提示：
 *  - 思考经理和厨师的共性，提取一个共同的父类（例如：员工类）。
 *  - 父类包含共同的属性和方法，子类可以扩展自己特有的属性和方法。
 *  - 注意方法的重写：子类可以重写父类的工作方法和吃饭方法来体现各自的特点。
 */
public class Test {
    static void main(String[] args) {
        Manager manager = new Manager("0001", "张三", 5000, 500);
        Cook cook = new Cook("0002", "王五", 3000);

        System.out.println( manager);
        manager.work();
        manager.eat();
        manager.manageBonus(manager, 500);

        System.out.println(cook);
        cook.work();
        cook.eat();
    }
}
