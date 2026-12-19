package com.pvz.plantsvszombies.bullet;

public class Pea extends Bullet {
    public Pea(double x,int row){
        super(x,row,1,20,20);
    }
    @Override
    public void act(){
        move();
    }
}
