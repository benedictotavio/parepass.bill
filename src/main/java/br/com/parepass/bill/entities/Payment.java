package br.com.parepass.bill.entities;

import br.com.parepass.bill.enums.PaymentMethod;
import lombok.Data;

@Data
public class Payment {
    private String id;
    private String value;
    private String status;
    private String qrCode;
    private PaymentMethod paymentMethod;
}
