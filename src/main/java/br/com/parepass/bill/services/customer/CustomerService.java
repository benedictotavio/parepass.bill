package br.com.parepass.bill.services.customer;

import br.com.parepass.bill.dto.customer.CreateCustomerRequestDTO;
import br.com.parepass.bill.integrations.assas.AssasIntegration;
import br.com.parepass.bill.integrations.assas.model.customer.Customer;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CustomerService implements ICustomerService {

    private final AssasIntegration assasIntegration;

    public CustomerService(AssasIntegration assasIntegration) {
        this.assasIntegration = assasIntegration;
    }

    @Override
    public void createCustomer(CreateCustomerRequestDTO createCustomerRequestDTO) {
        this.assasIntegration.createCustomer(
                new Customer(
                        createCustomerRequestDTO.name(),
                        createCustomerRequestDTO.cpfCnpj(),
                        createCustomerRequestDTO.email(),
                        createCustomerRequestDTO.mobilePhone()));
    }

    @Override
    public Customer[] getCustomers() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCustomers'");
    }

    @Override
    public Customer getCustomer(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCustomer'");
    }

    
}
