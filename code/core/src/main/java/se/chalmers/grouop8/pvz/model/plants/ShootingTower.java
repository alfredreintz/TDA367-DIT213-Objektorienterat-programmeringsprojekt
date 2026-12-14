package se.chalmers.grouop8.pvz.model.plants;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class ShootingTower extends Tower {
    private final float shootCooldown;
    private float shootTimer = 0f;

    private final TowerType towerType;
    private final ProjectileType projectileType;

    public ShootingTower(float column, float row, int health, float shootCooldown, ProjectileType proj) {
        super(column, row, health);
        towerType = TowerType.ShootingTower;
        this.shootCooldown = shootCooldown;
        projectileType = proj;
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
            Projectile newProj = ProjectileFactory.createProjectile(projectileType, getColumn(), getRow());
            addProjectile(newProj);
        }
    }


    public TowerType getType() { return towerType;}
}
