package se.chalmers.grouop8.pvz.model.plants;

public class ProjectileFactory {
    private float damage = 10f;
    private float moveSpeed = 2f;

    /**
     * Creates projectiles for parent tower classes.
     *
     * @param type type of projectile
     * @param row position on the grid
     * @param column position on the grid
     * @return
     */
    public Projectile createProjectile(ProjectileType type, float column, float row) {
        switch(type) {
            case Bullet:
                return new Bullet(column, row, damage, moveSpeed);
            default:
                throw new IllegalArgumentException("This is not a correct projectile type");
        }
    }
}
