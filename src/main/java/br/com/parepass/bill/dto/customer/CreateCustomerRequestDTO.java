package br.com.parepass.bill.dto.customer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;

public record CreateCustomerRequestDTO(

        @NotEmpty(message = "Name é obrigatório")
        @NotBlank(message = "Name é obrigatório")
        String name,

        @NotEmpty(message = "cpf ou cnpj é obrigatório")
        @NotBlank(message = "cpf cnpj é obrigatório")
        String cpfCnpj,

        @NotEmpty(message = "Email é obrigatório")
        @NotBlank(message = "Email é obrigatório")
        @Email(message = "Email inválido")
        String email,

        @Size(max = 20, message = "Telefone deve ter o formato (xx)xxxxx-xxxx", min = 5)
        String mobilePhone,

        String address,

        String addressNumber,

        @Size(max = 255, message = "Complemento deve ter no máximo 255 caracteres")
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

) {}

