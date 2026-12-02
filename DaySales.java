import java.util.Scanner;
package kitchen.model;


public class ItemUnavailableException extends Exception
 {
    public ItemUnavailableException(String item)
     {
        super(item : + "is not on the Menu.");
    }
}

public final class Menu
 {
    public Menu()
     {
    }

    public static int price(String item) throws ItemUnavailableException
     {
        switch (item) 
        {
            case "Pizza":
                return 300;

            case "Pasta":
                return 250;

            case "Soup":
                return 150; 

            default:
                throw new ItemUnavailableException(item);
        }
    }
}

public class DaySales {
    private int billCount = 0;
    private int total = 0;

    public synchronized int issueBill(int amount) 
    {
        billCount++;
        total = total + amount;
        return billCount;
    }

    public synchronized int getBillCount() 
    {
        return billCount;
    }

    public synchronized int getTotal() 
    {
        return total;
    }
}


public abstract class Counter implements Runnable 
   {
    private final String name;
    private final String[] items;
    private final DaySales daySales;

    private int bills = 0;
    private int rejected = 0;
    private int amount = 0;

    public Counter(String name, String[] items, DaySales daySales)
     {
        this.name = name;
        this.items = items;
        this.daySales = daySales;
    }

}

 public String getName() {
        return name;
    }

    public int getBills() {
        return bills;
    }

    public int getRejected() {
        return rejected;
    }

    public int getAmount() {
        return amount;
    }




public class DineInCounter extends Counter
 {
    public DineInCounter(String[] items,DaySales daySales)
     {
        super("Dine-in",items,daySales);
    }

    @Override
    protected int extraCharge() 
    {
        return 20;
    }
}


public class OnlineCounter extends Counter
{
    public OnlineCounter extends Counter(String[] items,DaySales daySales)
    {
       super(name:"Online",items,daySales);
    }
    @Override
    protected int extraCharge()
    {
        return 40;
    }
  
}




























































