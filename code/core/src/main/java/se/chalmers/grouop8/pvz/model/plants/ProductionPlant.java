package se.chalmers.grouop8.pvz.model.plants;

import se.chalmers.grouop8.pvz.model.Player;

public class ProductionPlant extends Plant {
    private final int cost = 100;

    private final float productionCooldown = 7.5f;
    private float productionTimer = 0f;

    private Player player;

    public ProductionPlant(int column, int row, int health) {
        super(column, row, health);
    }

    public int getCost() {
        return cost;
    }

    @Override
    public void update(float delta) {
        productionTimer += delta;
        if (productionTimer >= productionCooldown) {
            productionTimer -= productionCooldown;

        }
    }
}
