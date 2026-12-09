package se.chalmers.grouop8.pvz.model.plants;

public class CannonTower extends Tower {
    private final float shootCooldown = 2.5f;
    private float shootTimer = 2f;

    private final int cost = 75;

    private TowerType towerType;

    public CannonTower(float column, float row, int health) {
        super(column, row, health);
        towerType = TowerType.ShootingTower;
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
            Projectile newBullet = ProjectileFactory.createProjectile(ProjectileType.Cannonball, getColumn(), getRow());
            addProjectile(newBullet);
        }
    }

    public int getCost() {
        return cost;
    }

    public TowerType getType() { return towerType;}
}
