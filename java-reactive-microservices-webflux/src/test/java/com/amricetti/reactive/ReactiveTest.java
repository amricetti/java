package com.amricetti.reactive;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

class ReactiveTest {

    @Test
    @DisplayName("Mono: Should emit product non-blockingly")
    void testReactiveMono() {
        ReactiveProductService service = new ReactiveProductService();

        StepVerifier.create(service.getProductById("p-100"))
                .expectNextMatches(product -> product.id().equals("p-100") && product.price() == 2999.99)
                .verifyComplete();
    }

    @Test
    @DisplayName("Flux: Should stream multiple products with reactive StepVerifier")
    void testReactiveFluxStream() {
        ReactiveProductService service = new ReactiveProductService();

        StepVerifier.create(service.getProductStream())
                .expectNextCount(3)
                .verifyComplete();
    }
}
