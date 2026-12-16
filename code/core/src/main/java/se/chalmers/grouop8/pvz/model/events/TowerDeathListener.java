package se.chalmers.grouop8.pvz.model.events;

public interface TowerDeathListener {
    void onTowerDestruction(TowerDeathEvent tower);
}
