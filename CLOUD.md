# Contexto do projeto

## Identificação

- Projeto: Employee API
- Desafio: teste técnico para Engenheiro de Software Júnior do Banco Itaú
- Repositório: `desafio-itau-backend-jr`
- Branch de desenvolvimento: `develop`
- Branch estável: `main`

## Objetivo

Construir uma API interna para cadastrar, listar e remover colaboradores, demonstrando boas práticas de engenharia de software, DDD, SOLID, testes automatizados, documentação e execução containerizada.

## Estado atual

O projeto está no esqueleto inicial gerado pelo Spring Boot. A API de colaboradores ainda não foi implementada.

A infraestrutura de contexto da IA está sendo criada antes da implementação da aplicação.

## Requisitos principais

- Java 17 ou superior.
- Spring Boot 3.x, conforme o desafio.
- JPA com H2 ou PostgreSQL.
- Bean Validation.
- Swagger/OpenAPI.
- Execução via Docker.
- Endpoints `GET /employees`, `POST /employees` e `DELETE /employees/{id}`.
- Nome, e-mail e departamento obrigatórios.
- E-mail válido e único.
- Testes unitários cobrindo as regras de negócio e critérios de aceite.
- Arquitetura DDD com Clean ou Hexagonal Architecture.
- `README.md`, `AI_USAGE.md`, arquivo de contexto e documentação da especificação.

## Arquitetura planejada da aplicação

A aplicação deverá utilizar Arquitetura Hexagonal de forma proporcional ao escopo:

- `domain`: regras e comportamento do negócio.
- `application`: casos de uso e portas.
- `adapters`: entrada HTTP, DTOs e tratamento de respostas.
- `infrastructure`: persistência, configurações e integrações técnicas.

O domínio não deverá depender de Spring MVC, JPA ou detalhes de infraestrutura.

## Arquitetura de trabalho com IA

A IA será utilizada como parceira de engenharia, não como substituta da decisão humana.

O fluxo será:

```text
análise → especificação → planejamento → implementação colaborativa
→ testes → revisão → documentação → atualização do status
```

A arquitetura de IA será organizada progressivamente com contexto, regras, agentes e skills. Os agentes não são componentes da API e não devem ser misturados aos pacotes da aplicação.

## Uso do OmniRoute

O OmniRoute será tratado como uma camada externa de roteamento entre provedores e modelos configurados pelo desenvolvedor. Ele pode contribuir para flexibilidade, disponibilidade e fallback conforme a configuração do ambiente.

A continuidade do projeto não será atribuída automaticamente ao OmniRoute. Ela dependerá dos arquivos versionados, do histórico Git, das regras do projeto e da capacidade do agente de consultar esses arquivos. Tokens e disponibilidade não são infinitos.

Nenhuma chave, token ou configuração sensível deve ser versionada.

## Fontes técnicas prioritárias

Os agentes deverão priorizar documentação oficial compatível com as versões utilizadas:

- Java: https://docs.oracle.com/en/java/
- Spring Boot: https://docs.spring.io/spring-boot/index.html
- Spring Framework: https://docs.spring.io/spring-framework/reference/

Fontes complementares devem ser identificadas como complementares. Quando a compatibilidade de versão não for verificada, a resposta deve declarar a incerteza.

## Decisões pendentes

- Confirmar e ajustar a versão do Spring Boot para uma versão 3.x compatível com o desafio.
- Definir H2 para testes, PostgreSQL para execução principal ou outra estratégia justificada.
- Revisar e manter a estrutura de `cloud/agents/`, `cloud/rules/` e `cloud/skills/` conforme o fluxo evoluir.
- Definir a especificação funcional e técnica antes da implementação da API.

## Regras de colaboração

- Analisar antes de implementar.
- Discutir decisões relevantes e seus trade-offs.
- Não modificar arquivos sem autorização explícita do desenvolvedor.
- Não fazer commits automaticamente.
- Preferir mudanças pequenas, verificáveis e explicáveis.
- Atualizar este contexto e `PROJECT_STATUS.md` após etapas relevantes.
