package br.com.parepass.bill.integrations.assas.dto;

import java.util.List;

import br.com.parepass.bill.integrations.assas.model.customer.Customer;

public record ListCustomer(
    String object,
    boolean hasMore,
    int totalCount,
    int limit,
    int offset,
    List<Customer> data
) {
}
