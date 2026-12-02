
package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class kitchenMain {
    public static void main(String[] args)
    {
        DaySales daySales = new DaySales();
       String[] onlineItems = {"Pizza", "Pasta", "Soup", "Sushi"};
         String[] dineInItems = {"Pizza","Pasta","Soup","Burger"};
        
        Counter[] counter = 
        {
            new DineInCounter(dineinItems, daySales),
            new OnlineCounter(onlineItems, daySales)
        };
        
        System.out.println("Day summary");
        int totalRejected = 0;
        for (Counter c : counters) {
            totalRejected = totalRejected+c.getRejected();
            System.out.println(
                c.getName() + ": "+c.getBills()+" bill, "+ c.getRejected()+" rejected Rs. "+c.getAmount()
);
        }

        System.out.println("Total bills: "+ daySales.getBillCount());
        System.out.println("Rejected: " +totalRejected);
        System.out.println("Day total: Rs. " +daySales.getTotal());
    }
}
