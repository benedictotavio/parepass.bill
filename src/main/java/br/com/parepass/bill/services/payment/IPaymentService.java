package br.com.parepass.bill.services.payment;

import br.com.parepass.bill.entities.payments.Payment;

public interface IPaymentService {
    public void createPayment(Payment payment);
}