import Payment.*;
import PaymentMethod.*;
import Process.*;
import Notification.*;
import Service.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Pay creditCardPay = new CreditCardPay();
        Pay ovoPay = new OvoPay();
        Pay bankPay = new BankTransferPay();
        Pay voucherPay = new GiftVoucher();

        Refund creditCardRefund = new CreditCardRefund();
        Refund ovoRefund = new OvoRefund();
        Refund bankRefund = new BankTransferRefund();

        EmailNotif email = new Email();

        OrderProcessor order1 = new OrderService(creditCardPay, email);
        OrderProcessor order2 = new OrderService(ovoPay, email);
        OrderProcessor order3 = new OrderService(bankPay, email);
        OrderProcessor order4 = new OrderService(voucherPay, email);

        RefundProcessor refund1 = new RefundService(creditCardRefund);
        RefundProcessor refund2 = new RefundService(ovoRefund);
        RefundProcessor refund3 = new RefundService(bankRefund);

        System.out.println("=== PROSES ORDER ===");
        order1.processOrder(100000);
        order2.processOrder(50000);
        order3.processOrder(200000);
        order4.processOrder(75000);

        System.out.println("\n=== PROSES REFUND ===");
        refund1.processRefund(100000);
        refund2.processRefund(50000);
        refund3.processRefund(200000);
    }
}
