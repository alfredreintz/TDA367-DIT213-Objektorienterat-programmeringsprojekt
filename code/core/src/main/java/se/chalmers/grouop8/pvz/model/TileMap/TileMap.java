package se.chalmers.grouop8.pvz.model.TileMap;

import se.chalmers.grouop8.pvz.model.plants.Tower;

import java.util.HashMap;

public class TileMap {

    private Tower[][] tiles;
    private int rows;
    private int columns;


    public TileMap(int columns, int rows){
        this.columns = columns;
        this.rows = rows;
    }

    public Tower[][] getTiles() {
        return tiles.clone();
    }


    /**
     *
     * The create method, which initializes the grid
     *
     *
     */
    public void create(){
        tiles = new Tower[columns][rows];
    }

    /**
     * Maps coordinates to a tile
     * @param x the first index for the tile matrix
     * @param y the second index for the tile matris
     * @return null if no tower is in the tile, return Tower otherwise
     */
    public Tower getTileValue(int x, int y) {
        return tiles[x][y];
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    /**
     * Put a Tower object into the tiles hashmap
     * @param x the first index for the tile matrix
     * @param y the second index for the tile matris
     * @param tower is the tower to be placed in the tile
     * @return true if a tower was put in the tile, otherwise it is already occupied, return false
     */
    public boolean placeTower(int x, int y, Tower tower) {
        if (tiles[x][y] != null) {
            return false;
        }

        tiles[x][y] = tower;
        return true;
    }

    /**
     * Remove a tower from a tile, i.e. set the value to null
     * @param x the first index for the tile matrix
     * @param y the second index for the tile matris
     */
    public void removeTower(int x, int y) {
        tiles[x][y] = null;
    }

    /**
     * Takes an x and y position and floors it in order to
     * find the corresponding starting x,y value for a tile
     *
     * @param x The x value
     * @param y The y value
     * @return An array of two integers, the floored floats.
     */
    public Integer[] findTile(float x, float y){
        return new Integer[]{(int)(Math.floor(x)), (int)Math.floor(y)};
    }

}
