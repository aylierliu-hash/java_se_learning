package com.itheima.ui;

import javax.swing.*;
public class GameJFrame extends JFrame{
    public GameJFrame() {
        //初始化界面
        initJFrame();

        //初始化菜单
        initJMenuBar();

        //初始化图片
        initImage();
        //让界面显示出来，建议写在最后
        this.setVisible(true);


    }

    private void initImage() {
        //关闭布局管理器
        this.setLayout(null);
        //创建一个图片对象
        ImageIcon icon = new ImageIcon("D:\\java_course\\java_se_learning\\code\\day16-code\\image\\animal\\animal3\\3.jpg");
        //创建一个标签容器对象
        JLabel label = new JLabel(icon);
        label.setBounds(0, 0, 105, 105);
        //把管理容器添加到页面中
        this.add(label);
        this.getContentPane().add(label);
    }

    private void initJMenuBar() {
        //创建菜单栏
        JMenuBar menuBar = new JMenuBar();
        //创建功能菜单
        JMenu functionMenu = new JMenu("功能");
        JMenu aboutMenu = new JMenu("关于我们");
        //创建功能菜单项
        JMenuItem replayItem = new JMenuItem("新游戏");
        JMenuItem reLoginItem = new JMenuItem("重新登录");
        JMenuItem closeItem = new JMenuItem("关闭游戏");

        JMenuItem accountItem = new JMenuItem("公众号");

        //将菜单项添加到对应菜单中
        functionMenu.add(replayItem);
        functionMenu.add(reLoginItem);
        functionMenu.add(closeItem);

        aboutMenu.add(accountItem);

        //将菜单添加到菜单栏中
        menuBar.add(functionMenu);
        menuBar.add(aboutMenu);

        //把菜单栏对象添加到当前页面中
        this.setJMenuBar(menuBar);
    }

    private void initJFrame() {
        //设置界面的宽高
        this.setSize(603, 680);
        //设置界面的标题
        this.setTitle("拼图单机版 v1.0");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置页面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式（否则只点击窗口的关闭叉叉无法关闭，JVM仍在运行）
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
