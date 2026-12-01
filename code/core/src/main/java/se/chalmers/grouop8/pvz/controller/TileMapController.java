package se.chalmers.grouop8.pvz.controller;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.model.Player;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.plants.ShootingTower;
import se.chalmers.grouop8.pvz.model.plants.TowerFactory;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

public class TileMapController extends InputAdapter {
    private final Viewport viewport;
    private final Vector2 mouseVec;

    private float mouseX;
    private float mouseY;

    private TileMap tileMap;
    private Player player;
    private ShootingTower shootingTower;


    public TileMapController(Viewport viewport, TileMap tileMap, Player player){
        this.viewport = viewport;
        this.mouseVec = new Vector2();
        this.tileMap = tileMap;
        this.player = player;
        this.shootingTower = new ShootingTower(0,0, 0);
    }

    /**
     *
     * @param screenX
     * @param screenY
     * @param pointer
     * @param button
     * @returns true if left click has been pressed, otherwise false
     */
    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (button == Input.Buttons.LEFT){
            mouseVec.set(screenX, screenY);
            viewport.unproject(mouseVec);

            mouseX = mouseVec.x;
            mouseY = mouseVec.y;

            if (mouseX > 0 && mouseY > 0 && mouseX < ModelConfig.WIDTH_COLUMNS && mouseY < ModelConfig.SPAWN_HEIGHT_COLUMNS){
                // flooredCoordinates[0] represents X, flooredCoordinates[1] represents Y
                Integer[] flooredCoordinates = tileMap.findTile(mouseX,mouseY);
                int mouseIntX = flooredCoordinates[0];
                int mouseIntY = flooredCoordinates[1];

                // Gör genom att först kolla om ett turret går att sätta ner, sedan dra pengarna istället
                if (player.getResources() >= shootingTower.getCost()){
                    if (tileMap.placeTower(mouseIntX, mouseIntY, TowerFactory.CreateTower(TowerType.ShootingTower, mouseIntX, mouseIntY))) {
                        player.removeResources(shootingTower.getCost());
                    }
                }
            }
            return true;
        }
        return false;
    }
}
