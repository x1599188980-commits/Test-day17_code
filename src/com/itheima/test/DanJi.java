package com.itheima.test;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class DanJi extends JFrame implements MouseListener, KeyListener {
    JButton jtb1 = new JButton("点击");

    public DanJi(){
        this.setSize(603,680);
        this.setTitle("点击按钮");
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        this.setLayout(null);
        this.setDefaultCloseOperation(3);

        jtb1.setBounds(0,0,100,50);
        jtb1.addMouseListener(this);

        this.addKeyListener(this);

        //this.getContentPane().add(jtb1);

        this.setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("点击按钮");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("按下不松");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("松开");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        System.out.println("划入");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        System.out.println("划出");
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("键盘按下不松");
    }

    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println("键盘松开");
        int code = e.getKeyCode();
        if(code == 65){
            System.out.println("A键被松开");
        }
    }
}
