package com.pvz.plantsvszombies.root;

import lombok.Getter;

@Getter
public abstract class GameObject {
    protected double x;
    protected int row;
    protected int health;
    protected boolean isAlive;
    protected GameObject(double x,int row,int health){
        this.x=x;
        this.row=row;
        this.health=health;
        this.isAlive=true;
    }
    public abstract void act();
    public void takeDamage(int damage){
        if(isAlive){
            health-=damage;
            if(health<=0){
                isAlive=false;
            }
        }
    }

    //直接伤害通道，防止回响伤害造成死循环等
    public final void deHealth(int damage){
        if(isAlive){
            health-=damage;
            if(health<=0){
                isAlive=false;
            }
        }
    }
    public final void die(){
        isAlive=false;
    }
}
