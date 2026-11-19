package se.chalmers.grouop8.pvz.model.garden;

import se.chalmers.grouop8.pvz.model.plants.Plant;

public class PlantDeathEvent {
    private final Plant plant;

    public PlantDeathEvent(Plant plant) {
        this.plant = plant;
    }

    public Plant getPlant() {
        return plant;
    }
}
