package com.amricetti.reactive;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;

public class ReactiveProductService {

    public record Product(String id, String name, double price) {}

    public Mono<Product> getProductById(String id) {
        return Mono.just(new Product(id, "Laptop Pro 16", 2999.99))
                .delayElement(Duration.ofMillis(50));
    }

    public Flux<Product> getProductStream() {
        return Flux.just(
                new Product("p-1", "Teclado Mecânico", 350.00),
                new Product("p-2", "Mouse Sem Fio", 120.00),
                new Product("p-3", "Monitor 4K", 1850.00)
        ).delayElements(Duration.ofMillis(30));
    }
}
