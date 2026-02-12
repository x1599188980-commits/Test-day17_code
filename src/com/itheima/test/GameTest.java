package com.itheima.test;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class GameTest extends JFrame {

    //创建一个二维数组管理数据
    private int[][] data = new int[4][4];

    public GameTest() {
        //初始化界面
        initJFrame();

        //初始化菜单
        initMenu();

        //初始化图片
        initImage();

        //显示
        this.setVisible(true);

    }


    private void initImage() {

//        for (int i1 = 0; i1 < 4; i1++) {
//            for (int i = 0; i < 4; i++) {
//                //创建一个JLabel对象（管理容器）
//                JLabel jLabel = new JLabel(new ImageIcon("E:\\A_soft\\java" +
//                        "\\day16-code\\image\\animal\\animal3\\" + (i+1+i1*4) + ".jpg"));
//                //指定位置
//                jLabel.setBounds(105*i, 105*i1, 105, 105);
//                //把管理容器添加到界面中
//                this.getContentPane().add(jLabel);
//            }
//        }

        boolean[] b = new boolean[16];
        Random r = new Random();
        for (int i = 0; i < 16; i++) {
            while (true) {
                int a = r.nextInt(16);
                if (!b[a]) {
                    b[a] = true;
                    //把数据记录到二维数组中
                    data[i / 4][i % 4] = a;
                    //创建一个JLabel对象（管理容器）
                    JLabel jLabel = new JLabel(new ImageIcon("E:\\A_soft\\java" +
                            "\\day16-code\\image\\animal\\animal3\\" + (a + 1) + ".jpg"));
                    //指定位置
                    jLabel.setBounds(105 * (i % 4) + 83, 105 * (i / 4) + 134, 105, 105);
                    //添加边框
                    jLabel.setBorder(new BevelBorder(1));
                    //把管理容器添加到界面中
                    this.getContentPane().add(jLabel);
                    break;
                }
            }
        }
        System.out.println("当前工作目录: " + System.getProperty("user.dir"));
        ImageIcon bg = new ImageIcon("E:\\A_soft\\java\\day16-code\\image\\background.png");
        JLabel background = new JLabel(bg);
        background.setBounds(40,40,508,560);
        this.getContentPane().add(background);

        //把管理容器添加到界面中
        //this.add(jLabel);
    }


    private void initMenu() {
        JMenuBar menu = new JMenuBar();
        //菜单上的两个选项
        JMenu functionJMenu = new JMenu("功能");
        JMenu aboutJMenu = new JMenu("关于我们");
        //选项下面的条目
        JMenuItem menu11 = new JMenuItem("重新游戏");
        JMenuItem menu12 = new JMenuItem("重新登录");
        JMenuItem menu13 = new JMenuItem("关闭游戏");
        JMenuItem menu21 = new JMenuItem("关于我们");
        //添加条目到菜单选项中
        functionJMenu.add(menu11);
        functionJMenu.add(menu12);
        functionJMenu.add(menu13);
        aboutJMenu.add(menu21);
        //添加选项到菜单中
        menu.add(functionJMenu);
        menu.add(aboutJMenu);
        //添加菜单到界面中
        this.setJMenuBar(menu);
    }

    private void initJFrame() {
        //宽高
        this.setSize(603, 680);
        //标题
        this.setTitle("拼图 游戏");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(3);

        //取消默认居中放置
        this.setLayout(null);
    }


}
