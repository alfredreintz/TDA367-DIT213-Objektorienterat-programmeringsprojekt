package se.chalmers.grouop8.pvz.model.plants;

public class ShootingTower extends Tower {
    private final float shootCooldown = 1.5f;
    private float shootTimer = 0f;
    private boolean shootingAllowed = false;

    private final int cost = 100;

    private TowerType towerType;
    private ProjectileFactory projectileFactory;

    public ShootingTower(float row, float column, int health) {
        super(row, column, health);
        towerType = TowerType.ShootingTower;
        projectileFactory = new ProjectileFactory();
    }

    @Override
    public void update(float delta) {
        shootTimer += delta;
        if (shootingAllowed && shootTimer >= shootCooldown) {
            shootTimer -= shootCooldown;
            Projectile newBullet = projectileFactory.createProjectile(ProjectileType.Bullet, getRow(), getColumn());
            addProjectile(newBullet);
        }
    }

    public int getCost() {
        return cost;
    }

    public TowerType getType() { return towerType;}

    public void allowShooting() {shootingAllowed = true;}

    public void disallowShooting() {shootingAllowed = false;}
}
