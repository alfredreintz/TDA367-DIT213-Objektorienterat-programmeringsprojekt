package se.chalmers.grouop8.pvz.model;

import com.badlogic.gdx.Gdx;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.towers.TowerType;

import java.util.ArrayList;

public class GameModel {
    private final Shop shop;
    static TileMap tileMap;

    public GameModel(int columns, int rows) {
        ArrayList<TowerType> towers = new ArrayList<>();

        for (TowerType type : TowerType.values()) {
            if (type != TowerType.ShootingTower) {
                towers.add(type);
            }
        }

        Bank bank = new Bank(100);
        shop = new Shop(towers, bank);
        tileMap = new TileMap(columns, rows, bank);
        tileMap.create();
        GameState.setGameState(MenuStates.MAINMENU);
    }

    public static TileMap getTileMap() {
        return tileMap;
    }

    public Shop getShop(){
        return shop;
    }

    public float getDelta() {
        return Gdx.graphics.getDeltaTime();
    }

    /**
     * Updates every game tick and creates + updates all enemies.
     */
    public void update() {
        float delta = getDelta();
        shop.update(delta);
        tileMap.update(delta);
    }
}
