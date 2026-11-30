package se.chalmers.grouop8.pvz.model.monsters;

// Basic documentation, this comment is to highlight that it is subject to change and adaption

import com.badlogic.gdx.math.Rectangle;

/**
 * Abstract class for monsters to extend from.
 *
 * <p>
 * Each monster requires a health value, an attack damage value and a movement speed value as basics
 * </p>
 *
 */
public abstract class Enemy {
    private float Y; // Y-coordinate
    private float X; // X-coordinate
    // TODO: Doublecheck if protected is right here
    protected Rectangle colRect; // Collision rectangle, not in constructor as it is supposed to be a constant for the inheritors

    public Enemy(float X, float Y) {
        this.X = X;
        this.Y = Y;
    }

    // Whatever attack the zombie should have, not strictly tied to direct plant interaction/collision for every zombie so no assumptions yet
    public void attack() {}
    
    public void update(float delta) {}

    public float getY() {
        return Y;
    }

    public float getX() {
        return X;
    }

    public void setX(float newPos) {
        this.X = newPos;
    }

    public void setY(float newPos) {
        this.Y = newPos;
    }

    public void setMovementSpeed(float newMovementSpeed) {
        // TODO: Implement appropriate abstract body
    }

    // shapeRenderer.rect((float)(enemy.getX()), (float)(enemy.getY() + 0.25f), 0.4f, 0.5f);
    public Rectangle getHitbox() {
        return colRect;
    }
}
