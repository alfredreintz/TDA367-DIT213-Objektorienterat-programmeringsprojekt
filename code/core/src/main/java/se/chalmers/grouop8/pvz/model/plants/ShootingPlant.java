package se.chalmers.grouop8.pvz.model.plants;

public class ShootingPlant extends Plant {
    private final float shootCooldown = 1.5f;
    private float shootTimer = 0f;

    private final int cost = 100;

    public ShootingPlant(int column, int row, int health) {
        super(column, row, health);
    }

    @Override
    public void update(float delta) {
        shootTimer += delta;
        if (shootTimer >= shootCooldown) {
            shootTimer -= shootCooldown;

        }
    }


    public int getCost() {
        return cost;
    }
}
