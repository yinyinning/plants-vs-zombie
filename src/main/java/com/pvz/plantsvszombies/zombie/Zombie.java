package com.pvz.plantsvszombies.zombie;

import com.pvz.plantsvszombies.root.GameObject;
import com.pvz.plantsvszombies.root.Movable;
import lombok.Getter;

@Getter
public abstract class Zombie extends GameObject implements Movable {
    protected double speed;
    protected int attackDamage;
    protected Zombie(double x,int row,int health,double speed,int attackDamage){
        super(x,row,health);
        this.speed=speed;
        this.attackDamage=attackDamage;
    }
    @Override
    public void move(){
        x-=speed;
    }
}
