package kitchen.model;

public abstract class Counter implements Runnable {

    String Countername;
    String itemnames[];
    DaySales sales;

    int billcount = 0;
    int Rejected = 0;
    int Amount = 0;

    Counter(String Countername, String itemnames[], DaySales sales) {

        this.Countername = Countername;
        this.itemnames = itemnames;
        this.sales = sales;
    }

    abstract int extraCharge();

    public void run() {

        for(int i = 0; i < itemnames.length; i++) {

            try {

                int price = Menu.price(itemnames[i]);
                price = price + extraCharge();

                Thread.sleep(50);

                int billno = sales.issueBill(price);

                billcount++;
                Amount = Amount + price;

                System.out.println("B" + String.format("%02d", billno)
                + " " + Countername + " " + itemnames[i]
                + " Rs. " + price);

            }

            catch(ItemUnavailableException e) {

                Rejected++;

                System.out.println(Countername + " rejected: " + e.getMessage());
            }

            catch(InterruptedException e) {

                System.out.println("Thread interrupted");
                return;
            }
        }
    }

    public String getName() {
        return Countername;
    }

    public int getBills() {
        return billcount;
    }

    public int getRejected() {
        return Rejected;
    }

    public int getAmount() {
        return Amount;
    }
}