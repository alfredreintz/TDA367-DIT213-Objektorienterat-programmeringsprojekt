package se.chalmers.grouop8.pvz.model;

public abstract class Plant implements Purchaseable, Killable {
    private final float column;
    private final float row;

    public Plant(int column, int row) {
        this.column = column;
        this.row = row;
    }

    public void update(float delta) {}

    public float getRow() {
        return row;
    }

    public float getColumn() {
        return column;
    }
}
