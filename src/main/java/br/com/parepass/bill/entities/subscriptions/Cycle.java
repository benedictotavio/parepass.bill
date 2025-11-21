package br.com.parepass.bill.entities.subscriptions;

public enum Cycle {
    WEEKLY("weekly"),
    MONTHLY("monthly"),
    BIMONTHLY("bimonthly"),
    QUARTERLY("quarterly"),
    SEMIANNUALLY("semianually"),
    YEARLY("yearly");

    private final String value;

    Cycle(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
