package se.chalmers.grouop8.pvz.model;

public abstract class Positionable {
    private float row;
    private float column;

    public Positionable(float row, float column) {
        this.row = row;
        this.column = column;
    }

    public float getRow() {
        return row;
    }

    public float getColumn() {
        return column;
    }

    public void setPos(float row, float column) {
        this.row = row;
        this.column = column;
    }
}
