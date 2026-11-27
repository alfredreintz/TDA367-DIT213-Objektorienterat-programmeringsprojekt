package se.chalmers.grouop8.pvz.model;

import se.chalmers.grouop8.pvz.model.plants.Projectile;
import se.chalmers.grouop8.pvz.model.plants.Tower;
import se.chalmers.grouop8.pvz.model.monsters.Enemy;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

import java.util.ArrayList;

public class TowerHandler {
    public void update(float delta, ArrayList<Tower> towers, ArrayList<Enemy> monsters) {
        for (Tower tower : towers) {
            for (Enemy monster : monsters) {
                if (monster.getHitBox().overlaps(tower.getHitBox())) {
                    tower.removeHealth(monster.getAttackDamage());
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
