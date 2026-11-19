package se.chalmers.grouop8.pvz.model;

// Basic documentation, this comment is to highlight that it is subject to change and adaption
/**
 * Abstract class for monsters to extend from.
 *
 * <p>
 * Each monster requires a health value, an attack damage value and a movement speed value as basics
 * </p>
 *
 */
public abstract class Monster implements Killable {
    private float row;
    private float column;

    public Monster(float row, float column) {
        this.row = row;
        this.column = column;
    }

    // Whatever attack the zombie should have, not strictly tied to direct plant interaction/collision for every zombie so no assumptions yet
    public void attack() {}
    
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
}