package se.chalmers.grouop8.pvz.model.events;

import se.chalmers.grouop8.pvz.model.towers.Tower;

public class TowerDeathEvent {
    private final Tower tower;

    public TowerDeathEvent(Tower tower) {
        this.tower = tower;
    }

    public Tower getTower() {
        return tower;
    }
}
