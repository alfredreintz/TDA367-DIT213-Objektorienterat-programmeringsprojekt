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
public abstract class Enemy implements Attacker {
    private float row;
    private float column;

    private Rectangle hitBox;

    private float health = 100f;

    public Enemy(float row, float column) {
        this.row = row;
        this.column = column;

        hitBox = new Rectangle(row + 0.25f, column + 0.25f, 0.5f, 0.5f);
    }

    public void update(float delta) {}

    public float getRow() {
        return row;
    }

    public float getColumn() {
        return column;
    }

    public void setColumn(float newPos) {
        this.column = newPos;
    }

    public void setRow(float newPos) {
        this.row = newPos;
    }

    public void removeHealth(float damage) {
        health -= damage;
    }

    public Rectangle getHitBox() {
        return hitBox;
    }
}
