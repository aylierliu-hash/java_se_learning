package com.itheima.actionListenerDemo;

import javax.swing.*;
/*
通过实现ActionListener接口，实现点击按钮，控制台输出内容
 */
public class ActionListenerDemo1 extends JFrame {
    public ActionListenerDemo1() {
        //设置界面的宽高
        this.setSize(603, 680);
        //设置界面的标题
        this.setTitle("ActionListenerDemo1");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置页面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式（否则只点击窗口的关闭叉叉无法关闭，JVM仍在运行）
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        JButton button = new JButton("Click Me");
        button.setBounds(200, 200, 100, 30);

        button.addActionListener(new MyActionListener());
        this.getContentPane().add(button);

        //设置界面可见
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new ActionListenerDemo1();
    }
}
