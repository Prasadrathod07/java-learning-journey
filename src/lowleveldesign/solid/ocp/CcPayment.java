package lowleveldesign.solid.ocp;

public class CcPayment implements PaymentServices{
    @Override
    public void processPayment() {
        System.out.println("CC Payment");
    }

}
