package PaymentMethod;

import Payment.Refund;

public class BankTransferRefund implements Refund {
    public void refund(double amount) {
        System.out.println("Refund " + amount + " ke rekening Bank");
    }
}
