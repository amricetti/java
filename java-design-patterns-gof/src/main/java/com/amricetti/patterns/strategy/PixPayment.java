package com.amricetti.patterns.strategy;

import java.math.BigDecimal;

public class PixPayment implements PaymentStrategy {
    private final String pixKey;

    public PixPayment(String pixKey) {
        this.pixKey = pixKey;
    }

    @Override
    public boolean pay(BigDecimal amount) {
        System.out.println("Processing PIX payment of R$ " + amount + " to key: " + pixKey);
        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "PIX";
    }
}
