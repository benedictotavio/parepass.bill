package br.com.parepass.bill.integrations.assas;

import org.eclipse.microprofile.config.ConfigProvider;
import br.com.parepass.bill.integrations.assas.dto.ListCustomer;
import br.com.parepass.bill.integrations.assas.dto.ListPayment;
import br.com.parepass.bill.integrations.assas.model.customer.Customer;
import br.com.parepass.bill.integrations.assas.model.payments.Payment;
import br.com.parepass.bill.utils.request.HttpRequestUtil;
import io.vertx.core.http.HttpMethod;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AssasIntegrationImpl implements AssasIntegration {

    private String urlAssas;
    private String keyAssas;
    private String[] headers;

    private static final String CUSTOMER_PATH = "/customers";

    public AssasIntegrationImpl() {
        this.keyAssas = ConfigProvider.getConfig()
                .getValue("assas.key", String.class);
        this.urlAssas = ConfigProvider.getConfig()
                .getValue("assas.url", String.class);
        this.headers = new String[] { "content-Type", "application/json", "accept", "application/json", "access-token",
                keyAssas };
    }

    @Override
    public Customer createCustomer(Customer customer) {
        var response = HttpRequestUtil.send(urlAssas + CUSTOMER_PATH, customer, HttpMethod.POST, headers);
        return HttpRequestUtil.parseResponse(response, Customer.class);
    }

    @Override
    public ListCustomer getCustomers() {
        String response = HttpRequestUtil.send(urlAssas + CUSTOMER_PATH, headers);
        return HttpRequestUtil.parseResponse(response, ListCustomer.class);
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        String url = urlAssas + CUSTOMER_PATH + "/" + customer.getId();
        var response =HttpRequestUtil.send(url, customer, HttpMethod.PUT, headers);
        return HttpRequestUtil.parseResponse(response, Customer.class);
    }

    @Override
    public Customer getCustomer(String id) {
        var response = HttpRequestUtil.send(urlAssas + CUSTOMER_PATH + "/" + id, HttpMethod.GET, headers);
        return HttpRequestUtil.parseResponse(response, Customer.class);
    }

    @Override
    public void deleteCustomer(String id) {
        HttpRequestUtil.send(urlAssas + "/customers/" + id, HttpMethod.DELETE, headers);
    }

    @Override
    public Customer restoreCustomer(String id) {
        HttpRequestUtil.send(urlAssas + "/customers/" + id + "/restore", HttpMethod.POST, headers);
        return getCustomer(id);
    }

    @Override
    public Payment createPayment(Payment payment) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createPayment'");
    }

    @Override
    public ListPayment getPayments() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPayments'");
    }

    @Override
    public void createPaymentWithCreditCard(Payment payment) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createPaymentWithCreditCard'");
    }

    @Override
    public void createPaymentWithPreAuthorization(Payment payment) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createPaymentWithPreAuthorization'");
    }
}
