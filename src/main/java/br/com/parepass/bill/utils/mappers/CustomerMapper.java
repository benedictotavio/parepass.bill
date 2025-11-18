package br.com.parepass.bill.utils.mappers;

import com.asaas.apisdk.models.CustomerGetResponseDto;

import br.com.parepass.bill.entities.customer.Customer;

public class CustomerMapper {

    private CustomerMapper() {}

    public static Customer toEntity(CustomerGetResponseDto customerGetResponseDto) {
        Customer customer = new Customer();
        customer.setId(customerGetResponseDto.getId());
        customer.setName(customerGetResponseDto.getName());
        customer.setCpfCnpj(customerGetResponseDto.getCpfCnpj());
        customer.setEmail(customerGetResponseDto.getEmail());
        customer.setPhone(customerGetResponseDto.getPhone());
        customer.setMobilePhone(customerGetResponseDto.getMobilePhone());
        customer.setAddress(customerGetResponseDto.getAddress());
        customer.setAddressNumber(customerGetResponseDto.getAddressNumber());
        customer.setComplement(customerGetResponseDto.getComplement());
        customer.setProvince(customerGetResponseDto.getProvince());
        customer.setPostalCode(customerGetResponseDto.getPostalCode());
        customer.setExternalReference(customerGetResponseDto.getExternalReference());
        customer.setNotificationDisabled(customerGetResponseDto.getNotificationDisabled());
        customer.setAdditionalEmails(customerGetResponseDto.getAdditionalEmails());
        customer.setMunicipalInscription(customerGetResponseDto.getAddress());
        customer.setStateInscription(customerGetResponseDto.getExternalReference());
        customer.setObservations(customerGetResponseDto.getObservations());
        customer.setGroupName(customerGetResponseDto.getPersonType().getValue());
        customer.setCompany(customerGetResponseDto.getObservations());
        customer.setForeignCustomer(customerGetResponseDto.getForeignCustomer());
        return customer;
    }
}
