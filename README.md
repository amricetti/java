# ☕ Java Enterprise & Systems Repository

Projetos de engenharia de software, arquitetura de sistemas, mensageria event-driven, padrões de projeto e concorrência desenvolvidos em **Java 21**.

---

## 📂 Projetos

### 1. 🚀 [java-event-driven-architecture](./java-event-driven-architecture)
Microserviço Event-Driven com **Spring Boot 3.2**, **Clean Architecture**, **DDD**, mensageria assíncrona via **Apache Kafka**, persistência relacional com **PostgreSQL**, migrações com **Flyway** e containerização com **Docker Compose**.

### 2. 📐 [java-design-patterns-gof](./java-design-patterns-gof)
Implementação dos padrões de projeto GoF (*Strategy*, *Observer*) focada em cenários reais de engenharia para eliminação de acoplamento e estruturas condicionais.

### 3. ⚡ [java-resilience-circuitbreaker](./java-resilience-circuitbreaker)
Arquitetura de tolerância a falhas utilizando **Resilience4j** (*Circuit Breaker*, *Retry* e *Fallback*) para prevenção de envenenamento de threads em chamadas externas.

### 4. 🧵 [java-virtual-threads-concurrency](./java-virtual-threads-concurrency)
Execução de alta concorrência e throughput com **Virtual Threads (Project Loom)** do Java 21 para benchmarks de chamadas I/O com baixo consumo de CPU e memória.

### 5. 🌊 [java-reactive-microservices-webflux](./java-reactive-microservices-webflux)
Programação reativa não-bloqueante utilizando **Project Reactor** (`Mono` e `Flux`) e **StepVerifier** para pipelines de streaming com backpressure.

### 6. 🔒 [java-security-oauth2-jwt](./java-security-oauth2-jwt)
Segurança enterprise com assinatura criptográfica HMAC-SHA256, verificação de integridade e gestão de perfis de acesso (RBAC) via **JWT**.

---

## ⚡ Como Rodar os Testes Gerais

```bash
mvn test
```
