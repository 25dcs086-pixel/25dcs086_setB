package kitchen.app;

import kitchen.model.*;

public class Main {

    public static void main(String args[]) {

        DaySales sales = new DaySales();

        String dineitems[] = {"Pizza", "Soup", "Sushi", "Pasta"};
        String onlineitems[] = {"Soup", "Pasta", "Burger", "Pizza"};

        Counter counters[] = new Counter[2];

        counters[0] = new DineInCounter(dineitems, sales);
        counters[1] = new OnlineCounter(onlineitems, sales);

        Thread t1 = new Thread(counters[0]);
        Thread t2 = new Thread(counters[1]);

        t1.start();
        t2.start();

        try {

            t1.join();
            t2.join();

        }
        catch(InterruptedException e) {

            System.out.println(e);
            return;
        }

        int rejected = 0;

        System.out.println(" Daysummary");

        for(int i = 0; i < 2; i++) {

            System.out.println(counters[i].getName() + ": "
            + counters[i].getBills() + " bills, "
            + counters[i].getRejected() + " rejected, Rs. "
            + counters[i].getAmount());

            rejected = rejected + counters[i].getRejected();
        }

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + rejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}