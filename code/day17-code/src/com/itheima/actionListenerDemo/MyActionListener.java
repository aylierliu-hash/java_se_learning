package com.itheima.actionListenerDemo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class MyActionListener implements ActionListener{

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("the button has been clicked");
        System.out.println("创建ActionListener的实现类MyActionListener");
    }
}
