package Service;

import Process.*;
import Payment.*;
import Notification.*;

public class OrderService implements OrderProcessor {
    private final Pay paymentMethod;
    private final EmailNotif notif;

    public OrderService(Pay paymentMethod, EmailNotif notif) {
        this.paymentMethod = paymentMethod;
        this.notif = notif;
    }

    public void processOrder(double amount) {
        paymentMethod.pay(amount);
        notif.sendEmail("Pembayaran " + amount + " berhasil");
    }
}
