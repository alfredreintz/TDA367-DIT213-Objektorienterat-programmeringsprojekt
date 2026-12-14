package se.chalmers.grouop8.pvz.model.plants;

public class ProductionTower extends Tower {
    private final float productionCooldown = 7.5f;
    private float productionTimer = 0f;

    private TowerType towerType = TowerType.ProductionTower;

    public ProductionTower(float column, float row, int health) {
        super(column, row, health);
    }

    @Override
    public void update(float delta) {
        productionTimer += delta;
        if (productionTimer >= productionCooldown) {
            productionTimer -= productionCooldown;

        }
    }

    public TowerType getType() {
        return towerType;
    }
}
