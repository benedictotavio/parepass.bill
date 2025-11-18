package br.com.parepass.bill.enums;

public enum PaymentMethod {
    PIX("PIX"),
    CREDIT_CARD("CREDIT_CARD"),
    DEBIT_CARD("DEBIT_CARD"),
    PAYMENT_SLIP("PAYMENT_SLIP");

    private String value;

    PaymentMethod(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
