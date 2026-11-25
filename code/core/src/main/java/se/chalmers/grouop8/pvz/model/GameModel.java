package se.chalmers.grouop8.pvz.model;

import com.badlogic.gdx.Gdx;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.plants.ShootingTower;
import se.chalmers.grouop8.pvz.model.plants.Tower;
import se.chalmers.grouop8.pvz.model.plants.TowerFactory;
import se.chalmers.grouop8.pvz.model.plants.TowerType;
import se.chalmers.grouop8.pvz.model.garden.Garden;

public class GameModel {
    Player player;
    TileMap tileMap;
    Garden garden;

    public GameModel(int columns, int rows) {
        garden = new Garden(columns, rows);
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

    public void update() {
        float delta = Gdx.graphics.getDeltaTime();
        player.update(delta);
        garden.update(delta);
    }

    public Garden getGarden() {
        return garden;
    }
}
