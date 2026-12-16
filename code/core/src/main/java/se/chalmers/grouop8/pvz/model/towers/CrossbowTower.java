package se.chalmers.grouop8.pvz.model.towers;

public class CrossbowTower extends ShootingTower {
    public CrossbowTower(float column, float row, int health) {
        super(column, row, health, 1.5f, ProjectileType.Arrow);
    }
}
