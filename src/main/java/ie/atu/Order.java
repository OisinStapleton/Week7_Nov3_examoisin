package ie.atu;

public class Order {
    String customerName;
    String orderID;
    String productName;

    public Order(String customerName) {

        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void SetcustomerName() {
        this.customerName = customerName;
    }
}

