# 🧵 Java 21 Virtual Threads (Project Loom)

Benchmarking e implementação de concorrência massiva de I/O utilizando **Virtual Threads (Project Loom)** do **Java 21**.

---

## 💡 Por que Virtual Threads?

Threads tradicionais do SO são pesadas e consomem ~1MB de memória por thread. Com **Executors.newVirtualThreadPerTaskExecutor()**, é possível subir centenas de milhares de tarefas simultâneas com uso mínimo de memória e CPU.

---

## ⚡ Executar os Testes

```bash
mvn test
```
