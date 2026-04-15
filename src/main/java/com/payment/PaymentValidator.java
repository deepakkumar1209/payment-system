package com.payment;

public class PaymentValidator {

    public boolean isValidAmount(double amount) {
        return amount > 0;
    }

    public boolean isValidPaymentId(String id) {
        return id != null && !id.isEmpty();
    }
}