package br.com.parepass.bill.services.creditcard;

import br.com.parepass.bill.dto.creditcard.TokenizeCreditCardDTO;

public interface ICreditCardService {
    void tokenizeCreditCard(TokenizeCreditCardDTO tokenizeCreditCardDTO);
}
