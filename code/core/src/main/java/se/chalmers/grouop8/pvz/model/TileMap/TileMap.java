package se.chalmers.grouop8.pvz.model.TileMap;

import se.chalmers.grouop8.pvz.model.plants.Tower;

import java.util.HashMap;

public class TileMap {

    private HashMap<Integer[],Tower> tiles;
    private int rows;
    private int columns;


    public TileMap(int columns, int rows){
        this.columns = columns;
        this.rows = rows;
    }

    public HashMap<Integer[], Tower> getTiles() {
        return tiles;
    }


    /**
     *
     * The create method, which initializes the grid
     *
     *
     */
    public void create(){
        tiles = new HashMap<>();

        for (int i = 0; i < columns; i++){
            for (int j = 0; j < rows; j++){
                tiles.put(new Integer[]{i,j}, null);
            }
        }
    }

    /**
     * Maps coordinates to a tile
     * @param coords is the normalized coordinates for a tile
     * @return null if no tower is in the tile, return Tower otherwise
     */
    public Tower getTileValue(Integer[] coords) {
        return tiles.get(coords);
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    /**
     * Put a Tower object into the tiles hashmap
     * @param coords is the normalized coordinates for the tile
     * @param tower is the tower to be placed in the tile
     * @return true if a tower was put in the tile, otherwise it is already occupied, return false
     */
    public boolean placeTower(Integer[] coords, Tower tower) {
        System.out.println(tiles.get(coords));
        if (tiles.get(coords) != null) {
            System.out.println(tiles.get(coords));
            return false;
        }
        tiles.put(coords, tower);
        return true;
    }

    /**
     * Remove a tower from a tile, i.e. set the value to null
     * @param coords is the normalized coordinates for the tile
     */
    public void removeTower(Integer[] coords) {
        tiles.put(coords, null);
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
