package br.com.parepass.bill.integrations.assas.dto;

import java.util.List;

import br.com.parepass.bill.integrations.assas.model.payments.Payment;

public record ListPayment(
    String object,
    boolean hasMore,
    int totalCount,
    int limit,
    int offset,
    List<Payment> data
) {
}
