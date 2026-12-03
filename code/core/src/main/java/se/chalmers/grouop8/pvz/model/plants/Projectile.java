package se.chalmers.grouop8.pvz.model.plants;

import com.badlogic.gdx.math.Rectangle;
import se.chalmers.grouop8.pvz.model.Positionable;

public abstract class Projectile extends Positionable {
    private Rectangle hitBox;

    private float damage;
    private float moveSpeed;

    public Projectile(float column, float row, float damage, float moveSpeed) {
        super(column, row);

        hitBox = new Rectangle(column + 0.4f, row + 0.4f, 0.15f, 0.15f);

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
        float currentXPos = getColumn();
        float newXPos = (currentXPos + moveSpeed * (delta));
        hitBox.setX(newXPos);
        setPos(newXPos, getRow());
    }

    public Rectangle getHitBox() {
        return hitBox;
    }
}
