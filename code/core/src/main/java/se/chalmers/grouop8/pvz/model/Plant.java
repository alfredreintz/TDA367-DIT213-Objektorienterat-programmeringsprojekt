package se.chalmers.grouop8.pvz.model;

public class Plant {
    private final float x;
    private final float y;

    public Plant(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void update(float delta) {
        // Animations and gametick logic should be handled here
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }
}
