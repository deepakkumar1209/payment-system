package com.payment;

import java.util.UUID;

public class Main {

    public static void main(String[] args) {

        PaymentService service = new PaymentService();

        String paymentId = UUID.randomUUID().toString();
        Payment payment = new Payment(paymentId, 100);

        String result = service.confirmPayment(payment);

        System.out.println("Payment ID: " + payment.getPaymentId());
        System.out.println("Status: " + payment.getStatus());
        System.out.println("Message: " + result);
    }
}