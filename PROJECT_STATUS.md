# Status do Projeto (`PROJECT_STATUS.md`)

## Objetivo do Projeto

Construir uma API RESTful de gerenciamento de colaboradores para o Desafio Técnico de Engenheiro(a) de Software Júnior do Banco Itaú, aplicando Java 17, Spring Boot 4.2.1, Arquitetura Hexagonal, DDD, SOLID, testes automatizados comportamentais, OpenAPI/Swagger e Docker.

---

## Estado das Etapas

### ✅ ETAPA 1 — Infraestrutura e Arquitetura de IA (CONCLUÍDA)
- [x] Repositório Git local configurado com GitFlow (`main` e `develop`).
- [x] Conexão remota SSH configurada e sincronizada com o GitHub.
- [x] Análise aprofundada do edital (`teste junior.md`).
- [x] Extração do PRD oficial para `docs/prd.md`.
- [x] Construção da especificação funcional e técnica em `docs/spec.md`.
- [x] `AGENTS.md` completo: stack, comandos Maven, regras de camadas, convenções e anti-patterns.
- [x] `AI_USAGE.md` completo com as 10 seções obrigatórias do desafio e análise do OmniRoute.
- [x] Contexto técnico centralizado em `CLOUD.md`.
- [x] `README.md` raiz criado com instruções completas, comandos, Docker, Swagger e curl.
- [x] Agentes especializados criados em `cloud/agents/` (`mentor`, `code-reviewer`, `test-engineer`).
- [x] Rules permanentes criadas em `cloud/rules/` (`architecture`, `coding-standards`, `testing`, `security`, `workflow`).
- [x] Skills reutilizáveis criadas em `cloud/skills/` (`official-documentation`, `decision-analysis`, `git-commit-assistant`).
- [x] Workflows criados em `cloud/workflows/` (`engineering-lifecycle`, `context-handoff`).
- [x] Catálogo de prompts reutilizáveis criado em `cloud/prompts/`.
- [x] Auditoria final de consistência e alinhamento com o edital.

---

## 📋 Mapeamento de Pendências para as Próximas Sessões

### 1. Concluído — Etapa 1, documentação e infraestrutura de IA:
- Análise do desafio, PRD, especificação e contexto técnico.
- `AGENTS.md`, `AI_USAGE.md`, agents, rules, skills e workflows.
- GitFlow configurado em `main` e `develop`.

### 2. Concluído — Commit inicial da arquitetura:
- Commit `bc34a44` registrado na `develop` e sincronizado com `origin/develop`.
- Estrutura de pacotes Hexagonal criada em `domain`, `application`, `adapters` e `infrastructure`.
- Ports, Commands, DTOs, mappers, services, controller e adaptadores foram preparados como esqueletos.
- Classes principais restauradas na árvore Java correta.
- Spring Boot 4.2.1, H2, Flyway, Docker, Docker Compose, CI e JaCoCo preparados.
- Perfil de teste configurado para H2; perfil local `h2` habilita Swagger UI e console.
- Suíte estrutural compilada e o contexto Spring executado localmente em teste básico.
- H2 configurado como banco único para execução local, testes e Docker; console e Swagger/OpenAPI habilitados somente pelo perfil explícito `h2`.

### 3. Pendente — implementação funcional:
- [ ] Implementar entidade rica `Employee` e Value Object `Email`.
- [ ] Implementar Ports de entrada e saída e os cinco casos de uso.
- [ ] Implementar controller REST, DTOs completos, mappers e exception handler.
- [ ] Implementar entidade JPA, repositório Spring Data e adaptador de persistência.
- [ ] Implementar unicidade do e-mail com verificação da aplicação e constraint no banco.
- [ ] Implementar PUT/PATCH e fechar os contratos HTTP.
- [ ] Implementar testes unitários e de integração dos critérios CA-01 a CA-11.
- [ ] Validar Docker, Docker Compose, H2 e pipeline em execução.
- [x] Validar Swagger UI/OpenAPI em execução local com perfil H2.

### 3. O que só poderá ser finalizado no encerramento do projeto (Fase 3):
- [ ] Preenchimento final dos números de tempo e % de código gerado no `AI_USAGE.md`.
- [ ] Validação do link do Swagger UI e dos comandos curl com a aplicação rodando.
- [ ] Validação final da execução containerizada via Docker.
- [ ] Exportação opcional das sessões higienizadas para `docs/ai-sessions/`.
- [ ] Merge final da branch `develop` para `main` com tag de entrega.

---

## Decisões Arquiteturais Registradas

1. **Persistência:** H2 em memória é o banco exclusivo; o perfil `h2` habilita Swagger UI e console.
2. **GitFlow:** Branches `main` (produção/estável) e `develop` (desenvolvimento ativo). Commits manuais com mensagens em português seguindo Conventional Commits.
3. **Spring Boot:** versão 4.2.1, conforme decisão aprovada para o projeto.
4. **Arquitetura de Software:** Arquitetura Hexagonal (Ports & Adapters) proporcional e enxuta, com domínio isolado de anotações de frameworks.
5. **Camada de IA:** 3 agentes focados (Mentor, Reviewer, Test Engineer), 3 skills reutilizáveis e prompts padronizados, com total transparência e supervisão humana.
6. **OmniRoute:** Documentado como serviço local de roteamento do ambiente, sem confundir com orquestrador de arquivos markdown do projeto.
7. **Requests e Commands:** DTOs separados por operação; Commands transportam dados mínimos da aplicação.
8. **Identificador público:** manter `Long id` no `EmployeeResponse` nesta API interna. Ocultar o ID não substitui autorização ou controle de acesso.
9. **PATCH:** preservar campos omitidos; campos informados devem ser validados. Confirmar o tratamento de `null` antes da implementação.

---

## Última Atividade Realizada

H2 configurado como único banco suportado para aplicação, testes e Docker. O console e o Swagger/OpenAPI são habilitados pelo perfil local explícito `h2`. O starter `spring-boot-h2console` permite disponibilizar `/h2-console` no Spring Boot 4.2. As classes de teste de configuração foram esvaziadas conforme decisão do desenvolvedor; a validação desta etapa limita-se à compilação das classes.

---

## 🎯 Próximo Passo Exato (Para Início da Nova Sessão)

> A documentação e configuração de H2 foram ajustadas; testes de configuração estão vazios por decisão do desenvolvedor. Não houve execução de testes nesta etapa. OpenJ9 não está configurado; o runtime é Eclipse Temurin no Docker e o JDK instalado localmente.
>
> **Próxima fase: implementar a lógica de negócio:**
> 1. Confirmar contrato HTTP e semântica de PATCH antes de escrever endpoints.
> 2. Implementar `Employee`, `Email` e exceções de domínio.
> 3. Implementar casos de uso, adaptadores JPA e HTTP.
> 4. Implementar testes comportamentais dos critérios CA-01 a CA-11.

---

## Protocolo de Retomada de Sessão

Qualquer modelo ou agente que assumir a próxima sessão deve seguir a seguinte ordem de leitura:
1. `AGENTS.md` (regras gerais, comandos e anti-patterns).
2. `PROJECT_STATUS.md` (estado atual e próximo passo exato).
3. `CLOUD.md` (visão geral técnica e decisões).
4. `docs/spec.md` (especificação da API).
5. Executar `git status` e verificar a branch atual (`develop`).
