package se.chalmers.grouop8.pvz.model.garden;

import se.chalmers.grouop8.pvz.model.plants.Tower;

public class TowerDeathEvent {
    private final Tower tower;

    public TowerDeathEvent(Tower tower) {
        this.tower = tower;
    }

    public Tower getPlant() {
        return tower;
    }
}
