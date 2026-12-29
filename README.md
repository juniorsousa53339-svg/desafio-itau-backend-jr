# Employee Management API (`employee-api`)

API RESTful para gerenciamento de colaboradores internos do Banco Itaú, desenvolvida em **Java com Spring Boot**, aplicando **Domain-Driven Design (DDD)**, **Arquitetura Hexagonal (Ports & Adapters)**, princípios **SOLID**, **testes automatizados** e execução containerizada via **Docker**.

Este projeto faz parte do Desafio Técnico para Engenheiro(a) de Software Júnior do Banco Itaú e adota uma esteira profissional de desenvolvimento assistida por Inteligência Artificial.

---

## 🛠️ Tecnologias e Ferramentas

- **Linguagem:** Java 17+
- **Framework:** Spring Boot 4.2.1
- **Persistência:** Spring Data JPA / Hibernate
- **Banco de Dados:** H2 em memória para execução local, testes e Docker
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

### 2. Compilar e executar a aplicação local com H2
Selecione explicitamente o perfil `h2` para habilitar o console e Swagger UI:
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=h2
```
O objetivo `spring-boot:run` desativa a detecção de containers somente na JVM da aplicação (`-XX:-UseContainerSupport`) para contornar uma falha de leitura de cgroups v2 observada no Oracle JDK 17.0.2. Isso desativa a detecção de limites e métricas de recursos do container nessa execução local; a compilação continua direcionada ao Java 17. Em Docker, a aplicação usa a JVM da imagem e não recebe essa opção.

A aplicação usa H2 em memória. A API estará acessível em `http://localhost:8080`; sem perfil `h2`, o banco continua sendo H2, mas o console e a documentação interativa permanecem desabilitados.

### IntelliJ IDEA
Recarregue o projeto pelo painel Maven para sincronizar as dependências e resolver as anotações Spring. Configure um JDK 17+ como **Project SDK** e também como **JRE do Maven Runner**. Se iniciar pela configuração Spring Boot da IDE usando o Oracle JDK 17.0.2 e ocorrer novamente a falha de cgroups, adicione `-XX:-UseContainerSupport` em **Run/Debug Configurations → VM options**, ou selecione um JDK mais recente.

Os dados do H2 são reiniciados quando a aplicação encerra e não persistem entre execuções. O processo Java/container usa Eclipse Temurin; OpenJ9 não está configurado neste projeto.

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

O Docker Compose executa somente a API; o H2 em memória fica dentro do processo da aplicação.

### Subir a aplicação:
```bash
docker compose up -d --build
```

### Parar os serviços:
```bash
docker compose down
```

---

## 📖 Documentação da API (Swagger / OpenAPI)

Com a aplicação em execução pelo perfil local explícito `h2` (consulte a seção anterior), acesse:

- **Swagger UI:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html) (o caminho `/swagger-ui.html` também redireciona)
- **OpenAPI JSON:** [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)
- **Console H2:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

No formulário do console H2, use JDBC URL `jdbc:h2:mem:employeeapi;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE`, usuário `sa` e senha em branco. O console e o Swagger estão desabilitados fora do perfil local `h2`. O console é uma ferramenta de desenvolvimento e não deve ser exposto em produção. O OpenAPI ainda não lista operações, pois os métodos do controller não foram implementados.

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

## 📦 Commit manual

Depois de revisar as alterações, você pode prepará-las e fazer o commit manualmente na branch `develop`:

```bash
git status
git diff
git add README.md AGENTS.md CLOUD.md PROJECT_STATUS.md AI_USAGE.md docs/prd.md docs/spec.md docs/SESSION_HANDOFF.md pom.xml Dockerfile docker-compose.yml src/main/resources src/test/java

git diff --cached --check
git diff --cached
git commit -m "chore: padronizar persistencia com H2"
```

Revise o diff staged antes de confirmar o commit.

---

## 📄 Licença e Entrega

Projeto desenvolvido por **Luciano Junior** para avaliação técnica do Banco Itaú.
