package com.itheima.ui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class LoginJFrame extends JFrame implements ActionListener {
    JButton jtb1 = new JButton("点我啊");
    JButton jtb2 = new JButton("点我吧");

    public LoginJFrame() {
        //创建登录界面时，同时给界面设置一些信息
        this.setSize(488, 430);
        //标题
        this.setTitle("拼图 登录");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(3);
        //取消默认居中放置
        this.setLayout(null);

        //初始化按钮
        jtb1.setBounds(0, 0, 100, 50);
        jtb1.addActionListener(this);

        jtb2.setBounds(100, 0, 100, 50);
        jtb2.addActionListener(this);

        this.getContentPane().add(jtb1);
        this.getContentPane().add(jtb2);

        //显示
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //对当前按钮进行判断
        //获取按钮对象
        Object source = e.getSource();
        if (source == jtb1) {
            jtb1.setSize(200, 200);
        } else if (source == jtb2) {
            Random r = new Random();
            jtb2.setLocation(r.nextInt(300), r.nextInt(300));
        }
    }
}
