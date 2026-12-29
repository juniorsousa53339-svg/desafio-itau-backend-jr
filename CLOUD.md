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

- **Fase 1 (Arquitetura e Infraestrutura de IA):** Concluída e auditada.
  - Contexto central, diário oficial `AI_USAGE.md` (10 seções do desafio) e `AGENTS.md` completos.
  - Agentes especializados (`mentor`, `code-reviewer`, `test-engineer`), rules e skills estruturados em `cloud/`.
  - Prompts reutilizáveis catalogados em `cloud/prompts/`.
  - `README.md`, `docs/prd.md` e `docs/spec.md` disponíveis.
- **Fase 2 (Arquitetura de Software e Implementação):** Pronta para iniciar em nova sessão, começando pelo planejamento e criação exclusiva dos pacotes da Arquitetura Hexagonal.

## Requisitos Principais

- Java 17 ou superior.
- Spring Boot 4.2.1 (versão estável oficial do Spring Initializr do projeto).
- JPA com PostgreSQL (produção/Docker) e H2 (testes).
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

## Próximos Passos (Fase 2)

1. Manter e validar a versão do Spring Boot 4.2.1 no `pom.xml`.
2. Desenhar e criar exclusivamente a estrutura de pacotes da Arquitetura Hexagonal.
3. Validar a organização dos pacotes antes de iniciar a implementação das classes.
