package br.com.parepass.bill.entities.payments;

public class Interest {
    private Number value;

    public Interest(Number value) {
        this.value = value;
    }

    public Number getValue() {
        return value;
    }

    public void setValue(Number value) {
        this.value = value;
    }
}
