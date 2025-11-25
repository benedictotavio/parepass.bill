package br.com.parepass.bill.services.subscription;

import java.util.ArrayList;
import java.util.List;

import com.asaas.apisdk.AsaasSdk;
import com.asaas.apisdk.models.CreditCardHolderInfoRequestDto;
import com.asaas.apisdk.models.CreditCardRequestDto;
import com.asaas.apisdk.models.ListPaymentsOfASubscriptionParameters;
import com.asaas.apisdk.models.PaymentListResponseDto;
import com.asaas.apisdk.models.SubscriptionListPaymentsRequestPaymentStatus;
import com.asaas.apisdk.models.SubscriptionSaveWithCreditCardRequestBillingType;
import com.asaas.apisdk.models.SubscriptionSaveWithCreditCardRequestCycle;
import com.asaas.apisdk.models.SubscriptionSaveWithCreditCardRequestDto;

import br.com.parepass.bill.config.AsaasConfig;
import br.com.parepass.bill.dto.subscriptions.CreateSubscriptionDTO;
import br.com.parepass.bill.entities.payments.Payment;
import br.com.parepass.bill.utils.mappers.PaymentMapper;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class SubscriptionService implements ISubscriptionService {

    private final AsaasSdk asaasSdk;

    public SubscriptionService() {
        this.asaasSdk = new AsaasConfig().configure();
    }

    @Override
    public void createSubscription(CreateSubscriptionDTO subscription) {
        this.asaasSdk.subscription.createSubscriptionWithCreditCardAsync(
                SubscriptionSaveWithCreditCardRequestDto.builder()
                        .customer(subscription.customerId())
                        .billingType(SubscriptionSaveWithCreditCardRequestBillingType.CREDIT_CARD)
                        .cycle(SubscriptionSaveWithCreditCardRequestCycle.MONTHLY)
                        .value(
                                Double.parseDouble(
                                        subscription.value().toString()))
                        .nextDueDate(subscription.nextDueDate().toString())
                        .description(subscription.description())
                        .externalReference(subscription.externalReference())
                        .creditCard(
                            CreditCardRequestDto.builder()
                            .ccv(null)
                            .expiryMonth(null)
                            .expiryYear(null)
                            .number(null)
                            .build()
                        )
                        .creditCardHolderInfo(
                            CreditCardHolderInfoRequestDto.builder()
                            .email(null)
                            .name(null)
                            .phone(null)
                            .cpfCnpj(null)
                            .build()
                        )
                        .maxPayments(
                                Long.parseLong(
                                        subscription.maxPayments().toString()))
                        .build());
    }

    @Override
    public List<Payment> listPaymentsBySubscriptionId(String subscriptionId) {
       PaymentListResponseDto response =
        this.asaasSdk.subscription.listPaymentsOfASubscription(subscriptionId, ListPaymentsOfASubscriptionParameters.builder().status(
            SubscriptionListPaymentsRequestPaymentStatus.CONFIRMED
        ).build());

        List<Payment> payments = new ArrayList<>();
        for (var payment : response.getData()) {
            payments.add(PaymentMapper.fromAssasToEntity(payment));
        }
        return payments;
    }

    @Override
    public void cancelSubscription(String subscriptionId) {
        this.asaasSdk.subscription.removeSubscription(subscriptionId);
    }
}
