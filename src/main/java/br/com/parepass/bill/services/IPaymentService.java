package br.com.parepass.bill.services;

public interface IPaymentService {
    Object generatePixQrCode(String value);
}
