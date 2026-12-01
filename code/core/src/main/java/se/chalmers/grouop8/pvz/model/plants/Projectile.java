package se.chalmers.grouop8.pvz.model.plants;

import com.badlogic.gdx.math.Rectangle;
import se.chalmers.grouop8.pvz.model.Positionable;

public abstract class Projectile extends Positionable {
    private Rectangle hitBox;

    private float damage;
    private float moveSpeed;

    public Projectile(float row, float column, float damage, float moveSpeed) {
        super(row, column);

        hitBox = new Rectangle(row + 0.4f, column + 0.4f, 0.15f, 0.15f);

        this.damage = damage;
        this.moveSpeed = moveSpeed;
    }

    public float getDamage() {
        return damage;
    }

    /**
     * Updates the position of the bullet taking the moveSpeed variable into account.
     * @param delta update time
     */
    public void update(float delta) {
        float currentXPos = getRow();
        float newXPos = (currentXPos + moveSpeed * (delta));
        setPos(newXPos, getColumn());
    }

    public Rectangle getHitBox() {
        return hitBox;
    }
}
