package br.com.parepass.bill.entities.payments;

import java.util.Date;
import java.util.List;

import br.com.parepass.bill.enums.BillingType;

public class Payment {
    private String id;
    private String customer;
    private BillingType billingType;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private double value;
    private Date dueDate;
    private String description;
    private Integer daysAfterDueDateToRegistrationCancellation;
    private String externalReference;
    private Integer installmentCount;
    private Double totalValue;
    private Double installmentValue;
    private Discount discount;
    private Interest interest;
    private Fine fine;
    private boolean postalService;
    private List<Split> split;
    private Callback callback;

    public Payment() {
    }

    public Payment(String customer, BillingType billingType, double value) {
        this.customer = customer;
        this.billingType = billingType;
        this.value = value;
    }

    public Payment(String customer, BillingType billingType, double value, Date dueDate) {
        this.customer = customer;
        this.billingType = billingType;
        this.value = value;
        this.dueDate = dueDate;
    }

    public Payment(String customer, BillingType billingType, double value, Date dueDate, String description) {
        this.customer = customer;
        this.billingType = billingType;
        this.value = value;
        this.dueDate = dueDate;
        this.description = description;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public BillingType getBillingType() {
        return billingType;
    }

    public void setBillingType(BillingType billingType) {
        this.billingType = billingType;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = new Date(Long.parseLong(dueDate));
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getDaysAfterDueDateToRegistrationCancellation() {
        return daysAfterDueDateToRegistrationCancellation;
    }

    public void setDaysAfterDueDateToRegistrationCancellation(Integer daysAfterDueDateToRegistrationCancellation) {
        this.daysAfterDueDateToRegistrationCancellation = daysAfterDueDateToRegistrationCancellation;
    }

    public String getExternalReference() {
        return externalReference;
    }

    public void setExternalReference(String externalReference) {
        this.externalReference = externalReference;
    }

    public Integer getInstallmentCount() {
        return installmentCount;
    }

    public void setInstallmentCount(Integer installmentCount) {
        this.installmentCount = installmentCount;
    }

    public Double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(Double totalValue) {
        this.totalValue = totalValue;
    }

    public Double getInstallmentValue() {
        return installmentValue;
    }

    public void setInstallmentValue(Double installmentValue) {
        this.installmentValue = installmentValue;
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

    public boolean isPostalService() {
        return postalService;
    }

    public void setPostalService(boolean postalService) {
        this.postalService = postalService;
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
