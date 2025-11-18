package br.com.parepass.bill.services.customer;

import br.com.parepass.bill.dto.customer.CreateCustomerRequestDTO;
import br.com.parepass.bill.integrations.assas.model.customer.Customer;

public interface ICustomerService {
    public void createCustomer(
            CreateCustomerRequestDTO createCustomerRequestDTO);
    public Customer[] getCustomers();
    public Customer getCustomer(String id);
}
