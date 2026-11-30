package se.chalmers.grouop8.pvz.model;

import se.chalmers.grouop8.pvz.model.plants.Projectile;
import se.chalmers.grouop8.pvz.model.plants.Tower;
import se.chalmers.grouop8.pvz.model.monsters.Enemy;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

import java.util.ArrayList;
import java.util.List;

public class TowerHandler {
    /**
     * Handles update logic with collisions
     * Checks if ShootingTowers are allowed to shoot towards monsters and updates projectiles if there are any.
     * @param delta update time
     * @param towers list of all the towers on the board
     * @param monsters list of all the monsters on the board
     */
    public void update(float delta, ArrayList<Tower> towers, List<Enemy> monsters) {
        for (Tower tower : towers) {
            for (Enemy monster : monsters) {
                if (monster.getHitBox().overlaps(tower.getHitBox())) {
                    monster.attackTower(delta, tower);
                }

                if (tower.getType() == TowerType.ShootingTower && tower.getTargetHitBox().overlaps(monster.getHitBox())) {
                    tower.update(delta);
                }

                if (tower.hasProjectile()) {
                    for (Projectile proj : tower.getProjectiles()) {
                        if (proj.getHitBox().overlaps(monster.getHitBox())) {
                            monster.removeHealth(proj.getDamage());
                            tower.removeProjectile(proj);
                        }
                    }
                }
            }
            if (tower.getType() == TowerType.ShootingTower && tower.hasProjectile()) {
                tower.updateBullets(delta);
            }

            if (tower.getType() == TowerType.ProductionTower) {
                tower.update(delta);
            }
        }
    }
}
