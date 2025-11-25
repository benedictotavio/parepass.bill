package br.com.parepass.bill.dto.creditcard;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

public record TokenizeCreditCardDTO(
        @NotBlank(message = "Id do cliente é obrigatório") @NotEmpty(message = "Id do cliente é obrigatório") String customerId,

        @NotBlank(message = "Nome é obrigatório") @NotEmpty(message = "Nome é obrigatório") String name,

        @NotBlank(message = "Email é obrigatório") @NotEmpty(message = "Email é obrigatório") @Email(message = "Email inválido") String email,

        @NotBlank(message = "cpf ou cnpj é obrigatório") @NotEmpty(message = "cpf cnpj é obrigatório") @Pattern(regexp = "^(\\d{11}|\\d{14})$", message = "cpf ou cnpj com formato inválido, siga esse formato: 00000000000 ou 00000000000000") String cpfCnpj,

        @NotBlank(message = "CEP é obrigatório") @NotEmpty(message = "CEP é obrigatório") @Pattern(regexp = "^(\\d{8})$", message = "CEP com formato inválido, siga esse formato: 00000000") String postalCode,

        @NotBlank(message = "Número do endereço é obrigatório") @NotEmpty(message = "Numero do endereço é obrigatório") String addressNumber,

        String addressComplement,

        @NotBlank(message = "Telefone é obrigatório") @NotEmpty(message = "Telefone é obrigatório") @Pattern(regexp = "^(\\d{11})$", message = "Telefone com formato inválido, siga esse formato: 00000000000") String phone,

        String mobilePhone,

        @NotBlank(message = "Número do cartão é obrigatório") @NotEmpty(message = "Numero do cartão é obrigatório") @Pattern(regexp = "^(\\d{16})$", message = "Cartão com formato inválido, siga esse formato: 0000000000000000") String cardNumber,

        @NotBlank(message = "Mês de validade é obrigatório") @NotEmpty(message = "Mês de validade é obrigatório") String expiryMonth,

        @NotBlank(message = "Ano de validade é obrigatório") @NotEmpty(message = "Ano de validade é obrigatório") String expiryYear,

        @NotBlank(message = "CVC é obrigatório") @NotEmpty(message = "CVC é obrigatório") @Pattern(regexp = "^(\\d{3})$", message = "CVC com formato inválido, siga esse formato: 000") String ccv,

        @NotEmpty(message = "IP remoto é obrigatório") @NotBlank(message = "IP remoto é obrigatório") String remoteIp) {
}