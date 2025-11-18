package br.com.parepass.bill.services.customer;

import java.util.List;

import br.com.parepass.bill.dto.customer.CreateCustomerRequestDTO;
import br.com.parepass.bill.entities.customer.Customer;

public interface ICustomerService {
    public void createCustomer(
    CreateCustomerRequestDTO createCustomerRequestDTO);
    public List<Customer> getCustomers();
    public Customer getCustomer(String id);
    public void deleteCustomer(String id);
    public void updateCustomer(String id, CreateCustomerRequestDTO createCustomerRequestDTO);
}
