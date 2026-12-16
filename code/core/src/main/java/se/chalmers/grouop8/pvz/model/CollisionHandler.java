package se.chalmers.grouop8.pvz.model;

import com.sun.security.jgss.GSSUtil;
import se.chalmers.grouop8.pvz.model.towers.Projectile;
import se.chalmers.grouop8.pvz.model.towers.Tower;
import se.chalmers.grouop8.pvz.model.enemies.Enemy;
import se.chalmers.grouop8.pvz.model.towers.TowerType;

import java.util.ArrayList;
import java.util.List;

public class CollisionHandler {
    /**
     * Handles update logic with collisions
     * Checks if ShootingTowers are allowed to shoot towards enemies and updates projectiles if there are any.
     * @param delta update time
     * @param towers list of all the towers on the board
     * @param enemies list of all the enemies on the board
     */
    public void update(float delta, ArrayList<Tower> towers, List<Enemy> enemies) {
        ArrayList<Tower> towersToUpdate = new ArrayList<>();
        ArrayList<Enemy> enemiesToRemove = new ArrayList<>();
        for (Tower tower : towers) {
            ArrayList<Projectile> projectilesToBeRemoved = new ArrayList<>();

            for (Enemy enemy : enemies) {
                if (enemy.getHitBox().overlaps(tower.getHitBox())) {
                    enemy.attackTower(delta, tower);
                } else {
                    System.out.println(enemy.getHitBox());
                    System.out.println(tower.getHitBox());
                }

                if (tower.getType() == TowerType.ShootingTower && enemy.getHitBox().overlaps(tower.getTargetHitBox()) && !towersToUpdate.contains(tower)) {
                    towersToUpdate.add(tower);
                }

                if (tower.hasProjectile()) {
                    for (Projectile proj : tower.getProjectiles()) {
                        if (proj.getHitBox().overlaps(enemy.getHitBox())) {
                            enemy.removeHealth(proj.getDamage());
                            projectilesToBeRemoved.add(proj);

                            if (enemy.getHealth() <= 0) {
                                enemiesToRemove.add(enemy);
                            }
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

        enemies.removeAll(enemiesToRemove);

        for (Tower tower : towersToUpdate) {
            tower.update(delta);
        }
    }
}
