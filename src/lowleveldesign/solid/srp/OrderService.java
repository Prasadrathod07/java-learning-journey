package lowleveldesign.solid.srp;

// here is 3 method but all method are on single service or order service
// Business rule should be same


public class OrderService {
    public void createOrder(){
        System.out.println("Order Created");
    }

    public void cancleOrder(){
        System.out.println("Order cancled");
    }

    public void updateOrder(){
        System.out.println("Update modified");
    }
}
