package se.chalmers.grouop8.pvz.controller;

public class RenderEntity {
    private float column;
    private float row;
    private RenderType type;

    public RenderEntity(float col, float row, RenderType type) {
        this.column = col;
        this.row = row;
        this.type = type;
    }

    public float getRow() {
        return row;
    }

    public float getColumn() {
        return column;
    }

    public RenderType getType() {
        return type;
    }
}
