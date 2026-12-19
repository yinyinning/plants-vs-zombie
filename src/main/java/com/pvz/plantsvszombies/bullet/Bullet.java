package com.pvz.plantsvszombies.bullet;

import com.pvz.plantsvszombies.root.GameObject;
import com.pvz.plantsvszombies.root.Movable;
import lombok.Getter;

@Getter
public abstract class Bullet extends GameObject implements Movable {
    protected double speed;
    protected int damage;
    //子弹中health表示能穿透几次
    protected Bullet(double x,int row,int health,double speed,int damage){
        super(x,row,health);
        this.damage=damage;
        this.speed=speed;
    }
    @Override
    public void move(){
        x+=speed;
    }
}
