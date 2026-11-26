package se.chalmers.grouop8.pvz.model;

import com.badlogic.gdx.Gdx;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.garden.Garden;

public class GameModel {
    Player player;
    TileMap tileMap;

    public GameModel(int columns, int rows) {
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
        tileMap.update(delta);
    }
}
