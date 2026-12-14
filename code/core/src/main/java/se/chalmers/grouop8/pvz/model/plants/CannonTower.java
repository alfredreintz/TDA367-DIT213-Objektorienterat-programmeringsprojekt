package se.chalmers.grouop8.pvz.model.plants;

public class CannonTower extends ShootingTower {
    public CannonTower(float column, float row, int health) {
        super(column, row, health, 2.5f, ProjectileType.Cannonball);
    }
}
