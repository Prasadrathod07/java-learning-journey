package lowleveldesign.solid.ocp;
//Open Close Principle - for adding new thing we dont have to change the existing code

public interface PaymentServices {

    void processPayment();




        //following is the wrong approach and that issue solving OCP

//        if(type.equals("UPI")){
//            System.out.println("Process UPI payment");
//        } else if (type.equals("CC")) {
//            System.out.println("Process CC payment");
//        } else if (type.equals("NetBanking")) {
//            System.out.println("Process NetBanking Payment");
//        }


}
