package com.amricetti.patterns.strategy;

import java.math.BigDecimal;

public class CreditCardPayment implements PaymentStrategy {
    private final String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(BigDecimal amount) {
        System.out.println("Processing Credit Card payment of R$ " + amount + " for card: ****" + cardNumber.substring(Math.max(0, cardNumber.length() - 4)));
        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "CREDIT_CARD";
    }
}
