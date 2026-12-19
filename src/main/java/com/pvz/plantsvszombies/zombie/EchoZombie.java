package com.pvz.plantsvszombies.zombie;

import com.pvz.plantsvszombies.root.GameWorld;

import java.util.List;

public class EchoZombie extends Zombie {
    public EchoZombie(double x,int row){
        super(x,row,300,10,20);
    }
    @Override
    public void act(){
        move();
    }
    @Override
    public void takeDamage(int damage){
        int t=damage/5;
        super.takeDamage(t);
        int zombieNumber=0;
        for(List<Zombie> l:GameWorld.GAME_WORLD.getRowListZombies().values()){
            for(Zombie z:l){
                if(z!=this&&z.isAlive())zombieNumber++;
            }
        }
        for(List<Zombie> l:GameWorld.GAME_WORLD.getRowListZombies().values()){
            for(Zombie z:l){
                if(z!=this&&z.isAlive())z.deHealth(t*4/zombieNumber);
            }
        }
    }
}
