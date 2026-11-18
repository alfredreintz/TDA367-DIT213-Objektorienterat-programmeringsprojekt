package se.chalmers.grouop8.pvz.model;

public interface Killable {
    int getHealth();

    void removeHealth(int damage);
}
