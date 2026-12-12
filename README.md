# 🚀 Desafio Design Patterns com Java e Spring Boot

Projeto desenvolvido como entrega final do desafio de **Padrões de Projeto (Design Patterns)**. A aplicação consiste em uma **API REST para Geração de Orçamentos de Serviços**, demonstrando na prática como aplicar padrões clássicos (GoF) em conjunto com o ecossistema Spring Boot.

---

## 🧠 Padrões de Projeto Aplicados

### 1. Strategy (`br.com.desafio.patterns.strategy`)
* **Problema resolvido:** Evitar blocos extensos de condicionais (`if/else` ou `switch`) para calcular descontos diferentes de acordo com o perfil do cliente.
* **Implementação:** Criada a interface `CalculoDescontoStrategy` e três implementações distintas (`DescontoClienteComumStrategy`, `DescontoClienteVipStrategy` e `DescontoParceiroStrategy`), anotadas com `@Component` para injeção automática via Spring.

### 2. Singleton (`br.com.desafio.patterns.singleton`)
* **Problema resolvido:** Garantir uma única instância centralizada responsável pela geração sequencial de números de protocolo em memória, evitando duplicidade em requisições simultâneas.
* **Implementação:** Classe `GeradorProtocoloSingleton` utilizando *Double-Checked Locking* e `AtomicInteger` (além dos próprios beans gerenciados pelo Spring, que operam por padrão no escopo Singleton).

### 3. Facade (`br.com.desafio.patterns.facade`)
* **Problema resolvido:** Simplificar a interface de comunicação para a camada de Controller, ocultando a complexidade interna de orquestração de regras.
* **Implementação:** A classe `OrcamentoFacade` recebe os dados brutos da requisição, resolve qual `Strategy` aplicar, solicita o protocolo ao `Singleton` e persiste o resultado via `OrcamentoRepository`.

---

## 🛠️ Tecnologias Utilizadas

* **Java 17**
* **Spring Boot 3.2.5** (Spring Web, Spring Data JPA)
* **Banco de Dados H2** (em memória)
* **SpringDoc OpenAPI (Swagger UI)** para documentação interativa

---

## ▶️ Como Executar o Projeto

1. **Clone o repositório:**
   ```bash
   git clone <url-do-seu-repositorio>
   cd design-patterns-spring