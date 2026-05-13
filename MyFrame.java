package com.sxt;

import com.sxt.obj.Enemy;
import com.sxt.obj.Hero;
import com.sxt.obj.Obstacle;
import com.sxt.util.BackGround;
import com.sxt.util.StaticValue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
public class MyFrame extends JFrame implements KeyListener,Runnable {

    private List<BackGround>allBg= new ArrayList<>();//存储当前背景
    private BackGround nowBg = new BackGround();
    //用于双缓存
    private Image offScreenImage = null;
    //马里奥对象
    private Hero hero = new Hero();
    //实现马里奥的移动
    private Thread thread = new Thread(this);

    public MyFrame() {
        //设置窗口大小800*600
        this.setSize(800, 600);
        //设置窗口居中显示
        this.setLocationRelativeTo(null);
        //设置窗口的可见性
        this.setVisible(true);
        //设置窗口上关闭键结束程序
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //设置窗口大小不可变
        this.setResizable(false);
        //向窗口对象添加键盘监听
        this.addKeyListener(this);
        //设置窗口名称
        this.setTitle("马里奥");
        //初始化图片
        StaticValue.init();
        //初始化马里奥
        hero = new Hero(10, 395);
        //创建全部场景
        for (int i = 1; i <= 3; i++) {
            allBg.add(new BackGround(i,i == 3?true:false));
        }
        //将第一个场景设置为当前场景
        nowBg = allBg.get(0);
        hero.setBackGround(nowBg);
        //绘制图像
        repaint();
        thread.start();
    }

    @Override
    public void paint(Graphics g) {
        if (offScreenImage == null) {
            offScreenImage = createImage(800, 600);
        }
        Graphics graphics = offScreenImage.getGraphics();
        graphics.fillRect(0, 0, 800, 600);
        //绘制背景
        graphics.drawImage(nowBg.getBgImage(), 0, 0, this);
        //敌人
        for(Enemy e:nowBg.getEnemyList()){
            graphics.drawImage(e.getShow(),e.getX(),e.getY(),this);
        }
        //绘制障碍物
        for (Obstacle ob : nowBg.getObstacleList()) {
            graphics.drawImage(ob.getShow(), ob.getX(), ob.getY(), this);
        }
        //绘制城堡
        graphics.drawImage(nowBg.getTower(), 620, 270, this);
        //绘制旗杆
        graphics.drawImage(nowBg.getGan(), 500, 220, this);
        //绘制马里奥
        graphics.drawImage(hero.getShow(), hero.getX(), hero.getY(), this);
        //将绘制背景添加到窗口中
        g.drawImage(offScreenImage, 0, 0, this);
    }

    public static void main(String[] args) {
        MyFrame myFrame = new MyFrame();
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    //按下键盘调用
    @Override
    public void keyPressed(KeyEvent e) {

        //向右移动
        if (e.getKeyCode() == 39) {
            hero.rightMove();
        }
        //向左移动
        if (e.getKeyCode() == 37) {
            hero.leftMove();
        }
        //跳跃
        if (e.getKeyCode() == 38) {
            hero.jump();
        }
    }

    //松开键盘调用
    @Override
    public void keyReleased(KeyEvent e) {
//向右停止
        if (e.getKeyCode() == 39) {
            hero.rightStop();
        }
        //向左停止
        if (e.getKeyCode() == 37) {
            hero.leftStop();
        }
    }

    @Override
    public void run() {
        while (true) {
            repaint();
            try {
                Thread.sleep(50);
                //判断马里奥是否到达下一个关
                if (hero.getX() >= 775) {
                    nowBg = allBg.get(nowBg.getSort());
                    hero.setBackGround(nowBg);
                    hero.setX(10);
                    hero.setY(395);
                }
                //判断是否死亡
                if(hero.isDeath()){
                    JOptionPane.showMessageDialog(this,"you death！");
                    System.exit(0);
                }
                //判断是否结束
                if(hero.isOK()){
                   JOptionPane.showMessageDialog(this,"恭喜你成功通关！！撒花！");
                   System.exit(0);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}


