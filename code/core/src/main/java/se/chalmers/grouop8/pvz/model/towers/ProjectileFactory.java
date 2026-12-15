package se.chalmers.grouop8.pvz.model.towers;

public class ProjectileFactory {
    private static float normalDamage = 10f;
    private static float highDamage = 20f;

    private static float normalMoveSpeed = 2f;

    /**
     * Creates projectiles for parent tower classes.
     *
     * @param type type of projectile
     * @param row position on the grid
     * @param column position on the grid
     * @return
     */
    public static Projectile createProjectile(ProjectileType type, float column, float row) {
        switch(type) {
            case Arrow:
                return new Arrow(column, row, normalDamage, normalMoveSpeed);
            case Cannonball:
                return new Cannonball(column, row, highDamage, normalMoveSpeed);
            default:
                throw new IllegalArgumentException("This is not a correct projectile type");
        }
    }
}
