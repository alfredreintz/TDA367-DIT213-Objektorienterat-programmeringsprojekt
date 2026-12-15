package se.chalmers.grouop8.pvz.model.towers;

public enum TowerType {
    // Purely functional for game logic.
    ShootingTower(0),

    // Actual Towers
    ProductionTower(50),
    CannonTower(100),
    CrossbowTower(75);

    private final int cost;
    TowerType(int cost) { this.cost = cost; }
    public int getCost() { return cost; }
}
