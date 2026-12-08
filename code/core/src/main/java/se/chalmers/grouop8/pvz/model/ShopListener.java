package se.chalmers.grouop8.pvz.model;

public interface ShopListener {
    public void toggleShop(int column, int row, boolean open);
    public void updateResources(int resourceAmount);
}
