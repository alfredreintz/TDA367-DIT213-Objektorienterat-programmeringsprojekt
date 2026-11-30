package se.chalmers.grouop8.pvz.model.monsters;
import se.chalmers.grouop8.pvz.model.GameModel;
import se.chalmers.grouop8.pvz.model.plants.Tower;

// Basic documentation, this comment is to highlight that it is subject to change and adaption

import com.badlogic.gdx.math.Rectangle;


/**
 * Abstract class for monsters to extend from.
 *
 * <p>
 * Each monster requires a health value, an attack damage value, an attack cooldown value and a movement speed value as basics
 * </p>
 *
 */
public abstract class Enemy {
    private float Y; // Y-coordinate
    private float X; // X-coordinate
    float attackDamage;
    float health;
    float movementSpeed;
    float attackCooldown;
    // TODO: Doublecheck if protected is right here
    protected Rectangle colRect; // Collision rectangle, not in constructor as it is supposed to be a constant for the inheritors

    public Enemy(float X, float Y) {
        this.X = X;
        this.Y = Y;
    }

    public abstract void attackTower(float delta, Tower tower);

    public abstract void update(float delta);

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
    
    public void setAttackDamage(float newAttackDamage) {
        attackDamage = newAttackDamage;
    }

    public void setMovementSpeed(float newMovementSpeed) {
        movementSpeed = newMovementSpeed;
    }

    public Rectangle getHitBox() {
        return colRect;
    }

    public float getAttackDamage() {
        return attackDamage;
    }

    public float getMovementSpeed() {
        return movementSpeed;
    }

    public float getHealth() {
        return health;
    }

    public void removeHealth(float damage) {
        this.health -= damage;
    }

    /**
    * Method enabling enemies to do tilechecks, getting information about specific tiles based on XY-coordinates
    * 
    * @param xPos Tile X-coordinate
    * @param yPos Tile Y-coordinate
    */
    public Tower tileCheck(float xPos, float yPos) {
        Tower tileInfo = GameModel.getTileMap().getTileValue((int)Math.floor(xPos), (int)Math.floor(yPos));
        return tileInfo;
    }

}
