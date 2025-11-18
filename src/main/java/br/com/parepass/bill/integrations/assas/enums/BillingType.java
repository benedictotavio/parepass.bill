package br.com.parepass.bill.integrations.assas.enums;

public enum BillingType {
    UNDEFINED("undefined"),
    BOLETO("boleto"),
    CREDIT_CARD("credit_card"),
    PIX("pix");

    private final String value;

    BillingType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
