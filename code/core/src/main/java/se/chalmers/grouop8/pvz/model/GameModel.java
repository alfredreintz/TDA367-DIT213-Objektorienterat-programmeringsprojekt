package se.chalmers.grouop8.pvz.model;

import com.badlogic.gdx.Gdx;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.plants.ShootingTower;
import se.chalmers.grouop8.pvz.model.plants.Tower;
import se.chalmers.grouop8.pvz.model.plants.TowerFactory;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

public class GameModel {
    Player player;
    TileMap tileMap;

    public void create(){
        player = new Player(0);
        tileMap = new TileMap(8, 6);
        tileMap.create();
    }

    public TileMap getTileMap() {
        System.out.println(tileMap);
        return tileMap;
    }

    public Player getPlayer(){
        return player;
    }

    public void update(){
        player.update(Gdx.graphics.getDeltaTime());
    }
}
