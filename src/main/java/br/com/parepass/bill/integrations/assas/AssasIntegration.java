package br.com.parepass.bill.integrations.assas;

import br.com.parepass.bill.integrations.assas.dto.ListCustomer;
import br.com.parepass.bill.integrations.assas.dto.ListPayment;
import br.com.parepass.bill.integrations.assas.model.customer.Customer;
import br.com.parepass.bill.integrations.assas.model.payments.Payment;

public interface AssasIntegration {

    // Customer
    public Customer createCustomer(Customer customer);
    public ListCustomer getCustomers();
    public Customer updateCustomer(Customer customer);
    public Customer getCustomer(String id);
    public void deleteCustomer(String id);
    public Customer restoreCustomer(String id);


    // Payments
    public Payment createPayment(Payment payment);
    public ListPayment getPayments();
    public void createPaymentWithCreditCard(Payment payment);
    public void createPaymentWithPreAuthorization(Payment payment);
}
