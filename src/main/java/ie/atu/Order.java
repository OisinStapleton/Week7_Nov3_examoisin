package ie.atu;

public class Order {
    String customerName;
    String orderID;
    String productName;

    public Order(String customerName) {

        this.customerName = customerName;
    }

    public Order (String orderID){
        this.orderID;
    }

    public Order (String productName){
        this.productName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public getOrderID(){
        return orderID;
    }

    public getproductName(){
        return productName;
    }

    public void SetcustomerName() {
        this.customerName = customerName;
    }

    public void SetOrderID(){
        this.orderID = orderID;
    }

    public void SetproductName(){
        this.productName = productName;
    }
}

