package Service;

import Payment.*;
import Process.*;

public class RefundService implements RefundProcessor {
    private final Refund refundMethod;

    public RefundService(Refund refundMethod) {
        this.refundMethod = refundMethod;
    }

    public void processRefund(double amount) {
        refundMethod.refund(amount);
    }
}