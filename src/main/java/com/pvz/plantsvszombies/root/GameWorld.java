package com.pvz.plantsvszombies.root;

import com.pvz.plantsvszombies.bullet.Bullet;
import com.pvz.plantsvszombies.config.GameConfig;
import com.pvz.plantsvszombies.plant.Plant;
import com.pvz.plantsvszombies.zombie.Zombie;
import lombok.Getter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public enum GameWorld {
    GAME_WORLD;
    private int sunNumber;
    private Map<Integer,List<Bullet>> rowListBullets;
    private Map<Integer,List<Plant>> rowListPlants;
    private Map<Integer,List<Zombie>> rowListZombies;
    GameWorld(){
        sunNumber=100;
        rowListBullets = new HashMap<>();
        rowListPlants = new HashMap<>();
        rowListZombies = new HashMap<>();
        for(int i = 0; i<GameConfig.ROWS; i++){
            rowListBullets.put(i,new ArrayList<>());
            rowListPlants.put(i,new ArrayList<>());
            rowListZombies.put(i,new ArrayList<>());
        }
    }
    public void addBullet(int row,Bullet bullet){
        rowListBullets.get(row).add(bullet);
    }
    public void addPlant(int row,Plant plant){
        rowListPlants.get(row).add(plant);
    }
    public void addZombie(int row,Zombie zombie){
        rowListZombies.get(row).add(zombie);
    }
    public void addSunNumber(int sunNumber){
        this.sunNumber+=sunNumber;
    }
    public void removeDead(){
        for(List<Zombie> zombies : rowListZombies.values()){
            zombies.removeIf(z->!z.isAlive());
        }
        for(List<Bullet> bullets : rowListBullets.values()){
            bullets.removeIf(b->!b.isAlive());
        }
        for(List<Plant> plants : rowListPlants.values()){
            plants.removeIf(p->!p.isAlive());
        }
    }
    public boolean haveZombies(int row){
        return rowListZombies.get(row).size()>0;
    }
    public void checkCollisions(){
        for(int i=0;i<GameConfig.ROWS;i++){
            List<Bullet> bullets = rowListBullets.get(i);
            List<Plant> plants = rowListPlants.get(i);
            List<Zombie> zombies = rowListZombies.get(i);
            for(Bullet bullet:bullets){
                if(bullet.getX()>GameConfig.COLS*GameConfig.CELL_WIDTH){
                    bullet.die();
                    continue;
                }
                for(Zombie zombie:zombies){
                    if(!zombie.isAlive())continue;
                    if(Math.abs(bullet.getX()-zombie.getX())<GameConfig.CELL_WIDTH/2){
                        zombie.takeDamage(bullet.getDamage());
                        bullet.deHealth(1);
                        break;
                    }
                }
            }
        }
    }
}
