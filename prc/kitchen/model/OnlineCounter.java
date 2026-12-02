package kitchen.model;

public class OnlineCounter extends Counter {

    public OnlineCounter(String itemnames[], DaySales sales) {

        super("Online", itemnames, sales);
    }

    int extraCharge() {
        return 40;
    }
}