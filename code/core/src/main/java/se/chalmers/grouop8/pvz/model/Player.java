package se.chalmers.grouop8.pvz.model;

public class Player {
    private int resources;

    public Player(int startingResources){
        resources = startingResources;
    }

    public int getResources(){
        return resources;
    }

    // Both a helper method for the update function, but also
    // perhaps to be used when "selling" plants.
    public void addResources(int addAmount){
        resources += addAmount;
    }
}
