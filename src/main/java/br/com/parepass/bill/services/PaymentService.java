package br.com.parepass.bill.services;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PaymentService implements IPaymentService {

    @Override
    public Object generatePixQrCode(String value) {
        return null;
    }
}
