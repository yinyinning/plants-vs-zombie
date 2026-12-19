package com.pvz.plantsvszombies.plant;

import com.pvz.plantsvszombies.root.GameWorld;

public class SlackerSunflower extends Plant {
    public SlackerSunflower(double x,int row){
        super(x,row,100,50);
    }
    @Override
    public void act(){

    }
    @Override
    public void takeDamage(int damage){
        super.takeDamage(damage);
        GameWorld.GAME_WORLD.addSunNumber(25);
    }
}
