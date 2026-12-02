package kitchen.model;

public class DineInCounter extends Counter {

    public DineInCounter(String itemnames[], DaySales sales) {

        super("Dine-in", itemnames, sales);
    }

    int extraCharge() {
        return 20;
    }
}