package com.itheima.ui;

import javax.swing.*;
import java.util.ArrayList;

import static java.util.Collections.shuffle;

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

        randomizePuzzel();
    }

    //随机图片
    private void randomizePuzzel() {
        ArrayList<Integer> picList = new ArrayList<>();
        for (int i = 0; i < 16; i++) {
            picList.add(i);
        }
        shuffle(picList);

        placePuzzel(picList);
    }

    //重置图片
    private void resetPuzzel() {
        ArrayList<Integer> picList = new ArrayList<>();
        for (int i = 0; i < 16; i++) {
            picList.add(i);
        }

        placePuzzel(picList);
    }

    //放置图片，辅助随机打乱和重置图片方法
    private void placePuzzel(ArrayList<Integer> picList) {

        for (int i = 0; i < 16; i++) {
            int picNum = picList.get(i);
            JLabel label = new JLabel(new ImageIcon("D:\\java_course\\java_se_learning\\code\\day16-code\\image\\animal\\animal3\\" + (picNum + 1) + ".jpg"));
            label.setBounds(i%4*105, i/4*105, 105, 105);
            this.getContentPane().add(label);
        }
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
