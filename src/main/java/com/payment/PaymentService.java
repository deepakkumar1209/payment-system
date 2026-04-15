package com.payment;

public class PaymentService {

    private PaymentValidator validator = new PaymentValidator();

    public String confirmPayment(Payment payment) {

        if (!validator.isValidPaymentId(payment.getPaymentId())) {
            payment.setStatus("FAILED");
            return "Invalid Payment ID";
        }

        if (!validator.isValidAmount(payment.getAmount())) {
            payment.setStatus("FAILED");
            return "Invalid Amount";
        }

        payment.setStatus("SUCCESS");
        return "Payment Successful";
    }
}