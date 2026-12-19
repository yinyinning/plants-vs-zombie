package com.pvz.plantsvszombies.plant;

import com.pvz.plantsvszombies.bullet.Bullet;
import com.pvz.plantsvszombies.root.GameWorld;

public abstract class Shooter extends Plant{
    private final int burstNumber;
    private final int burstGap;
    private int burstRemaining;
    private int burstCooldown;
    private final int interval;
    private int cooldown;
    protected Shooter(double x,int row,int health,int cost,int burstNumber,int interval,int burstGap){
        super(x,row,health,cost);
        this.burstNumber=burstNumber;
        this.interval=interval;
        this.burstGap=burstGap;
    }
    @Override
    public void act(){
        if(burstRemaining>0){
            if(burstCooldown>0){
                burstCooldown--;
                return;
            }
            GameWorld.GAME_WORLD.addBullet(row, createBullet());
            burstRemaining--;
            burstCooldown=burstGap;
            return;
        }
        if(cooldown>0){
            cooldown--;
            return;
        }
        burstRemaining=burstNumber;
        burstCooldown=0;
        cooldown=interval;
    }
    protected abstract Bullet createBullet();
}
