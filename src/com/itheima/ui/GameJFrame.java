package com.itheima.ui;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class GameJFrame extends JFrame implements KeyListener, ActionListener {

    //创建一个二维数组管理数据
    private int[][] data = new int[4][4];
    private int[][] data1 = {{0, 1, 2, 3}, {4, 5, 6, 7}, {8, 9, 10, 11}, {12, 13, 14, 15}};
    int x, y;
    int count = 0;
    String path = "image\\animal\\animal3\\";

    JMenuBar menu = new JMenuBar();
    //菜单上的两个选项
    JMenu functionJMenu = new JMenu("功能");
    JMenu aboutJMenu = new JMenu("关于我们");
    //选项下面的条目
    JMenuItem menu11 = new JMenuItem("重新游戏");
    JMenuItem menu12 = new JMenuItem("重新登录");
    JMenuItem menu13 = new JMenuItem("关闭游戏");
    JMenuItem menu21 = new JMenuItem("关于我们");

    public GameJFrame() {
        //初始化界面
        initJFrame();

        //初始化菜单
        initMenu();

        //初始化图片
        initImage();

        //添加监听
        this.addKeyListener(this);

//        for (int i = 0; i < data.length; i++) {
//            for (int i1 = 0; i1 < data[i].length; i1++) {
//                System.out.print(data[i][i1]+" ");
//            }
//            System.out.println();
//        }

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

        JLabel stepCount = new JLabel("步数：" + count);
        stepCount.setBounds(50, 30, 100, 20);
        this.add(stepCount);

        for (int i = 0; i < 16; i++) {
            while (true) {
                int a = r.nextInt(16);
                if (!b[a]) {
                    b[a] = true;
                    //把数据记录到二维数组中
                    data[i / 4][i % 4] = a;
                    if (data[i / 4][i % 4] == 15) {
                        x = i / 4;
                        y = i % 4;
                    }
                    //创建一个JLabel对象（管理容器）
                    JLabel jLabel = new JLabel(new ImageIcon(path + (a + 1) + ".jpg"));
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
        //System.out.println("当前工作目录: " + System.getProperty("user.dir"));
        ImageIcon bg = new ImageIcon("E:\\A_soft\\java\\day16-code\\image\\background.png");
        JLabel background = new JLabel(bg);
        background.setBounds(40, 40, 508, 560);
        this.getContentPane().add(background);

        //把管理容器添加到界面中
        //this.add(jLabel);
    }

    private void initMenu() {
        //添加条目到菜单选项中
        functionJMenu.add(menu11);
        functionJMenu.add(menu12);
        functionJMenu.add(menu13);
        aboutJMenu.add(menu21);
        //添加选项到菜单中
        menu.add(functionJMenu);
        menu.add(aboutJMenu);
        //绑定事件
        menu11.addActionListener(this);
        menu12.addActionListener(this);
        menu13.addActionListener(this);
        menu21.addActionListener(this);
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

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        //判断所按按键
        int code = e.getKeyCode();
        System.out.println(code);
        if (code == 65) {
            imageChange(data1);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (victory()) {
            //return用法1是返回结果 2是结束方法
            return;
        }
        imageChange(data);
        //对上、下、左、右进行判断
        int code = e.getKeyCode();
        System.out.println(code);
        //左
        if (code == 37) {
            if (y != 0) {
                System.out.println("图片左移");
                count++;
                //更新数组
                data[x][y] = data[x][y - 1];
                data[x][--y] = 15;

                //更新交换后的位置
                imageChange(data);
            }
        }
        //上
        if (code == 38) {
            if (x != 0) {
                System.out.println("图片上移");
                count++;
                //更新数组
                data[x][y] = data[x - 1][y];
                data[--x][y] = 15;

                //更新交换后的位置
                imageChange(data);
            }
        }
        //右
        if (code == 39) {
            if (y != 3) {
                System.out.println("图片右移");
                count++;
                //更新数组
                data[x][y] = data[x][y + 1];
                data[x][++y] = 15;

                //更新交换后的位置
                imageChange(data);
            }
        }
        //下
        if (code == 40) {
            if (x != 3) {
                System.out.println("图片下移");
                count++;
                //更新数组
                data[x][y] = data[x + 1][y];
                data[++x][y] = 15;

                //更新交换后的位置
                imageChange(data);
            }
        }
        if (code == 87) {
            for (int i = 0; i < data.length; i++) {
                for (int i1 = 0; i1 < data[i].length; i1++) {
                    data[i][i1] = data1[i][i1];
                }
            }
            x = 3;
            y = 3;
            //更新交换后的位置
            imageChange(data);
        }

    }

    public void imageChange(int[][] data) {
        //清空原本出现的图片
        this.getContentPane().removeAll();

        boolean isVictory = victory();

        JLabel stepCount = new JLabel("步数：" + count);
        stepCount.setBounds(50, 30, 100, 20);
        this.add(stepCount);

        for (int i = 0; i < data.length; i++) {
            for (int i1 = 0; i1 < data[i].length; i1++) {
                //创建一个JLabel对象（管理容器）
                JLabel jLabel = new JLabel(new ImageIcon("E:\\A_soft\\java" +
                        "\\day16-code\\image\\animal\\animal3\\" + (data[i][i1] + 1) + ".jpg"));
                //指定位置
                jLabel.setBounds(105 * i1 + 83, 105 * i + 134, 105, 105);
                //添加边框
                jLabel.setBorder(new BevelBorder(1));
                //把管理容器添加到界面中
                this.getContentPane().add(jLabel);
            }
        }

        //System.out.println("当前工作目录: " + System.getProperty("user.dir"));
        ImageIcon bg = new ImageIcon("E:\\A_soft\\java\\day16-code\\image\\background.png");
        JLabel background = new JLabel(bg);
        background.setBounds(40, 40, 508, 560);
        this.getContentPane().add(background);

        //界面刷新
        this.getContentPane().repaint();
    }

    public boolean victory() {
        boolean isVictory = true;
        for (int i = 0; i < data.length; i++) {
            for (int i1 = 0; i1 < data[i].length; i1++) {
                if (data[i][i1] != data1[i][i1]) {
                    isVictory = false;
                    break;
                }
            }
        }
        if (isVictory) {
            System.out.println("恭喜你，游戏胜利！");
            //创建一个JLabel对象（管理容器）
            JLabel jLabel = new JLabel(new ImageIcon("E:\\A_soft\\java\\" +
                    "day17-code\\image\\win.png"));

            //指定位置
            jLabel.setBounds(203, 283, 197, 73);


            //把管理容器添加到界面中
            this.getContentPane().add(jLabel);

            //界面刷新
            this.getContentPane().repaint();
        }
        return isVictory;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //获取点击的是哪个菜单
        Object source = e.getSource();
        if (source == menu11) {
            System.out.println("重新开始");
            new GameJFrame();
            this.dispose();
//            this.getContentPane().removeAll();
//            count = 0;
//            initImage();
//            this.getContentPane().repaint();
        } else if (source == menu12) {
            System.out.println("返回主界面");
            this.setVisible(false);
            new LoginJFrame();
        } else if (source == menu13) {
            System.out.println("关闭游戏");
            //this.dispose();
            System.exit(0);
        } else if (source == menu21) {
            System.out.println("关于我们");
            //创建一个弹框对象
            JDialog jDialog = new JDialog();
            //创建一个管理图片的容器
            JLabel jLabel = new JLabel(new ImageIcon("E:\\A_soft\\" +
                    "java\\day17-code\\image\\about.png"));
            jLabel.setBounds(0, 0, 258, 258);
            //把管理图片的容器添加到弹框中
            jDialog.getContentPane().add(jLabel);
            //设置弹框大小
            jDialog.setSize(344,344);
            //设置弹框置顶
            jDialog.setAlwaysOnTop(true);
            //设置弹框位置
            jDialog.setLocationRelativeTo(null);
            //设置弹框不可以拉伸
            jDialog.setResizable(false);
            //弹框不关闭无法操作其他界面
            jDialog.setModal(true);
            //显示弹框
            jDialog.setVisible(true);
        }
    }
}
