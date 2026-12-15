package se.chalmers.grouop8.pvz.model;

import se.chalmers.grouop8.pvz.model.towers.Projectile;
import se.chalmers.grouop8.pvz.model.towers.Tower;
import se.chalmers.grouop8.pvz.model.monsters.Enemy;
import se.chalmers.grouop8.pvz.model.towers.TowerType;

import java.util.ArrayList;
import java.util.List;

public class CollisionHandler {
    /**
     * Handles update logic with collisions
     * Checks if ShootingTowers are allowed to shoot towards monsters and updates projectiles if there are any.
     * @param delta update time
     * @param towers list of all the towers on the board
     * @param monsters list of all the monsters on the board
     */
    public void update(float delta, ArrayList<Tower> towers, List<Enemy> monsters) {
        ArrayList<Tower> towersToUpdate = new ArrayList<>();
        for (Tower tower : towers) {
            ArrayList<Projectile> projectilesToBeRemoved = new ArrayList<>();

            for (Enemy monster : monsters) {
                if (monster.getHitBox().overlaps(tower.getHitBox())) {
                    monster.attackTower(delta, tower);
                }

                if (tower.getType() == TowerType.ShootingTower && monster.getHitBox().overlaps(tower.getTargetHitBox()) && !towersToUpdate.contains(tower)) {
                    towersToUpdate.add(tower);
                }

                if (tower.hasProjectile()) {
                    for (Projectile proj : tower.getProjectiles()) {
                        if (proj.getHitBox().overlaps(monster.getHitBox())) {
                            monster.removeHealth(proj.getDamage());
                            projectilesToBeRemoved.add(proj);
                        }
                    }
                }
            }
            for (Projectile proj : projectilesToBeRemoved) {
                tower.removeProjectile(proj);
            }

            if (tower.getType() == TowerType.ShootingTower && tower.hasProjectile()) {
                tower.updateBullets(delta);
            }

            if (tower.getType() == TowerType.ProductionTower) {
                towersToUpdate.add(tower);
            }
        }
        for (Tower tower : towersToUpdate) {
            tower.update(delta);
        }
    }
}
