package com.itheima.assignment.assignment02;

public class NewPhone extends Phone implements Play {
    @Override
    public void playGame() {
        use();
        System.out.println("玩手机游戏");
    }
    @Override
    public void call() {
        use();
        System.out.println("打电话");
    }
    @Override
    public void sendMessage() {
        use();
        System.out.println("发短信");
    }
    @Override
    public void use() {
        System.out.print("使用新手机");
    }
}
