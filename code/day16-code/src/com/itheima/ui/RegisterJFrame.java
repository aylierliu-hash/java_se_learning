package com.itheima.ui;

import javax.swing.*;
public class RegisterJFrame extends JFrame{
    public RegisterJFrame() {
        this.setSize(488, 430);

        this.setTitle("注册界面");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置页面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式（否则只点击窗口的关闭叉叉无法关闭，JVM仍在运行）
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //让界面显示出来，建议写在最后
        this.setVisible(true);
    }
}
