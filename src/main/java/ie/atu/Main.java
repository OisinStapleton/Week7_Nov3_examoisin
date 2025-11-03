package ie.atu;
import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Order>orders = new ArrayList<>();



        while()
        System.out.println("Please enter orderID: ");
        String orderID = scan.nextLine().trim();
        System.out.println("Please enter customerName: ");
        String customerName = scan.nextLine().trim();
        System.out.println("Please enter name of product: ");
        String productName = scan.nextLine().trim();

        Order order = new Order(orderID,customerName,productName);

    }
    System.out.println("Would you like to run application again?: ");
}

