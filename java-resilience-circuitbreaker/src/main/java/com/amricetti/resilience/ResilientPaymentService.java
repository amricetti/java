package com.amricetti.resilience;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryConfig;

import java.time.Duration;
import java.util.function.Supplier;

public class ResilientPaymentService {

    private final CircuitBreaker circuitBreaker;
    private final Retry retry;

    public ResilientPaymentService() {
        CircuitBreakerConfig cbConfig = CircuitBreakerConfig.custom()
                .failureRateThreshold(50.0f)
                .slidingWindowSize(4)
                .minimumNumberOfCalls(2)
                .waitDurationInOpenState(Duration.ofMillis(500))
                .build();

        this.circuitBreaker = CircuitBreaker.of("paymentServiceCB", cbConfig);

        RetryConfig retryConfig = RetryConfig.custom()
                .maxAttempts(3)
                .waitDuration(Duration.ofMillis(100))
                .build();

        this.retry = Retry.of("paymentServiceRetry", retryConfig);
    }

    public String executePaymentWithResilience(Supplier<String> paymentSupplier, Supplier<String> fallbackSupplier) {
        Supplier<String> decoratedSupplier = CircuitBreaker.decorateSupplier(circuitBreaker,
                Retry.decorateSupplier(retry, paymentSupplier));

        try {
            return decoratedSupplier.get();
        } catch (Exception e) {
            return fallbackSupplier.get();
        }
    }

    public CircuitBreaker.State getCircuitBreakerState() {
        return circuitBreaker.getState();
    }
}
