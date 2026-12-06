package com.itheima.actionListenerDemo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/*
在该情况下，如果需要实现多个按钮多个效果的效果，怎么处理
 */

public class ActionListenerDemo3_1 extends JFrame implements ActionListener {

    JButton button1 = new JButton("Click Me1");
    JButton button2 = new JButton("Click Me2");

    public ActionListenerDemo3_1() {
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

        this.setLayout(null);

        button1.setBounds(200, 200, 100, 30);
        button1.addActionListener(this);
        this.add(button1);

        button2.setBounds(300, 200, 100, 30);
        button2.addActionListener(this);
        this.add(button2);

        //设置界面可见
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new ActionListenerDemo3_1();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == button1) {
            System.out.println("button1 has been clicked");
            button1.setSize(150, 50);
        }
        else if(e.getSource() == button2) {
            System.out.println("button2 has been clicked");
            button2.setLocation(0, 0);
        }
    }
}
