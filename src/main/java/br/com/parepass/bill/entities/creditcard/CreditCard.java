package br.com.parepass.bill.entities.creditcard;

public class CreditCard {
    private String holderName; // Nome impresso no cartão
    private String number;      // Número do cartão
    private String expiryMonth; // Mês de expiração com 2 dígitos
    private String expiryYear;  // Ano de expiração com 4 dígitos
    private String ccv;         // Código de segurança
    private CreditCardHoldInfo creditCardHoldInfo;

    public CreditCard(String holderName, String number, String expiryMonth, String expiryYear, String ccv) {
        if (holderName == null || holderName.isEmpty()) {
            throw new IllegalArgumentException("Holder name is required.");
        }
        if (number == null || number.isEmpty()) {
            throw new IllegalArgumentException("Card number is required.");
        }
        if (expiryMonth == null || expiryMonth.isEmpty() || expiryMonth.length() != 2) {
            throw new IllegalArgumentException("Expiry month is required and must be 2 digits.");
        }
        if (expiryYear == null || expiryYear.isEmpty() || expiryYear.length() != 4) {
            throw new IllegalArgumentException("Expiry year is required and must be 4 digits.");
        }
        if (ccv == null || ccv.isEmpty()) {
            throw new IllegalArgumentException("CCV is required.");
        }

        this.holderName = holderName;
        this.number = number;
        this.expiryMonth = expiryMonth;
        this.expiryYear = expiryYear;
        this.ccv = ccv;
    }

    // Getters
    public String getHolderName() {
        return holderName;
    }

    public String getNumber() {
        return number;
    }

    public String getExpiryMonth() {
        return expiryMonth;
    }

    public String getExpiryYear() {
        return expiryYear;
    }

    public String getCcv() {
        return ccv;
    }

    public CreditCardHoldInfo getCreditCardHoldInfo() {
        return creditCardHoldInfo;
    }

    // Setters (if needed)
    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setExpiryMonth(String expiryMonth) {
        this.expiryMonth = expiryMonth;
    }

    public void setExpiryYear(String expiryYear) {
        this.expiryYear = expiryYear;
    }

    public void setCcv(String ccv) {
        this.ccv = ccv;
    }

    public void setCreditCardHoldInfo(CreditCardHoldInfo creditCardHoldInfo) {
        this.creditCardHoldInfo = creditCardHoldInfo;
    }
}
