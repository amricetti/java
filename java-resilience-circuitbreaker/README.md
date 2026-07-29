# ⚡ Resilience4j Circuit Breaker & Retry Pattern

Exemplo de implementação de tolerância a falhas e resiliência em Java utilizando a biblioteca **Resilience4j**.

---

## 🛠️ Recursos Demonstrados

- **Circuit Breaker:** Interrompe chamadas para serviços externos indisponíveis para evitar envenenamento de threads.
- **Retry Pattern:** Tenta reconectar automaticamente até 3 vezes antes de acionar o fallback.
- **Fallback Handling:** Garante degradação graciosa da aplicação em caso de indisponibilidade.

---

## ⚡ Executar os Testes

```bash
mvn test
```
