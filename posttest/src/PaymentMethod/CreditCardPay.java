package PaymentMethod;

import Payment.Pay;

public class CreditCardPay implements Pay {
    public void pay(double amount) {
        System.out.println("Membayar " + amount + " via CreditCard");
    }
}
