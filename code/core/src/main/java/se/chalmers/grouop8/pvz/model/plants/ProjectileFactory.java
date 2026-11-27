package se.chalmers.grouop8.pvz.model.plants;

public class ProjectileFactory {
    private float damage = 10f;
    private float moveSpeed = 30f;

    /**
     * Creates projectiles for parent tower classes.
     *
     * @param type type of projectile
     * @param row position on the grid
     * @param column position on the grid
     * @return
     */
    public Projectile createProjectile(ProjectileType type, float row, float column) {
        switch(type) {
            case Bullet:
                return new Bullet(row, column, damage, moveSpeed);
            default:
                throw new IllegalArgumentException("This is not a correct projectile type");
        }
    }
}
