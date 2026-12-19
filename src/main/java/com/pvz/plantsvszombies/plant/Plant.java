package com.pvz.plantsvszombies.plant;

import com.pvz.plantsvszombies.root.GameObject;
import lombok.Getter;

@Getter
public abstract class Plant extends GameObject {
    protected int cost;
    protected Plant(double x,int row,int health,int cost){
        super(x,row,health);
        this.cost=cost;
    }
}
