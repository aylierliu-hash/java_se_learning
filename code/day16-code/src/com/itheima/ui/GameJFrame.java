package com.itheima.ui;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static java.util.Collections.shuffle;

public class GameJFrame extends JFrame implements KeyListener, ActionListener {

    //记录打乱后的拼图的位置
    ArrayList<Integer> puzzelsLocation = new ArrayList<>();
    //记录一个正确的拼图位置
    ArrayList<Integer> correctPuzzelsLocation = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8,
                    9, 10, 11, 12, 13, 14, 15, 16));
    //记录空格的位置
    int blankLocation = 0;
    //记录空格的编号
    final int BLANK_NUM = 16;
    //图片路径
    String path = "image\\animal\\animal3\\";
    //记录步数
    int stepCount = 0;
    //创建功能菜单项
    //其中更换图片为菜单，因为其下还有选项
    JMenu changImage = new JMenu("更换图片");
    JMenuItem replayItem = new JMenuItem("重新游戏");
    JMenuItem reLoginItem = new JMenuItem("重新登录");
    JMenuItem closeItem = new JMenuItem("关闭游戏");
    JMenuItem aboutItem = new JMenuItem("公众号");
    //创建更换图片的菜单项
    JMenuItem scenery = new JMenuItem("风景");
    JMenuItem animal = new JMenuItem("动物");
    JMenuItem sport = new JMenuItem("运动");

    public GameJFrame() {
        System.out.println(System.getProperty("user.dir"));
        //初始化界面
        initJFrame();

        //初始化菜单
        initJMenuBar();

        //初始化图片
        initImage();
        //让界面显示出来，建议写在最后
        this.setVisible(true);


    }

    //用图片编号寻找拼图位置
    private int findPicLocation(int picNum) {
        return puzzelsLocation.indexOf(picNum);
    }
    //用位置寻找图片编号
    private int findPicNum(int picLocation) {
        return puzzelsLocation.get(picLocation);
    }

    private void initImage() {
        //随机图片
        randomizePuzzel();

    }

    //随机图片
    private void randomizePuzzel() {
        //注意每次重新游戏，需要清空puzzelsLocation
        puzzelsLocation.clear();

//        for (int i = 1; i < 17; i++) {
//            puzzelsLocation.add(i);
//        }
        //改进填充原始数字的方法
        puzzelsLocation.addAll(correctPuzzelsLocation);

        shuffle(puzzelsLocation);//打乱图片顺序
        //将打乱后的图片顺序复制到puzzelsLocation中
        //在此处就记录好空格的位置
        blankLocation = findPicLocation(16);
//        System.out.println(blankLocation);

        placePuzzel();
    }

    //重置图片
    private void resetPuzzel() {
        puzzelsLocation.clear();
        puzzelsLocation.addAll(correctPuzzelsLocation);

        blankLocation = 15;

    }

    //放置图片，辅助随机打乱和重置图片方法
    private void placePuzzel() {
        //移除所有组件
        this.getContentPane().removeAll();

        if(isWin()){
            JLabel winLabel = new JLabel(new ImageIcon("image\\win.png"));
            winLabel.setBounds(203, 283, 197, 73);
            this.getContentPane().add(winLabel);
        }

        //记录步数
        JLabel stepLabel = new JLabel("步数：" + stepCount);
        stepLabel.setBounds(50, 30, 100, 20);
        this.getContentPane().add(stepLabel);

        for (int i = 0; i < 16; i++) {
            int picNum = puzzelsLocation.get(i);
            JLabel label = new JLabel(new ImageIcon(path + picNum + ".jpg"));
            label.setBounds(i%4*105+83, i/4*105+134, 105, 105);
            label.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
            this.getContentPane().add(label);
        }

        //添加背景图片
        //注意，图片加载的时候，先加载的图片在前，后添加的图片会被前加载的图片覆盖
        //另外注意，拼图发生移动时需要重新加载，背景图片也需要重新加载
        JLabel backgroundLabel = new JLabel(new ImageIcon("image\\background.png"));
        backgroundLabel.setBounds(40, 40, 508, 560);
        this.getContentPane().add(backgroundLabel);



        //刷新界面
        this.getContentPane().repaint();
    }

    private void initJMenuBar() {
        //创建菜单栏
        JMenuBar menuBar = new JMenuBar();
        //创建功能菜单
        JMenu functionMenu = new JMenu("功能");
        JMenu aboutMenu = new JMenu("关于我们");


        //将菜单项添加到对应菜单中
        functionMenu.add(changImage);
        functionMenu.add(replayItem);
        functionMenu.add(reLoginItem);
        functionMenu.add(closeItem);

        aboutMenu.add(aboutItem);

        //把更换图片的下级菜单项添加到更换图片菜单项中
        changImage.add(scenery);
        changImage.add(animal);
        changImage.add(sport);

        //给各个条目绑定事件
        replayItem.addActionListener(this);
        reLoginItem.addActionListener(this);
        closeItem.addActionListener(this);
        aboutItem.addActionListener(this);

        scenery.addActionListener(this);
        animal.addActionListener(this);
        sport.addActionListener(this);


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
        //关闭布局管理器
        this.setLayout(null);

        this.addKeyListener(this);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        //按A键不松，显示完整图片
        if(e.getKeyCode() == 65){
            this.getContentPane().removeAll();


            JLabel label = new JLabel(new ImageIcon(path + "\\all.jpg"));
            label.setBounds(83, 134, 420, 420);
            this.getContentPane().add(label);

            JLabel backgroundLabel = new JLabel(new ImageIcon("image\\background.png"));
            backgroundLabel.setBounds(40, 40, 508, 560);
            this.getContentPane().add(backgroundLabel);

            this.getContentPane().repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(isWin()){
            return;
        }
        //左37 上38 右39 下40
        int moveCode = e.getKeyCode();

        if(moveCode == 37){//左方向键
            //判断空格是否在最右边，在最右边则不动
            if((blankLocation+1) % 4 == 0) {
                System.out.println("空格在最右边，不动");
                return;
            }

            movePic(1);


        } else if (moveCode == 38){//上方向键
            //判断空格是否在最下边，在最下边则不动
            if(blankLocation >= 12) {
                System.out.println("空格在最下边，不动");
                return;
            }
            movePic(4);

        } else if (moveCode == 39){//右方向键
            //判断空格是否在最左边，在最左边则不动
            if(blankLocation % 4 == 0) {
                System.out.println("空格在最左边，不动");
                return;
            }
            movePic(-1);

        } else if (moveCode == 40){//下方向键
            //判断空格是否在最上边，在最上边则不动
            if(blankLocation <= 3) {
                System.out.println("空格在最上边，不动");
                return;
            }
            movePic(-4);

        }else if (moveCode == 65){//A键松开，恢复原来的进度

        }else if(moveCode == 87){//W键松开，重置图片
            resetPuzzel();
        }
        else{
            return;
        }
        //重新放置图片
        placePuzzel();
    }

    public void movePic(int targetLocation) {
        //通过方法找到被移动的拼图的编号
        int movePicNum = findPicNum(blankLocation + targetLocation) ;
        //交换空格和对应拼图位置
        puzzelsLocation.set(blankLocation, movePicNum);
        puzzelsLocation.set(blankLocation + targetLocation, BLANK_NUM);
        //更新空格位置！！！！
        blankLocation = blankLocation + targetLocation;

        //步数加一
        stepCount++;


    }

    //判断是否胜利
    public boolean isWin() {
        return puzzelsLocation.equals(correctPuzzelsLocation);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        //随机数字
        Random random = new Random();
        if(source == replayItem) {
            System.out.println("重新游戏");
            stepCount = 0;
            randomizePuzzel();
        }
        else if (source == reLoginItem) {
            System.out.println("重新登录");
            //关闭当前游戏界面
            this.setVisible(false);
            new LoginJFrame(this);

        } else if (source == closeItem) {
            System.out.println("关闭游戏");
            System.exit(0);
        }
        else if (source == aboutItem) {
            System.out.println("公众号");

            //创建弹窗对象
            JDialog jDialog = new JDialog();
            //创建关于图片标签
            JLabel aboutLabel = new JLabel(new ImageIcon("day16-code\\image\\about.png"));
            aboutLabel.setBounds(0, 0, 258, 258);
            //将关于图片标签添加到弹窗中
            jDialog.getContentPane().add(aboutLabel);
            //设置弹窗的大小
            jDialog.setSize(344, 344);
            jDialog.setAlwaysOnTop(true);
            jDialog.setLocationRelativeTo(null);
            //弹窗不关闭，无法操作其他界面
            jDialog.setModal(true);
            jDialog.setVisible(true);
        }
        else if (source == scenery) {
            System.out.println("更换为风景图片");
            path = "image\\scenery\\scenery1\\";
            stepCount = 0;
            randomizePuzzel();
        }
        else if (source == animal) {
            System.out.println("更换为动物图片");
            path = "image\\animal\\animal" + (random.nextInt(8) + 1) + "\\";
            stepCount = 0;
            randomizePuzzel();
        } else if (source == sport) {
            System.out.println("更换为运动图片");
            stepCount = 0;
            path = "image\\sport\\sport" + (random.nextInt(10) + 1) + "\\";
            randomizePuzzel();
        }
    }

}
