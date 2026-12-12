package com.itheima.actionListenerDemo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/*
用窗口实现监听器接口
 */

public class ActionListenerDemo3 extends JFrame implements ActionListener {
    public ActionListenerDemo3() {
        //设置界面的宽高
        this.setSize(603, 680);
        //设置界面的标题
        this.setTitle("ActionListenerDemo3");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置页面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式（否则只点击窗口的关闭叉叉无法关闭，JVM仍在运行）
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        JButton button = new JButton("Click Me");
        button.setBounds(200, 200, 100, 30);

        button.addActionListener(this);
        this.add(button);

        //设置界面可见
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new ActionListenerDemo3();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("the button has been clicked");
        System.out.println("直接用按钮所在类实现ActionListener接口");
    }
}
