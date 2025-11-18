package br.com.parepass.bill.integrations.assas.enums;

public enum FineType {
    FIXED("fixed"),
    PERCENTAGE("percentage");

    private final String type;

    FineType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}
