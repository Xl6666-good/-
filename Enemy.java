package com.sxt.obj;

import com.sxt.util.BackGround;
import com.sxt.util.StaticValue;

import java.awt.image.BufferedImage;

public class Enemy implements Runnable{
    //存储当前坐标
    private int x;
    private int y;
    //存储敌人类型
    private int type;
    //存储敌人运动方向
    private boolean face_to=true;
    //用于显示当前敌人的图像
    private BufferedImage show;
    //定义一个背景对象
    private BackGround bg;
    //食人花运动极限
    private int max_up=0;
    private int max_down=0;
    //定义一个线程对象
    private Thread thread=new Thread(this);
    private int image_type=0;
    public Enemy() {
    }

    public Enemy(int x, int y, int type, boolean face_to, BackGround bg) {
        this.x = x;
        this.y = y;
        this.type = type;
        this.face_to = face_to;
        this.bg = bg;
        show= StaticValue.mogu.get(0);
        thread.start();
    }

    public Enemy(int x, int y, int type, boolean face_to, BackGround bg, int max_up, int max_down) {
        this.x = x;
        this.y = y;
        this.type = type;
        this.face_to = face_to;
        this.bg = bg;
        this.max_up = max_up;
        this.max_down = max_down;
        show=StaticValue.flower.get(0);
        thread.start();
    }

    //敌人的死亡方法
    public void death(){
        show=StaticValue.mogu.get(2);
        this.bg.getEnemyList().remove(this);
    }
    @Override
    public void run() {
        while(true){
            //判断是否是蘑菇敌人
            if(type==1){
                if(face_to){
                    this.x-=2;
                }else{
                    this.x+=2;
                }
                image_type=image_type==1?0:1;
                show=StaticValue.mogu.get(image_type);
            }
            //定义两个布尔值
            boolean canLeft=true;
            boolean canRight=true;

            for(int i=0;i<bg.getObstacleList().size();i++){
                Obstacle ob1=bg.getObstacleList().get(i);
                //判断是否可以向左走
                if(ob1.getX()==this.x-36&&(ob1.getY()+65>this.y&&ob1.getY()-35<this.y)){
                    canLeft=false;
                }
                //判断是否可以向右走
                if(ob1.getX()==this.x+36&&(ob1.getY()+65>this.y&&ob1.getY()-35<this.y)){
                    canRight=false;
                }

            }//判断方向
            if(face_to&&!canLeft||this.x==0){
                face_to=false;
            } else if((!face_to)&&(!canRight)||this.x==764) {
                face_to=true;
            }
            //判断是否为食人花敌人
            if(type==2){
                if(face_to){
                    this.y-=2;
                }else{
                    this.y+=2;
                }
                image_type=image_type==1?0:1;
                //判断食人花是否到达极限位置
                if(face_to&&(this.y==max_up)){
                    face_to=false;
                }
                if((!face_to)&&(this.y==max_down)){
                    face_to=true;
                }
                show=StaticValue.flower.get(image_type);
            }
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public boolean isFace_to() {
        return face_to;
    }

    public void setFace_to(boolean face_to) {
        this.face_to = face_to;
    }

    public BufferedImage getShow() {
        return show;
    }

    public void setShow(BufferedImage show) {
        this.show = show;
    }

    public BackGround getBg() {
        return bg;
    }

    public void setBg(BackGround bg) {
        this.bg = bg;
    }

    public int getMax_up() {
        return max_up;
    }

    public void setMax_up(int max_up) {
        this.max_up = max_up;
    }

    public int getMax_down() {
        return max_down;
    }

    public void setMax_down(int max_down) {
        this.max_down = max_down;
    }

    public int getImage_type() {
        return image_type;
    }

    public void setImage_type(int image_type) {
        this.image_type = image_type;
    }
}
