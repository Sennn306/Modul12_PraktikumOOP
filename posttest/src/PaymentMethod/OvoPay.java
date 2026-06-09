package PaymentMethod;

import Payment.Pay;

public class OvoPay implements Pay {
    public void pay(double amount) {
        System.out.println("Membayar " + amount + " via OVO");
    }
}
