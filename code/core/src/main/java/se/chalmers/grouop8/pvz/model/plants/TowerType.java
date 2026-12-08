package se.chalmers.grouop8.pvz.model.plants;

public enum TowerType {
    ShootingTower(75),
    ProductionTower(50);

    private final int cost;
    TowerType(int cost) { this.cost = cost; }
    public int getCost() { return cost; }
}
