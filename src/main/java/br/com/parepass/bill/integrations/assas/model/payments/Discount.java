package br.com.parepass.bill.integrations.assas.model.payments;

import br.com.parepass.bill.integrations.assas.enums.DiscountType;

public class Discount {
    private String value;
    private Integer dueDateLimitDays;
    private DiscountType type;

    public Discount() {
    }

    public Discount(String value, Integer dueDateLimitDays, DiscountType type) {
        this.value = value;
        this.dueDateLimitDays = dueDateLimitDays;
        this.type = type;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Integer getDueDateLimitDays() {
        return dueDateLimitDays;
    }

    public void setDueDateLimitDays(Integer dueDateLimitDays) {
        this.dueDateLimitDays = dueDateLimitDays;
    }

    public DiscountType getType() {
        return type;
    }

    public void setType(DiscountType type) {
        this.type = type;
    }

    
}
