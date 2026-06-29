package Method;
import java.util.*;
public class CoffeShop {
    public static void TotalBill(String name, int cost, int quantity) {
        System.out.println("----Bill----");
        System.out.println("Name: " + name);
        System.out.println("Cost: " + cost);
        System.out.println("Quantity: " + quantity);
        int total = cost*quantity;
        System.out.println("Total bill: " + total);
    }

    public static void main(String[] args) {
        TotalBill("Nestcafe", 15, 5);
    }
}
