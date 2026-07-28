package com.heima.extendsDemo.test1;

public class Cook extends Employee{
    public Cook () {
        super();
    }
    public Cook (String name, String workId, double salary) {
        super(name, workId, salary);
    }

    @Override
    public void work() {
        System.out.println("员工" + getName() + "正在炒菜");
    }
}
