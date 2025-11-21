package br.com.parepass.bill.entities.subscriptions;

import java.util.Date;
import java.util.List;

import br.com.parepass.bill.entities.customer.Customer;
import br.com.parepass.bill.entities.payments.Callback;
import br.com.parepass.bill.entities.payments.Discount;
import br.com.parepass.bill.entities.payments.Fine;
import br.com.parepass.bill.entities.payments.Interest;
import br.com.parepass.bill.entities.payments.Split;
import br.com.parepass.bill.enums.BillingType;

public class Subscription {
    private Customer customer;
    private BillingType billingType;
    private Number value;
    private Date nextDueDate;
    private Discount discount;
    private Interest interest;
    private Fine fine;
    private Cycle cycle;
    private String description;
    private Date endDate;
    private Integer maxPayments;
    private String externalReference;
    private List<Split> split;
    private Callback callback;

    public Subscription() {
    }

    public Subscription(Customer customer, BillingType billingType, Number value, Date nextDueDate, Cycle cycle) {
        this.customer = customer;
        this.billingType = billingType;
        this.value = value;
        this.nextDueDate = nextDueDate;
        this.cycle = cycle;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public BillingType getBillingType() {
        return billingType;
    }

    public void setBillingType(BillingType billingType) {
        this.billingType = billingType;
    }

    public Number getValue() {
        return value;
    }

    public void setValue(Number value) {
        this.value = value;
    }

    public Date getNextDueDate() {
        return nextDueDate;
    }

    public void setNextDueDate(Date nextDueDate) {
        this.nextDueDate = nextDueDate;
    }

    public Discount getDiscount() {
        return discount;
    }

    public void setDiscount(Discount discount) {
        this.discount = discount;
    }

    public Interest getInterest() {
        return interest;
    }

    public void setInterest(Interest interest) {
        this.interest = interest;
    }

    public Fine getFine() {
        return fine;
    }

    public void setFine(Fine fine) {
        this.fine = fine;
    }

    public Cycle getCycle() {
        return cycle;
    }

    public void setCycle(Cycle cycle) {
        this.cycle = cycle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Integer getMaxPayments() {
        return maxPayments;
    }

    public void setMaxPayments(Integer maxPayments) {
        this.maxPayments = maxPayments;
    }

    public String getExternalReference() {
        return externalReference;
    }

    public void setExternalReference(String externalReference) {
        this.externalReference = externalReference;
    }

    public List<Split> getSplit() {
        return split;
    }

    public void setSplit(List<Split> split) {
        this.split = split;
    }

    public Callback getCallback() {
        return callback;
    }

    public void setCallback(Callback callback) {
        this.callback = callback;
    }

    
    
}
