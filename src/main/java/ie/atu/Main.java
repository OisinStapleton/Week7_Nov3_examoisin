package ie.atu;
import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Order> orders = new ArrayList<>();

        System.out.println("Would you like to run application?(Y/N): ");
        String ans = scan.nextLine().trim();

        while (!ans.equalsIgnoreCase("N")) {
            System.out.println("Please enter orderID: ");
            String orderID = scan.nextLine().trim();
            System.out.println("Please enter customerName: ");
            String customerName = scan.nextLine().trim();
            System.out.println("Please enter name of product: ");
            String productName = scan.nextLine().trim();
            System.out.println("Please enter product price: ");
            double price = scan.nextInt();
            System.out.println("Please enter quantity needed: ");
            double quantity = scan.nextInt();
            System.out.println("Total price = " + price * quantity);


            Order order = new Order();

        }


    }
}

