package com.itheima.mouseListener_keyListenerDemo;

import jdk.swing.interop.SwingInterOpUtils;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class mouseListnerDemo1 extends JFrame implements MouseListener {
    public mouseListnerDemo1() {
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

        JButton button = new JButton("Click Me");
        button.setBounds(200, 200, 100, 30);
        this.add(button);
        button.addMouseListener(this);

        this.setVisible(true);
    }

    public static void main(String[] args) {
        new mouseListnerDemo1();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("Mouse clicked");
        System.out.println("鼠标点击");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("Mouse pressed");
        System.out.println("鼠标按下");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("Mouse released");
        System.out.println("鼠标释放");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        System.out.println("Mouse entered");
        System.out.println("鼠标进入");
    }

    @Override

    public void mouseExited(MouseEvent e) {
        System.out.println("Mouse exited");
        System.out.println("鼠标退出");

    }
}
