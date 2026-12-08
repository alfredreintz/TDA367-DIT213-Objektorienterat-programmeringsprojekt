package se.chalmers.grouop8.pvz.model.TileMap;

public class RenderEntity {
    private float column;
    private float row;
    private RenderType type;
    private String[] renders;

    public RenderEntity(float col, float row, RenderType type, String[] renders) {
        this.column = col;
        this.row = row;
        this.type = type;
        this.renders = renders;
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

    public String[] getRender() {return renders;}
}
