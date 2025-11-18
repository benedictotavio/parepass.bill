package br.com.parepass.bill.dto.customer;

public record CustomerResponseDTO(

        String name,

        String cpfCnpj,

        String email,

        String mobilePhone,

        String address,

        String addressNumber,

        String complement,

        String province,

        String postalCode,

        String externalReference,

        Boolean notificationDisabled,

        String additionalEmails,

        String municipalInscription,

        String stateInscription,

        String observations,

        String groupName,

        String company,

        Boolean foreignCustomer
) {
}
