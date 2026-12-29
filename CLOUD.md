# Contexto do Projeto (`CLOUD.md`)

## Identificação

- **Projeto:** Employee API (`employee-api`)
- **Desafio:** Teste Técnico para Engenheiro(a) de Software Júnior do Banco Itaú
- **Repositório:** `desafio-itau-backend-jr`
- **Branch de desenvolvimento:** `develop`
- **Branch estável:** `main`

## Objetivo

Construir uma API RESTful interna para cadastrar, listar e remover colaboradores, demonstrando boas práticas de engenharia de software, DDD, SOLID, Arquitetura Hexagonal, testes automatizados, documentação com Swagger e execução containerizada com Docker.

## Estado Atual do Projeto

- **Banco de dados:** H2 em memória como única tecnologia de persistência configurada.
- **Fase 1 (Arquitetura e Infraestrutura de IA):** Concluída e auditada.
  - Contexto central, diário oficial `AI_USAGE.md`, `AGENTS.md`, agents, rules, skills e workflows disponíveis.
  - `README.md`, `docs/prd.md` e `docs/spec.md` disponíveis.
- **Fase 2A (Estrutura arquitetural):** Concluída.
  - Commit inicial `bc34a44` na `develop` e sincronizado com `origin/develop`.
  - Pacotes Hexagonal, esqueleto de ports, commands, DTOs, services, adapters e infraestrutura criados.
  - Docker, Docker Compose, CI, Jacoco e perfis de ambiente preparados.
- **Fase 2B (Implementação funcional):** Pendente e pronta para iniciar após a confirmação do contrato HTTP.

## Requisitos Principais

- Java 17 ou superior.
- Spring Boot 4.2.1 (versão estável oficial do Spring Initializr do projeto).
- JPA com H2 em memória para execução local, testes e Docker.
- Bean Validation (`jakarta.validation`).
- Swagger/OpenAPI interativo.
- Execução containerizada via Docker / Docker Compose.
- Endpoints: `GET /employees`, `POST /employees`, `PUT /employees/{id}`, `PATCH /employees/{id}` e `DELETE /employees/{id}`.
- Campos obrigatórios: `name`, `email` e `department`.
- E-mail válido e estritamente único.
- Testes unitários com JUnit 5 e Mockito cobrindo regras de negócio e critérios de aceitação.
- Arquitetura DDD com Arquitetura Hexagonal (Ports & Adapters).
- `README.md`, `AI_USAGE.md`, `AGENTS.md`, `docs/prd.md` e `docs/spec.md`.

## Arquitetura Planejada da Aplicação (Hexagonal)

A aplicação utilizará Arquitetura Hexagonal de forma proporcional e enxuta:

- **`domain`:** Entidade rica `Employee`, invariantes e regras de negócio puras (isoladas de Spring e JPA).
- **`application`:** Casos de uso e portas (interfaces) de entrada e saída.
- **`adapters.in.web`:** Controllers REST, DTOs de entrada e saída, tratamento global de erros.
- **`adapters.out.persistence`:** Entidades JPA, repositórios Spring Data e adaptadores de banco de dados.

## Camada de Roteamento Local (OmniRoute)

O OmniRoute é um serviço local utilizado como recurso adicional do ambiente de desenvolvimento (iniciado no terminal via `OmniRoute` e monitorado via dashboard). Ele funciona como proxy entre a interface `claude` e diferentes provedores/modelos.

Ele não se confunde nem se integra internamente aos arquivos markdown do repositório: o roteamento de tarefas, agentes e regras reside no repositório versionado (`AGENTS.md`, `cloud/`).

## Fontes Técnicas Oficiais

Os agentes devem consultar estritamente:
- Java: https://docs.oracle.com/en/java/
- Spring Boot: https://docs.spring.io/spring-boot/index.html
- Spring Framework: https://docs.spring.io/spring-framework/reference/

## Próximos Passos (Fase 2B)

1. Fechar o contrato HTTP e a semântica de PATCH.
2. Implementar `Employee`, `Email` e invariantes de domínio.
3. Implementar use cases e ports de persistência.
4. Implementar adaptadores JPA e HTTP com exception handling.
5. Implementar testes comportamentais dos critérios CA-01 a CA-11.
6. Validar Docker, Compose, Swagger e H2 em execução.

## Decisões já aprovadas

- Mantém-se Spring Boot 4.2.1.
- Requests e Commands permanecem separados por operação nesta etapa.
- `EmployeeResponse` mantém `Long id` como identificador público interno.
- PUT substitui os dados obrigatórios; PATCH atualiza apenas campos informados.
- O campo omitido em PATCH é preservado; a regra para `null` deve ser confirmada antes da implementação.
