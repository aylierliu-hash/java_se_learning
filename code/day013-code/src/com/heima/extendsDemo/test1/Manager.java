package com.heima.extendsDemo.test1;

public class Manager extends Employee{
    double bonus;

    public Manager() {
    }

    public Manager(String workId,String name, double salary, double bonus) {
        super(workId, name, salary);
        this.bonus = bonus;
    }

    @Override
    public void work(){
        System.out.println("经理" + getName() + "正在工作：管理其他人");
    }

    public void manageBonus(Manager manager, double bonus){
        manager.setBonus( bonus);
        System.out.println("经理" + getName() + "给" + manager.getName() + "的奖金是：" + manager.getBonus());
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
