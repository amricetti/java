package com.amricetti.patterns;

import com.amricetti.patterns.observer.Observer;
import com.amricetti.patterns.observer.Subject;
import com.amricetti.patterns.strategy.CreditCardPayment;
import com.amricetti.patterns.strategy.PaymentStrategy;
import com.amricetti.patterns.strategy.PixPayment;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.*;

class DesignPatternsTest {

    @Test
    @DisplayName("Strategy Pattern: Should process PIX and Credit Card payments successfully")
    void testStrategyPattern() {
        PaymentStrategy pix = new PixPayment("pix@amricetti.com");
        PaymentStrategy card = new CreditCardPayment("1234567812345678");

        assertTrue(pix.pay(BigDecimal.valueOf(100.00)));
        assertEquals("PIX", pix.getPaymentMethod());

        assertTrue(card.pay(BigDecimal.valueOf(250.00)));
        assertEquals("CREDIT_CARD", card.getPaymentMethod());
    }

    @Test
    @DisplayName("Observer Pattern: Should notify subscribers upon state update")
    void testObserverPattern() {
        Subject<String> orderSubject = new Subject<>();
        AtomicBoolean eventReceived = new AtomicBoolean(false);

        Observer<String> listener = data -> {
            assertEquals("ORDER_PAID", data);
            eventReceived.set(true);
        };

        orderSubject.subscribe(listener);
        orderSubject.notifyObservers("ORDER_PAID");

        assertTrue(eventReceived.get());
    }
}
