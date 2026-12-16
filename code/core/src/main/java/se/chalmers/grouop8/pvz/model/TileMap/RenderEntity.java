package se.chalmers.grouop8.pvz.model.TileMap;

public class RenderEntity {
    private final float column;
    private final float row;
    private final RenderType type;
    private final String[] renders;

    /**
     * Creates a wrapper class around the information needing to be sent to the View
     *
     * @param col position
     * @param row position
     * @param type RenderingType
     * @param renders List of addresses to textures
     */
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
