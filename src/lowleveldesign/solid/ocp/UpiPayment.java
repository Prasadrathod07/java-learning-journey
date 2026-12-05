package lowleveldesign.solid.ocp;

public class UpiPayment implements PaymentServices{
    @Override
    public void processPayment() {
        System.out.println("Processed UPI payment");
    }
}
