package br.com.parepass.bill.integrations.assas.model.customer;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;

    private String name;
    private String cpfCnpj;
    private String email;
    private String phone;
    private String mobilePhone;
    private String address;
    private String addressNumber;
    private String complement;
    private String province;
    private String postalCode;
    private String externalReference;
    private Boolean notificationDisabled;
    private String additionalEmails;
    private String municipalInscription;
    private String stateInscription;
    private String observations;
    private String groupName;
    private String company;
    private Boolean foreignCustomer;

    public Customer(String name, String cpfCnpj) {
        this.name = name;
        this.cpfCnpj = cpfCnpj;
    }

    public Customer(String name, String cpfCnpj, String email) {
        this.name = name;
        this.cpfCnpj = cpfCnpj;
        this.email = email;
    }

    public Customer(String name, String cpfCnpj, String email, String mobilePhone) {
        this.name = name;
        this.cpfCnpj = cpfCnpj;
        this.email = email;
        this.mobilePhone = mobilePhone;
    }

    public String getId() {
        return this.id;
    }
}
