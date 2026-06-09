package PaymentMethod;

import Payment.Refund;

public class OvoRefund implements Refund {
    public void refund(double amount) {
        System.out.println("Refund " + amount + " ke OVO");
    }
}
