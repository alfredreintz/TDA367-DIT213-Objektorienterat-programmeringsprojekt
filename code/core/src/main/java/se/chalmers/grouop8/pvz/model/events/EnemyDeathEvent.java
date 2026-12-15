package se.chalmers.grouop8.pvz.model.events;

import se.chalmers.grouop8.pvz.model.enemies.Enemy;

public class EnemyDeathEvent {
    private final Enemy enemy;

    public EnemyDeathEvent(Enemy enemy) {
        this.enemy = enemy;
    }

    public Enemy getEnemy() {
        return enemy;
    }
}
