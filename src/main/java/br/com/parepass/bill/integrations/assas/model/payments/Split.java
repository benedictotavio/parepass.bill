package br.com.parepass.bill.integrations.assas.model.payments;

public class Split {

    private String walletId;
    private Double fixedValue;
    private Double percentualValue;
    private Double totalFixedValue;
    private String externalReference;
    private String description;

    public Split() {
    }

    public Split(String walletId, Double fixedValue, Double percentualValue, Double totalFixedValue,
            String externalReference, String description) {
        this.walletId = walletId;
        this.fixedValue = fixedValue;
        this.percentualValue = percentualValue;
        this.totalFixedValue = totalFixedValue;
        this.externalReference = externalReference;
        this.description = description;
    }

    public String getWalletId() {
        return walletId;
    }

    public void setWalletId(String walletId) {
        this.walletId = walletId;
    }

    public Double getFixedValue() {
        return fixedValue;
    }

    public void setFixedValue(Double fixedValue) {
        this.fixedValue = fixedValue;
    }

    public Double getPercentualValue() {
        return percentualValue;
    }

    public void setPercentualValue(Double percentualValue) {
        this.percentualValue = percentualValue;
    }

    public Double getTotalFixedValue() {
        return totalFixedValue;
    }

    public void setTotalFixedValue(Double totalFixedValue) {
        this.totalFixedValue = totalFixedValue;
    }

    public String getExternalReference() {
        return externalReference;
    }

    public void setExternalReference(String externalReference) {
        this.externalReference = externalReference;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}