package com.itheima.polymorphismDemo.polymorphismDemo2;

class Parent {
    String name = "父类值";
}

class Child extends Parent {
    String name = "子类值"; // 隐藏了父类字段
}

public class Test {
    public static void main(String[] args) {
        // 1. 向上转型（字段隐藏发生）
        Parent p = new Child();

        // ❌ 直接拿不到子类的值
        System.out.println(p.name); // 输出：父类值

        // 2. ✅ 必须强制转型为子类引用
        Child c = (Child) p;
        System.out.println(c.name); // 输出：子类值（成功拿到！）
    }
}