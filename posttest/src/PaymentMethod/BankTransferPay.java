package PaymentMethod;

import Payment.Pay;

public class BankTransferPay implements Pay {
    public void pay(double amount) {
        System.out.println("Transfer " + amount + " via Bank");
    }
}
