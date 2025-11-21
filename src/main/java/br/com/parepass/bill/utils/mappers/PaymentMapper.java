package br.com.parepass.bill.utils.mappers;

import br.com.parepass.bill.entities.payments.Fine;
import br.com.parepass.bill.entities.payments.Interest;
import br.com.parepass.bill.entities.payments.Payment;
import br.com.parepass.bill.enums.BillingType;

import com.asaas.apisdk.models.PaymentGetResponseDto;

public class PaymentMapper {
    private PaymentMapper() {}


    public static Payment fromAssasToEntity(
        PaymentGetResponseDto paymentGetResponseDto
    ) {
        Payment payment = new Payment();
        payment.setId(paymentGetResponseDto.getId());
        payment.setBillingType(
            BillingType.valueOf(
                paymentGetResponseDto.getBillingType().getValue()
            )
        );
        payment.setCustomer(paymentGetResponseDto.getCustomer());
        payment.setDescription(paymentGetResponseDto.getDescription());
        payment.setInstallmentCount(
            Integer.parseInt(
                paymentGetResponseDto.getInstallment()
            )
        );
        payment.setInstallmentValue(
            Double.longBitsToDouble(
                paymentGetResponseDto.getInstallmentNumber()
            )
        );
        payment.setValue(paymentGetResponseDto.getValue());
        payment.setDueDate(paymentGetResponseDto.getDueDate());
        payment.setFine(
            Fine.valueOf(
                paymentGetResponseDto.getFine().getValue().toString()
            )
        );
        payment.setInterest(
            new Interest(
                paymentGetResponseDto.getInterest().getValue()
            )
        );
        payment.setTotalValue(
            paymentGetResponseDto.getNetValue()
        );
        payment.setPostalService(
            paymentGetResponseDto.getPostalService()
        );
        return payment;
    }
}
