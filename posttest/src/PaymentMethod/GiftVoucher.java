package PaymentMethod;

import Payment.Pay;

public class GiftVoucher implements Pay {
    public void pay(double amount) {
        System.out.println("Transfer " + amount + " via Bank");
    }
}