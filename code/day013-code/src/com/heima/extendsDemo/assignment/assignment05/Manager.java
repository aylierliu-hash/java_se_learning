package com.heima.extendsDemo.assignment.assignment05;

public class Manager extends Employee{
    private double bonus;

    public Manager() {
        super();
    }

    public Manager(String name, String workId, double salary, double bonus) {
        super(name, workId, salary);
        this.bonus = bonus;
    }


    @Override
    public void work() {
        System.out.println("经理" + getName() + "正在工作");
    }

    /**
     * 获取
     * @return bonus
     */
    public double getBonus() {
        return bonus;
    }

    /**
     * 设置
     * @param bonus
     */
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public String toString() {
        return "Manager{bonus = " + bonus + "}";
    }
}
