package com.payment;

import org.junit.Test;
import static org.junit.Assert.*;

public class PaymentTest {

    PaymentService service = new PaymentService();

    @Test
    public void testValidPayment() {
        Payment payment = new Payment("123", 100);
        String result = service.confirmPayment(payment);

        assertEquals("SUCCESS", payment.getStatus());
        assertEquals("Payment Successful", result);
    }

    @Test
    public void testInvalidAmount() {
        Payment payment = new Payment("123", -10);
        String result = service.confirmPayment(payment);

        assertEquals("FAILED", payment.getStatus());
        assertEquals("Invalid Amount", result);
    }

    @Test
    public void testInvalidPaymentId() {
        Payment payment = new Payment("", 100);
        String result = service.confirmPayment(payment);

        assertEquals("FAILED", payment.getStatus());
        assertEquals("Invalid Payment ID", result);
    }
}