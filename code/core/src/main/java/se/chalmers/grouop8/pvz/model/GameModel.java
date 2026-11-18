package se.chalmers.grouop8.pvz.model;

public class GameModel {
    Player player;

    public void create(){
        player = new Player(0);
    }

    public void update(){
        player.update(0.25f);
    }
}
