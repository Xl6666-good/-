package com.sxt.obj;

import com.sxt.util.BackGround;
import com.sxt.util.StaticValue;

import java.awt.image.BufferedImage;

public class Hero implements Runnable{
//用于表示坐标
    private int x;
    private int y;
    //用于表示当前状态
    private String status;
    //用于显示当前状态对应的图像
    private BufferedImage show=null;
    //定义一个背景对象
    private BackGround backGround=new BackGround();
    //用来实现马里奥动作
    private Thread thread=null;
    //表示马里奥的移动速度
    private int xSpeed;
    //表示马里奥的跳跃速度
    private int ySpeed;
    //定义一个索引
    private int index;
    //表示马里奥的方向
    private boolean face_to=true;
    //表示马里奥上升时的时间
    private int upTime=0;
    //表示马里奥是否走到城堡门口
    private boolean isOK;
    //记录马里奥是否死亡
    private boolean isDeath=false;
    public Hero(){
    }
    public Hero(int x, int y) {
        this.x = x;
        this.y = y;
        show= StaticValue.stand_R;
        this.status="stand--right";
        thread=new Thread(this);
        thread.start();
    }
    //马里奥向左移动
    public void leftMove(){
//改变速度
        xSpeed=-5;
        //判断马里奥是否碰到旗子
        if(backGround.isReach()){
            xSpeed=0;
        }
        //判断马里奥是否位于空中
        if(status.indexOf("jump")!=-1){
            status="jump--left";
        }else{
            status="move--left";
        }
    }
    //马里奥向右移动
    public void rightMove(){
//改变速度
        xSpeed=5;
        //判断马里奥是否碰到旗子
        if(backGround.isReach()){
            xSpeed=0;
        }
        //判断马里奥是否位于空中
        if(status.indexOf("jump")!=-1){
            status="jump--right";
        }else{
            status="move--right";
        }
    }
    //马里奥向左停止
    public void leftStop(){
//改变速度
        xSpeed=0;
        //判断马里奥是否位于空中
        if(status.indexOf("jump")!=-1){
            status="jump--left";
        }else{
            status="stop--left";
        }
    }
    //马里奥向右停止
    public void rightStop(){
//改变速度
        xSpeed=0;
        //判断马里奥是否位于空中
        if(status.indexOf("jump")!=-1){
            status="jump--right";
        }else{
            status="stop--right";
        }
    }
    //马里奥的跳跃方法
    public void jump(){
        if(status.indexOf("jump")==-1){
            if(status.indexOf("left")!=-1) {
                status = "jump--left";
            }else{
                status="jump--right";
            }
            ySpeed=-10;
            upTime=7;
        }
        if(backGround.isReach()){
            ySpeed=0;
        }
    }
    //马里奥下落的方法
    public void fall(){
        if (status.indexOf("left")!=-1) {
            status="jump--left";
        }else{
            status="jump--right";
        }
        ySpeed=10;
    }
    //马里奥死亡
    public void death(){
        isDeath=true;
        System.out.print("死");
    }
    @Override
    public void run() {
        while(true){
            boolean onObstacle=false;//障碍物
            //判断向右走
            boolean canRight=true;
            //判断向左走
            boolean canLeft=true;
            //判断马里奥是否到达旗子位置
            if(backGround.isFlag()&&this.x>=500){
                this.backGround.setReach(true);
                //判断是否下落
                if(this.backGround.isBase()){
                    status="move--right";
                    if(x<690){
                        x+=5;
                    }else{
                        isOK=true;
                    }
                }else{
                    if(y<395){
                        xSpeed=0;
                        this.y+=5;
                        status="jump--right";
                    }
                    if(y>395){
                        this.y=395;
                        status="stop--right";
                    }
                }
            }
            //判断马里奥是否碰到敌人死亡或踩死敌人
            for(int i=0;i<backGround.getEnemyList().size();i++){
                Enemy e=backGround.getEnemyList().get(i);
                //检测马里奥是否踩到敌人
                if(e.getY()==this.y+20&&(e.getX()-25<=this.x&&e.getX()+35>=this.x)){
                    if(e.getType()==1){
                        e.death();
                        upTime=3;
                        ySpeed=-10;
                    }else if(e.getType()==2){
                        death();
                    }
                }
                //检测马里奥是否碰撞敌人
                if((e.getX()+35>this.x&&e.getX()-25<this.x)&&(e.getY()+35>this.y&&e.getY()-20<this.y)){
                    death();
                }
            }
            //遍历所有障碍物
            for(int i=0;i<backGround.getObstacleList().size();i++){
                Obstacle ob=backGround.getObstacleList().get(i);
                //判断是否在障碍物上
                if(ob.getY()==this.y+25&&(ob.getX()>this.x-30&&ob.getX()<this.x+25)){
                    onObstacle=true;
                }
                //判断是否顶到砖块
                if((ob.getY()>=this.y-30&&ob.getY()<=this.y-20)&&(ob.getX()>this.x-30&&ob.getX()<this.x+25)){
                    if(ob.getType()==0){
                        backGround.getObstacleList().remove(ob);
                    }
                    upTime=0;
                }
                //判断向右走
                if(ob.getX()==this.x+25&&(ob.getY()>this.y-30&&ob.getY()<this.y+25)){
                    canRight=false;
                }
                //判断向左走
                if(ob.getX()==this.x-30&&(ob.getY()>this.y-30&&ob.getY()<this.y+25)){
                    canLeft=false;
                }

            }
            if(onObstacle&upTime==0){
                if ((status.indexOf("left")!=-1)){
                    if(xSpeed!=0){
                        status="move--left";
                    }else{
                        status="stop--left";
                    }
                }else{
                    if(xSpeed!=0){
                        status="move--right";
                    }else{
                        status="stop--right";
                    }
                }
            }else{
                if(upTime!=0){
                    upTime--;
                }else {
                    fall();
                }
                y+=ySpeed;
            }
            if((canLeft&&xSpeed<0)||(canRight&&xSpeed>0)) {
                x += xSpeed;
                //判断马里奥是否到达最左边
                if(x<0){
                    x=0;}
            }
            //判断马里奥是否是移动状态
            if(status.contains("move")){
                index=index==0?1:0;
            }
            //判断是否向左移动
            if("move--left".equals(status)){
                show=StaticValue.run_L.get(index);
            }
            //判断是否向右运动
            if("move--right".equals(status)){
                show=StaticValue.run_R.get(index);
            }
            //判断是否向左停止
            if("stop--left".equals(status)){
                show=StaticValue.stand_L;
            }
            //判断是否向右停止
            if("stop--right".equals(status)){
                show=StaticValue.stand_R;
            }
            //判断是否向左跳跃
            if("jump--left".equals(status)){
                show=StaticValue.jump_L;
            }
            //判断是否向右跳跃
            if("jump--right".equals(status)){
                show=StaticValue.jump_R;
            }
            try {
                Thread.sleep(50);
            }catch (InterruptedException e){
                e.printStackTrace();;
            }
        }
    }


    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getIndex() {
        return index;
    }

    public boolean isFace_to() {
        return face_to;
    }

    public String getStatus() {
        return status;
    }

    public BufferedImage getShow() {
        return show;
    }

    public BackGround getBackGround() {
        return backGround;
    }

    public Thread getThread() {
        return thread;
    }

    public int getxSpeed() {
        return xSpeed;
    }

    public void setxSpeed(int xSpeed) {
        this.xSpeed = xSpeed;
    }

    public int getySpeed() {
        return ySpeed;
    }

    public void setySpeed(int ySpeed) {
        this.ySpeed = ySpeed;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void setFace_to(boolean face_to) {
        this.face_to = face_to;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setShow(BufferedImage show) {
        this.show = show;
    }

    public void setBackGround(BackGround backGround) {
        this.backGround = backGround;
    }

    public boolean isOK() {
        return isOK;
    }

    public void setOK(boolean OK) {
        isOK = OK;
    }

    public int getUpTime() {
        return upTime;
    }

    public void setUpTime(int upTime) {
        this.upTime = upTime;
    }

    public boolean isDeath() {
        return isDeath;
    }

    public void setDeath(boolean death) {
        isDeath = death;
    }
}
