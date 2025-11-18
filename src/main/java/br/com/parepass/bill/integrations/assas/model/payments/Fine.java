package br.com.parepass.bill.integrations.assas.model.payments;

public enum Fine {
    FIXED("fixed"),
    PERCENTAGE("percentage");

    private final String type;

    Fine(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}
