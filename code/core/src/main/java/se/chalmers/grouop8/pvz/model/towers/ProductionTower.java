package se.chalmers.grouop8.pvz.model.towers;

import se.chalmers.grouop8.pvz.model.events.ResourceProducedEvent;
import se.chalmers.grouop8.pvz.model.events.ResourceProducedListener;

public class ProductionTower extends Tower {
    private final float productionCooldown = 7.5f;
    private float productionTimer = 0f;

    private int productionAmount = 15;

    private TowerType towerType = TowerType.ProductionTower;

    private ResourceProducedListener listener;

    public ProductionTower(float column, float row, int health) {
        super(column, row, health);
    }

    /**
     * Produces a set amount of resources every set production time and sends that to all listeners
     * @param delta Gametick time
     */
    @Override
    public void update(float delta) {
        productionTimer += delta;
        if (productionTimer >= productionCooldown) {
            productionTimer -= productionCooldown;
            listener.onResourceProduced(new ResourceProducedEvent(productionAmount));
        }
    }

    public TowerType getType() {
        return towerType;
    }

    /**
     * Used by the TileMap to set the bank as a listener to whenever this class produces resources
     * @param listener The bank class
     */
    public void setProductionListener(ResourceProducedListener listener) {
        this.listener = listener;
    }
}
