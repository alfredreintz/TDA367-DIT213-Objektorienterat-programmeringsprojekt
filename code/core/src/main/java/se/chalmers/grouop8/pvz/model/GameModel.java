package se.chalmers.grouop8.pvz.model;

import com.badlogic.gdx.Gdx;

public class GameModel {
    Player player;

    public void create(){
        player = new Player(0);
    }

    public void update(){
        player.update(Gdx.graphics.getDeltaTime());
    }
}
