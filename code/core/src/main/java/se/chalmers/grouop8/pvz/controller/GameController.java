package se.chalmers.grouop8.pvz.controller;

import se.chalmers.grouop8.pvz.model.Plant;

public class GameController {
    private final Plant plant;

    public GameController(Plant plant){
        this.plant = plant;
    }

    public void update(float delta){
        plant.update(delta);
    }
}
