package br.com.parepass.bill.integrations.assas.enums;

public enum DiscountType {
    FIXED("fixed"),
    PERCENTAGE("percentage");

    private final String value;

    DiscountType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
