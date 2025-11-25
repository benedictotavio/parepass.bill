package br.com.parepass.bill.services.creditcard;

import com.asaas.apisdk.AsaasSdk;
import com.asaas.apisdk.models.CreditCardHolderInfoRequestDto;
import com.asaas.apisdk.models.CreditCardRequestDto;
import com.asaas.apisdk.models.CreditCardTokenizeRequestDto;

import br.com.parepass.bill.config.AsaasConfig;
import br.com.parepass.bill.dto.creditcard.TokenizeCreditCardDTO;

public class CreditCardService implements ICreditCardService {

    private AsaasSdk asaasSdk;

    public CreditCardService() {
        this.asaasSdk = new AsaasConfig().configure();
    }

    @Override
    public void tokenizeCreditCard(TokenizeCreditCardDTO tokenizeCreditCardDTO) {
        this.asaasSdk.creditCard.creditCardTokenization(
            CreditCardTokenizeRequestDto.builder()
            .customer(
                tokenizeCreditCardDTO.customerId()
            ).remoteIp(
                tokenizeCreditCardDTO.remoteIp()
            ).creditCard(
                CreditCardRequestDto.builder()
                .ccv(
                    tokenizeCreditCardDTO.ccv()
                ).expiryMonth(
                    tokenizeCreditCardDTO.expiryMonth()
                ).expiryYear(
                    tokenizeCreditCardDTO.expiryYear()
                ).holderName(
                    tokenizeCreditCardDTO.name()
                ).number(
                    tokenizeCreditCardDTO.cardNumber()
                ).build()
            ).creditCardHolderInfo(
                CreditCardHolderInfoRequestDto.builder()
                .addressComplement(
                    tokenizeCreditCardDTO.addressComplement()
                ).addressNumber(
                    tokenizeCreditCardDTO.addressNumber()
                ).cpfCnpj(
                    tokenizeCreditCardDTO.cpfCnpj()
                ).email(
                    tokenizeCreditCardDTO.email()
                ).mobilePhone(
                    tokenizeCreditCardDTO.mobilePhone()
                ).name(
                    tokenizeCreditCardDTO.name()
                ).phone(
                    tokenizeCreditCardDTO.phone()
                ).postalCode(
                    tokenizeCreditCardDTO.postalCode()
                ).build()
            ).build()
        );
    }
}
