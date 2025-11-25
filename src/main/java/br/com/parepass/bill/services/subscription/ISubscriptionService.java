package br.com.parepass.bill.services.subscription;

import java.util.List;

import br.com.parepass.bill.dto.subscriptions.CreateSubscriptionDTO;
import br.com.parepass.bill.entities.payments.Payment;

public interface ISubscriptionService {
    public void createSubscription(CreateSubscriptionDTO subscription);
    public List<Payment> listPaymentsBySubscriptionId(String subscriptionId);
    public void cancelSubscription(String subscriptionId);
}