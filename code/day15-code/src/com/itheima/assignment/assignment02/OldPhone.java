package com.itheima.assignment.assignment02;

public class OldPhone extends Phone{
    public OldPhone() {
        super();
    }

    @Override
    public void call() {
        use();
        super.call();
    }

    @Override
    public void sendMessage() {
        use();
        super.sendMessage();
    }

    @Override
    public void use() {
        System.out.print("使用旧手机");
    }
}
