package se.chalmers.grouop8.pvz.model.plants;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class ShootingTower extends Tower {
    private final float shootCooldown = 1.5f;
    private float shootTimer = 0f;

    private final int cost = 75;

    private TowerType towerType;
    private ProjectileFactory projectileFactory;

    public ShootingTower(float column, float row, int health) {
        super(column, row, health);
        towerType = TowerType.ShootingTower;
        projectileFactory = new ProjectileFactory();
    }

    /**
     * Function runs every game tick and counts down a timer until its possible to create a bullet.
     * @param delta update time
     */
    @Override
    public void update(float delta) {
        shootTimer += delta;
        if (shootTimer >= shootCooldown) {
            shootTimer -= shootCooldown;
            Projectile newBullet = projectileFactory.createProjectile(ProjectileType.Bullet, getColumn(), getRow());
            addProjectile(newBullet);
        }
    }

    public int getCost() {
        return cost;
    }

    public TowerType getType() { return towerType;}
}
