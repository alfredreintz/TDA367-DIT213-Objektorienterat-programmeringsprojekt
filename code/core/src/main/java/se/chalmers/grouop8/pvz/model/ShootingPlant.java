package se.chalmers.grouop8.pvz.model;

public class ShootingPlant extends Plant {
    private final float shootCooldown = 1.5f;
    private float shootTimer = 0f;

    private final int cost = 100;
    private int health = 100;

    public ShootingPlant(int column, int row) {
        super(column, row);
    }

    @Override
    public void update(float delta) {
        shootTimer += delta;
        if (shootTimer >= shootCooldown) {
            shootTimer -= shootCooldown;
            // TODO: Spawn bullet
        }
    }


    public int getCost() {
        return cost;
    }

    public int getHealth() {
        return health;
    }

    public void removeHealth(int damage) {
        health -= damage;
        if (health <= 0) {
            // TODO: Remove from garden, when factory exists.
        }
    }
}
