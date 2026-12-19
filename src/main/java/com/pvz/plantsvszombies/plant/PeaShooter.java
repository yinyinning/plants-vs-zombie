package com.pvz.plantsvszombies.plant;

import com.pvz.plantsvszombies.bullet.Bullet;
import com.pvz.plantsvszombies.bullet.Pea;
import static com.pvz.plantsvszombies.config.GameConfig.PEA_GAP;
import static com.pvz.plantsvszombies.config.GameConfig.PEA_INTERVAL;

public class PeaShooter extends Shooter{
    public PeaShooter(double x, int row, int cost){
        super(x,row,100,cost, 1,PEA_INTERVAL,PEA_GAP);
    }
    @Override
    protected Bullet createBullet(){
        return new Pea(x,row);
    }
}
