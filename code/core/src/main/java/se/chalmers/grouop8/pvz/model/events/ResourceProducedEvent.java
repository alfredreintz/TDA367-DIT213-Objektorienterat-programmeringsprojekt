package se.chalmers.grouop8.pvz.model.events;

public class ResourceProducedEvent {
    private final int amount;

    /**
     * This class functions as an observer pattern for the Bank to listen to all resource production sources.
     * @param amount Resources to be added to the bank
     */
    public ResourceProducedEvent(int amount) {
        this.amount = amount;
    }

    public int getAmount() {
        return amount;
    }
}
