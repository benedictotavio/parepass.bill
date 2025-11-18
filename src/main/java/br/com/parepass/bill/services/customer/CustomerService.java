package br.com.parepass.bill.services.customer;

import java.util.List;

import com.asaas.apisdk.AsaasSdk;
import com.asaas.apisdk.models.CustomerSaveRequestDto;
import com.asaas.apisdk.models.CustomerUpdateRequestDto;
import com.asaas.apisdk.models.ListCustomersParameters;

import br.com.parepass.bill.config.AsaasConfig;
import br.com.parepass.bill.dto.customer.CreateCustomerRequestDTO;
import br.com.parepass.bill.entities.customer.Customer;
import br.com.parepass.bill.utils.mappers.CustomerMapper;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CustomerService implements ICustomerService {

    private final AsaasSdk asaasSdk;

    public CustomerService() {
        this.asaasSdk = new AsaasConfig().configure();
    }

    @Override
    public void createCustomer(CreateCustomerRequestDTO createCustomerRequestDTO) {

        var customer = this.asaasSdk.customer.listCustomers(
            ListCustomersParameters.builder()
            .email(createCustomerRequestDTO.email())
            .build()
        );

        if (!customer.getData().isEmpty()) {
            throw new RuntimeException("Customer already exists");
        }

        this.asaasSdk.customer.createNewCustomerAsync(
            CustomerSaveRequestDto.builder()
                .name(createCustomerRequestDTO.name())
                .additionalEmails(createCustomerRequestDTO.additionalEmails())
                .cpfCnpj(createCustomerRequestDTO.cpfCnpj())
                .email(createCustomerRequestDTO.email())
                .municipalInscription(createCustomerRequestDTO.municipalInscription())
                .stateInscription(createCustomerRequestDTO.stateInscription())
                .address(createCustomerRequestDTO.address())
                .addressNumber(createCustomerRequestDTO.addressNumber())
                .complement(createCustomerRequestDTO.complement())
                .groupName(createCustomerRequestDTO.groupName())
                .mobilePhone(createCustomerRequestDTO.mobilePhone())
                .notificationDisabled(createCustomerRequestDTO.notificationDisabled())
                .observations(createCustomerRequestDTO.observations())
                .phone(createCustomerRequestDTO.mobilePhone())
                .province(createCustomerRequestDTO.province())
                .postalCode(createCustomerRequestDTO.postalCode())
                .externalReference(createCustomerRequestDTO.externalReference())
                .company(createCustomerRequestDTO.company())
                .foreignCustomer(createCustomerRequestDTO.foreignCustomer())
                .build()
        );
    }

    @Override
    public List<Customer> getCustomers() {
        var response = this.asaasSdk.customer.listCustomers();
        return response.getData().stream().map(CustomerMapper::toEntity).toList();
    }

    @Override
    public Customer getCustomer(String id) {
        var response = this.asaasSdk.customer.retrieveASingleCustomer(id);
        return CustomerMapper.toEntity(response);
    }

    @Override
    public void deleteCustomer(String id) {
        this.asaasSdk.customer.removeCustomer(id);
    }

    @Override
    public void updateCustomer(String id, CreateCustomerRequestDTO createCustomerRequestDTO) {
        CustomerUpdateRequestDto customerUpdateRequestDto = CustomerUpdateRequestDto.builder()
        .name(createCustomerRequestDTO.name())
        .additionalEmails(createCustomerRequestDTO.additionalEmails())
        .cpfCnpj(createCustomerRequestDTO.cpfCnpj())
        .email(createCustomerRequestDTO.email())
        .municipalInscription(createCustomerRequestDTO.municipalInscription())
        .stateInscription(createCustomerRequestDTO.stateInscription())
        .address(createCustomerRequestDTO.address())
        .addressNumber(createCustomerRequestDTO.addressNumber())
        .complement(createCustomerRequestDTO.complement())
        .groupName(createCustomerRequestDTO.groupName())
        .mobilePhone(createCustomerRequestDTO.mobilePhone())
        .notificationDisabled(createCustomerRequestDTO.notificationDisabled())
        .observations(createCustomerRequestDTO.observations())
        .phone(createCustomerRequestDTO.mobilePhone())
        .province(createCustomerRequestDTO.province())
        .postalCode(createCustomerRequestDTO.postalCode())
        .externalReference(createCustomerRequestDTO.externalReference())
        .company(createCustomerRequestDTO.company())
        .foreignCustomer(createCustomerRequestDTO.foreignCustomer())
        .build();
        this.asaasSdk.customer.updateExistingCustomer(id, customerUpdateRequestDto);
    }    
}
