package br.com.parepass.bill.integrations.assas.model.payments;

public class Callback {
    private String successUrl;
    private Boolean autoRedirect;

    public Callback() {
    }

    public Callback(String successUrl, Boolean autoRedirect) {
        this.successUrl = successUrl;
        this.autoRedirect = autoRedirect;
    }

    public String getSuccessUrl() {
        return successUrl;
    }

    public void setSuccessUrl(String successUrl) {
        this.successUrl = successUrl;
    }

    public Boolean getAutoRedirect() {
        return autoRedirect;
    }

    public void setAutoRedirect(Boolean autoRedirect) {
        this.autoRedirect = autoRedirect;
    }

}
