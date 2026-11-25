package se.chalmers.grouop8.pvz.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.plants.Tower;
import se.chalmers.grouop8.pvz.model.plants.TowerFactory;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

public class TileMapController extends InputAdapter {
    private final Viewport viewport;
    private final Vector2 mouseVec;

    private float mouseX;
    private float mouseY;

    private TileMap tileMap;


    public TileMapController(Viewport viewport, TileMap tileMap){
        this.viewport = viewport;
        this.mouseVec = new Vector2();
        this.tileMap = tileMap;

    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (button == Input.Buttons.LEFT){
            mouseVec.set(screenX, screenY);
            viewport.unproject(mouseVec);

            mouseX = mouseVec.x;
            mouseY = mouseVec.y;

            // flooredCoordinates[0] represents X, flooredCoordinates[1] represents Y
            Integer[] flooredCoordinates = tileMap.findTile(mouseX,mouseY);
            tileMap.placeTower(flooredCoordinates[0], flooredCoordinates[1], TowerFactory.CreatePlant(TowerType.ShootingPlant, 0, 0));

            return true;
        }
        return false;
    }

    public void update(){
    }

}
