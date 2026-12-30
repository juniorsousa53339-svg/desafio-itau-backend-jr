# Instruções para Agentes de IA (`AGENTS.md`)

Este arquivo é o ponto de entrada principal do projeto para agentes de IA (Claude Code, Cursor, Copilot, Codex, Gemini CLI e outros). Ele define o contexto operacional, o roteamento por tarefas, as regras arquiteturais e as restrições que todo agente deve respeitar.

---

## 1. Stack e Versões do Projeto

- **Linguagem:** Java 17+
- **Framework:** Spring Boot 4.2.1 (versão estável oficial do Spring Initializr do projeto)
- **Persistência:** Spring Data JPA com H2 e Flyway migrations
- **Validação:** Bean Validation (`jakarta.validation`)
- **Documentação da API:** Springdoc OpenAPI / Swagger UI
- **Build Tool:** Apache Maven via Maven Wrapper (`./mvnw`)
- **Containerização:** Docker e Docker Compose
- **Testes:** JUnit 5, Mockito, AssertJ

---

## 2. Regra das Camadas (Arquitetura Hexagonal / Ports & Adapters)

A arquitetura do software deve manter isolamento rigoroso entre as camadas:

```text
Adapters de Entrada (Web/REST)  ──┐
                                  ├──>  Portas de Entrada (Application Use Cases)
                                  │           │
                                  │           v
                                  │     Domínio (Regras de Negócio e Invariantes)
                                  │           ^
                                  │           │
Adapters de Saída (Persistência) ──┴──>  Portas de Saída (Repository Interfaces)
```

### Regras de dependência:
1. **Domínio (`domain`):** Não depende de nenhum framework (sem anotações Spring, JPA, Hibernate ou Jakarta REST). Contém entidades de negócio ricas, value objects e exceções de domínio.
2. **Aplicação (`application`):** Orquestra os casos de uso. Depende apenas do Domínio e define as Portas (interfaces de entrada e saída). Não conhece detalhes de banco ou HTTP.
3. **Adaptadores de Entrada (`adapters.in.web`):** Controladores REST, DTOs de entrada/saída, validações Bean Validation. Chamam os casos de uso pelas portas de entrada.
4. **Adaptadores de Saída (`adapters.out.persistence`):** Entidades JPA, repositórios Spring Data e classes adaptadoras que implementam as portas de saída do domínio/aplicação.
5. **Proibição Expressa:** Controllers nunca acessam repositórios diretamente. Regras de negócio nunca residem em controllers.

---

## 3. Convenções de Nomes e de Testes

- **Classes Java:** PascalCase (ex: `CreateEmployeeUseCase`, `EmployeeResponse`).
- **Métodos e Variáveis:** camelCase (ex: `findEmployeeByEmail`, `employeeRepository`).
- **Pacotes:** minúsculos sem sublinhados desnecessários.
- **Testes Unitários:** sufixo `Test` (ex: `EmployeeTest`, `CreateEmployeeUseCaseTest`).
- **Nomenclatura de Testes:** formato comportamental descritivo: `deveCadastrarColaboradorQuandoDadosForemValidos()` ou `shouldReturnErrorWhenEmailAlreadyExists()`.
- **Estratégia de Testes:**
  - Todo critério de aceitação de `docs/spec.md` deve ter pelo menos um teste automatizado.
  - Testes devem verificar comportamento de negócio e asserções reais, não apenas verificar se um mock foi invocado.

---

## 4. Comandos para Compilação e Testes

Todo comando deve utilizar o wrapper local do Maven:

- **Compilar sem rodar testes:**
  ```bash
  ./mvnw clean compile
  ```
- **Rodar a suíte de testes:**
  ```bash
  ./mvnw clean test
  ```
- **Compilar classes de teste:**
  ```bash
  ./mvnw test-compile
  ```
- **Iniciar a aplicação localmente com H2, Swagger UI e console:**
  ```bash
  ./mvnw spring-boot:run -Dspring-boot.run.profiles=h2
  ```
- **Empacotar a aplicação em JAR:**
  ```bash
  ./mvnw clean package -DskipTests
  ```

---

## 5. Roteamento por Tarefa da Arquitetura de IA

Antes de responder ou executar qualquer tarefa, o agente deve consultar `PROJECT_STATUS.md`, `CLOUD.md` e classificar a demanda:

| Tipo de Tarefa | Agente Responsável | Skills Obrigatórias | Workflow Correspondente | Rules Principais |
|---|---|---|---|---|
| Análise de requisito / especificação | Mentor | `decision-analysis` | `engineering-lifecycle` | `workflow` |
| Consulta de API Java / Spring | Mentor | `official-documentation` | `engineering-lifecycle` | `workflow` |
| Implementação de código Java | Mentor | `official-documentation` | `engineering-lifecycle` | `architecture`, `coding-standards`, `workflow` |
| Estratégia e criação de testes | Test Engineer | `official-documentation` | `engineering-lifecycle` | `testing`, `security`, `workflow` |
| Code review de diffs / arquitetura | Code Reviewer | `decision-analysis` | `engineering-lifecycle` | `architecture`, `coding-standards`, `security` |
| Retomada de sessão / troca de IA | — | — | `context-handoff` | `workflow` |
| Preparação manual de commits | — | `git-commit-assistant` | `engineering-lifecycle` | `workflow` |

Catálogo detalhado de componentes: `cloud/README.md`. As skills ficam em `.claude/skills/`; `/verificar-entrega` confere build, testes e critérios de aceite.

---

## 6. O que o Agente NÃO Deve Fazer (Anti-Patterns)

- ❌ **Vibe coding:** Gerar blocos gigantes de código sem planejamento, sem testes e sem explicação didática.
- ❌ **"Crie o projeto inteiro":** Nunca tentar implementar controllers, casos de uso, domínio e persistência em um único passo.
- ❌ **Violar a arquitetura hexagonal:** Nunca colocar anotações `@Entity` ou `@Table` em entidades do domínio puro.
- ❌ **Entidades anêmicas:** Nunca criar classes de domínio contendo apenas getters e setters sem regras de validação.
- ❌ **Regra de negócio em controller:** Controllers nunca realizam checagem de unicidade, cálculo ou regra de negócio.
- ❌ **Mocks vazios:** Nunca criar testes que apenas verificam chamadas a mocks sem asserções de resultado ou comportamento.
- ❌ **Ações destrutivas ou automáticas no Git:** Nunca executar `git commit`, `git push`, merge ou rebase sem autorização explícita do desenvolvedor.
- ❌ **Ampliar o escopo:** Nunca adicionar funcionalidade fora do `docs/prd.md` sem decisão explícita do desenvolvedor.
- ❌ **Trocar a versão do Java:** O projeto é Java 17; corrigir o build em vez de exigir um JDK mais novo.
- ❌ **Mudanças grandes de uma vez:** Alterar em blocos pequenos, que o desenvolvedor consiga revisar e commitar por funcionalidade.
- ❌ **Vazar credenciais:** Nunca inserir tokens, chaves ou senhas em arquivos do repositório ou prompts.
