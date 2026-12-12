package com.itheima.ui;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

public class LoginJFrame extends JFrame implements MouseListener {
    //创建一个集合存储正确的用户名和密码
    static ArrayList<User> list = new ArrayList<>();
    static {
        list.add(new User("zhangsan","123"));
        list.add(new User("lisi","1234"));
    }
    //保留游戏窗口的全局变量
    private GameJFrame gameJFrame;

    JButton login = new JButton();
    JButton register = new JButton();
    JTextField username = new JTextField();
    JTextField password = new JTextField();
    JTextField code = new JTextField();
    String codeStr = CodeUtil.getCode();
    JLabel rightCode = new JLabel();

    public LoginJFrame() {
        //初始化界面
        initJFrame();

        //在这个界面中添加内容
        initView();

        //让当前界面显示出来
        this.setVisible(true);
    }
    //有参构造，保留原来的游戏窗口
    public LoginJFrame(GameJFrame gameJFrame) {
        this.gameJFrame = gameJFrame;

        initJFrame();
        initView();
        this.setVisible(true);

    }
    public void initView() {
        this.getContentPane().removeAll();
        //1. 添加用户名文字
        JLabel usernameText = new JLabel(new ImageIcon("image\\login\\用户名.png"));
        usernameText.setBounds(116, 135, 47, 17);
        this.getContentPane().add(usernameText);

        //2.添加用户名输入框

        username.setBounds(195, 134, 200, 30);
//        username.setText("请输入用户名");
        this.getContentPane().add(username);

        //3.添加密码文字
        JLabel passwordText = new JLabel(new ImageIcon("image\\login\\密码.png"));
        passwordText.setBounds(130, 195, 32, 16);
        this.getContentPane().add(passwordText);

        //4.密码输入框
        password.setBounds(195, 195, 200, 30);
//        password.setText("请输入密码");
        this.getContentPane().add(password);

        //验证码文字
        JLabel codeText = new JLabel(new ImageIcon("image\\login\\验证码.png"));
        codeText.setBounds(133, 256, 50, 30);
        this.getContentPane().add(codeText);

        //验证码的输入框
        code.setBounds(195, 256, 100, 30);
        this.getContentPane().add(code);

        //验证码标签

        //设置内容
        rightCode.setText(codeStr);
        //位置和宽高
        rightCode.setBounds(300, 256, 50, 30);
        rightCode.addMouseListener(this);
        //添加到界面
        this.getContentPane().add(rightCode);

        //5.添加登录按钮
        login.addMouseListener(this);
        login.setBounds(123, 310, 128, 47);
        login.setIcon(new ImageIcon("image\\login\\登录按钮.png"));
        //去除按钮的默认边框
        login.setBorderPainted(false);
        //去除按钮的默认背景
        login.setContentAreaFilled(false);
        this.getContentPane().add(login);

        //6.添加注册按钮
        register.addMouseListener(this);
        register.setBounds(256, 310, 128, 47);
        register.setIcon(new ImageIcon("image\\login\\注册按钮.png"));
        //去除按钮的默认边框
        register.setBorderPainted(false);
        //去除按钮的默认背景
        register.setContentAreaFilled(false);
        this.getContentPane().add(register);

        //7.添加背景图片
        JLabel background = new JLabel(new ImageIcon("image\\login\\background.png"));
        background.setBounds(0, 0, 470, 390);
        this.getContentPane().add(background);
    }


    public void initJFrame() {
        this.setSize(488, 430);//设置宽高
        this.setTitle("拼图游戏 V1.0登录");//设置标题
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);//设置关闭模式
        this.setLocationRelativeTo(null);//居中
        this.setAlwaysOnTop(true);//置顶
        this.setLayout(null);//取消内部默认布局
    }


    //要展示用户名或密码错误
    public void showJDialog(String content) {
        //创建一个弹框对象
        JDialog jDialog = new JDialog();
        //给弹框设置大小
        jDialog.setSize(200, 150);
        //让弹框置顶
        jDialog.setAlwaysOnTop(true);
        //让弹框居中
        jDialog.setLocationRelativeTo(null);
        //弹框不关闭永远无法操作下面的界面
        jDialog.setModal(true);

        //创建Jlabel对象管理文字并添加到弹框当中
        JLabel warning = new JLabel(content);
        warning.setBounds(0, 0, 200, 150);
        jDialog.getContentPane().add(warning);

        //让弹框展示出来
        jDialog.setVisible(true);
    }


    public void login() {
        if(checkUser() && checkCode()) {
            System.out.println("登录成功");
            this.dispose();

            if(gameJFrame == null)
                new GameJFrame();
            else
                gameJFrame.setVisible(true);

            return;
        }
        showJDialog("登录失败");
    }

    private boolean checkUser() {
        String usernameText = username.getText();
        String passwordText = password.getText();
        for(User user : list) {
            if (user.getUsername().equals(usernameText) && user.getPassword().equals(passwordText)) {
                return true;
            }
        }
//        JDialog wrongMessage = new JDialog();
//        wrongMessage.setSize(100, 100);
//        wrongMessage.setLocationRelativeTo(null);
//        wrongMessage.setModal(true);
//        wrongMessage.setVisible(true);
//        this.getContentPane().add(wrongMessage);
        return false;
    }

    public boolean checkCode() {
        System.out.println("验证码");
        String codeText = code.getText();
        if(!codeText.equals(codeStr)) {
            System.out.println("验证码错误");
            return false;
        }
        return true;
    }

    public boolean verifyUsername() {
        String usernameText = username.getText();
        for(User user : list) {
            if (user.getUsername().equals(usernameText)) {
                return false;
            }
        }
        return true;
    }

    public boolean verifyPassword() {
        String passwordText = password.getText();
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z\\d\\s])\\S{8,16}$";
        return passwordText.matches(regex);

    }

//    public boolean verifyPassword2() {
//        String passwordText = password.getText();
//        // 检查长度
//        if (passwordText.length() < 8 || passwordText.length() > 16) {
//            return false;
//        }
//
//        // 定义四个标记，记录是否出现过对应字符
//        boolean hasUpper = false;
//        boolean hasLower = false;
//        boolean hasDigit = false;
//        boolean hasSpecial = false;
//
//        // 遍历密码中的每一个字符
//        for (int i = 0; i < passwordText.length(); i++) {
//            char ch = passwordText.charAt(i);
//
//            if (ch >= 'A' && ch <= 'Z') {
//                hasUpper = true;
//            } else if (ch >= 'a' && ch <= 'z') {
//                hasLower = true;
//            } else if (ch >= '0' && ch <= '9') {
//                hasDigit = true;
//            } else if (ch == ' ') {
//                return false;
//            } else if (ch == ' ') {
//                return false;
//            } else {
//                hasSpecial = true;
//            }
//        }
//
//        // 检查四种字符是否都出现过
//        return hasUpper && hasLower && hasDigit && hasSpecial;
//    }

    public void register() {
        if(!verifyUsername()) {
            showJDialog("用户名已存在");
            return;
        }
        if(!verifyPassword()) {
            showJDialog("密码格式错误");
            return;
        }
        if(!checkCode()){
            showJDialog("验证码错误");
            return;
        }
        list.add(new User(username.getText(), password.getText()));
        showJDialog("注册成功");
        this.setVisible(false);
        if(gameJFrame == null) new GameJFrame();
        else gameJFrame.setVisible(true);

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Object obj = e.getSource();
        if (obj == login) {
            System.out.println("登录");
            login();
        }
        else if (obj == register) {
            System.out.println("注册");
            register();
        }
        else if (obj == rightCode) {
            System.out.println("重新生成验证码");
            codeStr = CodeUtil.getCode();
            rightCode.setText(codeStr);
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        Object obj = e.getSource();
        if (obj == login) {
            System.out.println("登录按钮被按下");
            //改变按钮的背景色
            login.setIcon(new ImageIcon("image\\login\\登录按下.png"));

        }
        else if (obj == register) {
            System.out.println("注册按钮被按下");
            register.setIcon(new ImageIcon("image\\login\\注册按下.png"));
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        Object obj = e.getSource();
        if (obj == login) {
            login.setIcon(new ImageIcon("image\\login\\登录按钮.png"));
        }
        else if (obj == register) {
            register.setIcon(new ImageIcon("image\\login\\注册按钮.png"));
        }

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}