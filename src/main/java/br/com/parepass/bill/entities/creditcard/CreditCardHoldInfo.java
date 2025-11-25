package br.com.parepass.bill.entities.creditcard;

public class CreditCardHoldInfo {
    private String name;                // Nome do titular do cartão
    private String email;               // Email do titular do cartão
    private String cpfCnpj;             // CPF ou CNPJ do titular do cartão
    private String postalCode;          // CEP do titular do cartão
    private String addressNumber;       // Número do endereço do titular do cartão
    private String addressComplement;   // Complemento do endereço do titular do cartão
    private String phone;               // Telefone com DDD do titular do cartão
    private String mobilePhone;         // Celular do titular do cartão

    public CreditCardHoldInfo() {
        // This method is a intentionally empty to construct the class using sets
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name is required.");
        }
        this.name = name;
    }

    public void setEmail(String email) {
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email is required.");
        }
        this.email = email;
    }

    public void setCpfCnpj(String cpfCnpj) {
        if (cpfCnpj == null || cpfCnpj.isEmpty()) {
            throw new IllegalArgumentException("CPF or CNPJ is required.");
        }
        this.cpfCnpj = cpfCnpj;
    }

    public void setPostalCode(String postalCode) {
        if (postalCode == null || postalCode.isEmpty()) {
            throw new IllegalArgumentException("Postal code is required.");
        }
        this.postalCode = postalCode;
    }

    public void setAddressNumber(String addressNumber) {
        if (addressNumber == null || addressNumber.isEmpty()) {
            throw new IllegalArgumentException("Address number is required.");
        }
        this.addressNumber = addressNumber;
    }

    public void setAddressComplement(String addressComplement) {
        this.addressComplement = addressComplement; // No validation needed
    }

    public void setPhone(String phone) {
        if (phone == null || phone.isEmpty()) {
            throw new IllegalArgumentException("Phone is required.");
        }
        this.phone = phone;
    }

    public void setMobilePhone(String mobilePhone) {
        this.mobilePhone = mobilePhone; // No validation needed
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCpfCnpj() {
        return cpfCnpj;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getAddressNumber() {
        return addressNumber;
    }

    public String getAddressComplement() {
        return addressComplement;
    }

    public String getPhone() {
        return phone;
    }

    public String getMobilePhone() {
        return mobilePhone;
    }
}