# Employee Management API (`employee-api`)

API RESTful para gerenciamento de colaboradores internos do Banco Itaú, desenvolvida em **Java com Spring Boot**, aplicando **Domain-Driven Design (DDD)**, **Arquitetura Hexagonal (Ports & Adapters)**, princípios **SOLID**, **testes automatizados** e execução containerizada via **Docker**.

Este projeto faz parte do Desafio Técnico para Engenheiro(a) de Software Júnior do Banco Itaú e adota uma esteira profissional de desenvolvimento assistida por Inteligência Artificial.

---

## 🛠️ Tecnologias e Ferramentas

- **Linguagem:** Java 17+
- **Framework:** Spring Boot 4.2.1
- **Persistência:** Spring Data JPA / Hibernate
- **Banco de Dados:** PostgreSQL (produção/Docker) / H2 (testes)
- **Migrações:** Flyway Database Migration
- **Validação:** Bean Validation (`jakarta.validation`)
- **Documentação:** Springdoc OpenAPI 3 / Swagger UI
- **Build Tool:** Apache Maven via Maven Wrapper (`./mvnw`)
- **Containerização:** Docker e Docker Compose
- **Testes:** JUnit 5, Mockito, AssertJ

---

## 🏛️ Arquitetura da Aplicação (Hexagonal / Ports & Adapters)

A aplicação foi estruturada seguindo a Arquitetura Hexagonal para isolar as regras de negócio de detalhes de infraestrutura e frameworks:

- **`domain`:** Núcleo de negócio. Entidade rica `Employee`, Value Objects e regras invariantes (sem anotações de framework).
- **`application`:** Casos de uso de criação, listagem, atualização por PUT/PATCH e remoção, além das interfaces de portas de entrada e saída.
- **`adapters.in.web`:** Adaptadores de entrada HTTP/REST, DTOs de request/response e tratamento global de exceções.
- **`adapters.out.persistence`:** Adaptadores de persistência com entidades JPA, repositórios Spring Data e implementação da porta de persistência.

Documentação completa da especificação: [`docs/spec.md`](docs/spec.md) | PRD: [`docs/prd.md`](docs/prd.md).

> **Estado atual:** a arquitetura inicial foi estruturada e commitada em `bc34a44`. A implementação funcional dos casos de uso, endpoints, persistência e testes ainda está pendente.

---

## 🤖 Engenharia Assistida por IA

O desenvolvimento deste projeto foi conduzido utilizando uma esteira disciplinada de IA com o **Claude Code CLI** e a camada de roteamento local **OmniRoute**, baseando-se no princípio de "especificação antes do código" e revisão humana obrigatória.

- **Instruções e Regras dos Agentes:** [`AGENTS.md`](AGENTS.md)
- **Diário Completo de Uso de IA (10 seções do desafio):** [`AI_USAGE.md`](AI_USAGE.md)
- **Status e Acompanhamento do Projeto:** [`PROJECT_STATUS.md`](PROJECT_STATUS.md)
- **Contexto Técnico:** [`CLOUD.md`](CLOUD.md)
- **Catálogo de Agentes, Skills e Workflows:** [`cloud/README.md`](cloud/README.md)

---

## 🚀 Como Executar o Projeto Localmente

### Pré-requisitos
- JDK 17 ou superior instalado
- Git

### 1. Clonar o repositório
```bash
git clone git@github.com:juniorsousa53339-svg/desafio-itau-backend-jr.git
cd desafio-itau-backend-jr
git switch develop
```

### 2. Compilar e executar a aplicação
```bash
./mvnw clean spring-boot:run
```
A API estará acessível em: `http://localhost:8080`.

---

## 🧪 Como Rodar os Testes

Para executar toda a suíte de testes unitários e de integração:

```bash
./mvnw clean test
```

Para compilar apenas as classes de teste:
```bash
./mvnw test-compile
```

---

## 🐳 Como Rodar via Docker / Docker Compose

A aplicação está preparada para execução em container com Docker e PostgreSQL.

### Subir os serviços (API + PostgreSQL):
```bash
docker compose up -d --build
```

### Parar os serviços:
```bash
docker compose down
```

---

## 📖 Documentação da API (Swagger / OpenAPI)

Com a aplicação em execução, acesse a documentação interativa pelo navegador:

- **Swagger UI:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **OpenAPI JSON:** [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

---

## 📬 Exemplos de Chamadas à API

### 1. Listar todos os colaboradores
```bash
curl -X GET http://localhost:8080/employees
```
**Resposta esperada (`200 OK`):**
```json
[
  {
    "id": 1,
    "name": "Arnaldo Pereira",
    "email": "arnaldo@banco.com.br",
    "department": "Arquitetura"
  }
]
```

### 2. Cadastrar novo colaborador
```bash
curl -X POST http://localhost:8080/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Renato Pedigoni",
    "email": "renato@banco.com.br",
    "department": "E-commerce"
  }'
```
**Resposta esperada (`201 Created`):**
```json
{
  "id": 2,
  "name": "Renato Pedigoni",
  "email": "renato@banco.com.br",
  "department": "E-commerce"
}
```

### 3. Remover colaborador por ID
```bash
curl -X DELETE http://localhost:8080/employees/2
```
**Resposta esperada (`204 No Content`)**

---

## 📄 Licença e Entrega

Projeto desenvolvido por **Luciano Junior** para avaliação técnica do Banco Itaú.
