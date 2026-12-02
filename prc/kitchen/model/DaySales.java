package kitchen.model;

public class DaySales {

    private int billcount = 0;
    private int Total = 0;

    public synchronized int issueBill(int amount) {

        billcount++;
        Total = Total + amount;

        return billcount;
    }

    public synchronized int getBillCount() {
        return billcount;
    }

    public synchronized int getTotal() {
        return Total;
    }
}