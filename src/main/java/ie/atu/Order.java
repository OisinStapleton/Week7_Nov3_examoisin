package ie.atu;

public class Order {
    String customerName;
    String orderID;
    String productName;

    Double totalPrice;

    private double price;

    private double quantity;



    public String getCustomerName() {
        return customerName = customerName;
    }

    public String getOrderID(){
        return orderID;
    }

    public String getproductName(){
        return productName;
    }

    public void SetcustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void SetOrderID(String orderID){
        this.orderID = orderID;
    }

    public void SetproductName(String productName){
        this.productName = productName;
    }
}

