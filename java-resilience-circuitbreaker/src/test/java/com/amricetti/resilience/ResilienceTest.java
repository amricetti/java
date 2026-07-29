package com.amricetti.resilience;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class ResilienceTest {

    @Test
    @DisplayName("Retry: Should retry up to 3 times before failing to fallback")
    void testRetryMechanism() {
        ResilientPaymentService service = new ResilientPaymentService();
        AtomicInteger attempts = new AtomicInteger(0);

        String result = service.executePaymentWithResilience(
                () -> {
                    attempts.incrementAndGet();
                    throw new RuntimeException("External Gateway Timeout");
                },
                () -> "FALLBACK_PAYMENT_ACCEPTED"
        );

        assertEquals("FALLBACK_PAYMENT_ACCEPTED", result);
        assertEquals(3, attempts.get());
    }

    @Test
    @DisplayName("Circuit Breaker: Should open circuit breaker when failure threshold is exceeded")
    void testCircuitBreakerStateOpening() {
        ResilientPaymentService service = new ResilientPaymentService();

        // Primeira chamada falha com retry (3 tentativas)
        service.executePaymentWithResilience(
                () -> { throw new RuntimeException("Error 1"); },
                () -> "Fallback 1"
        );

        // Segunda chamada falha com retry (3 tentativas)
        service.executePaymentWithResilience(
                () -> { throw new RuntimeException("Error 2"); },
                () -> "Fallback 2"
        );

        // O Circuit Breaker deve mudar para OPEN
        assertEquals(CircuitBreaker.State.OPEN, service.getCircuitBreakerState());
    }
}
