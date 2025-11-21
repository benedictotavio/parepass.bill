package br.com.parepass.bill.dto.subscriptions;

import java.util.Date;

import br.com.parepass.bill.entities.subscriptions.Cycle;
import br.com.parepass.bill.enums.BillingType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateSubscriptionDTO(

        @NotEmpty(message = "customerId é obrigatório") @NotBlank(message = "customerId é obrigatório") String customerId,

        @NotEmpty(message = "nextDueDate é obrigatório") @NotBlank(message = "nextDueDate é obrigatório") Date nextDueDate,

        @NotEmpty(message = "billingType é obrigatório") @NotBlank(message = "billingType é obrigatório") @Pattern(regexp = "^(undefined|boleto|credit_card|pix)$") BillingType billingType,

        @NotEmpty(message = "cycle é obrigatório") @NotBlank(message = "cycle é obrigatório") Cycle cycle,

        @NotEmpty(message = "value é obrigatório") @NotBlank(message = "value é obrigatório") @Pattern(regexp = "^\\d+(\\.\\d{1,2})?$") @Size(min = 1, max = 1000000000) Number value,

        @Size(max = 255, message = "description deve ter no.maxcdn 255 caracteres") String description,

        @Size(max = 255, message = "externalReference deve ter no.maxcdn 255 caracteres") String externalReference,

        Date endDate,

        Integer maxPayments) {
}
