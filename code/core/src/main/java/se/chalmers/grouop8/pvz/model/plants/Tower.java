package se.chalmers.grouop8.pvz.model.plants;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import se.chalmers.grouop8.pvz.model.Positionable;
import se.chalmers.grouop8.pvz.model.TowerDeathEvent;
import se.chalmers.grouop8.pvz.model.TowerDeathListener;

import java.util.ArrayList;

public abstract class Tower extends Positionable implements Purchaseable, HasType {
    private float health;

    private boolean dead = false;
    private final ArrayList<TowerDeathListener> deathListeners = new ArrayList<>();

    private Rectangle hitBox;
    private Rectangle targetHitBox;

    private ArrayList<Projectile> projectileList = new ArrayList<>();

    public Tower(float column, float row, int health) {
        super(column, row);

        this.health = health;

        hitBox = new Rectangle(column + 0.25f, row + 0.25f, 0.5f, 0.5f);
        targetHitBox = new Rectangle(column + 0.25f, row + 0.25f, 8f - column, 0.5f);
    }

    public void update(float delta) {
    }

    public void updateBullets(float delta) {
        for (Projectile proj : projectileList) {
            proj.update(delta);
        }
    }

    public Rectangle getHitBox() {
        return hitBox;
    }

    public Rectangle getTargetHitBox() {
        return targetHitBox;
    }

    public boolean hasProjectile() {
        if (projectileList.isEmpty()) {
            return false;
        } else {
            return true;
        }
    }

    public void addProjectile(Projectile proj) {
        projectileList.add(proj);
    }

    public void removeProjectile(Projectile proj) {projectileList.remove(proj);}

    public ArrayList<Projectile> getProjectiles() {
        return projectileList;
    }

    public boolean isDead() {
        return dead;
    }

    public void addDeathListener(TowerDeathListener listener) {
        deathListeners.add(listener);
    }

    public void removeDeathListener(TowerDeathListener listener) {
        deathListeners.remove(listener);
    }

    /**
     * Notifies the listeners (the garden) about the plants death and that it should be removed
     */
    public void die() {
        if (dead) {
            return;
        }

        dead = true;

        TowerDeathEvent event = new TowerDeathEvent(this);
        for (TowerDeathListener listener : new ArrayList<>(deathListeners)) {
            listener.onPlantDeath(event);
        }

        deathListeners.clear();
    }

    /**
     * Simply removes health from the plant, if it "dies" it triggers the die() function.
     *
     * @param damage how much damage the plant should take
     */
    public void removeHealth(float damage) {
        if (health <= 0 || dead) {
            return;
        }

        health -= damage;

        if (health <= 0) {
            health = 0;
            die();
        }
    }
}
