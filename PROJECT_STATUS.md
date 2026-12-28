# Status do Projeto (`PROJECT_STATUS.md`)

## Objetivo do Projeto

Construir uma API RESTful de gerenciamento de colaboradores para o Desafio Técnico de Engenheiro(a) de Software Júnior do Banco Itaú, aplicando Java 17, Spring Boot 3.x, Arquitetura Hexagonal, DDD, SOLID, testes automatizados comportamentais, OpenAPI/Swagger e Docker.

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

### 1. O que já está concluído agora:
- Toda a infraestrutura documental de IA, regras, skills, workflows, prompts, spec e README.

### 2. O que depende diretamente da implementação do software (Fase 2):
- [ ] Ajustar versão do Spring Boot no `pom.xml` para 3.x.
- [ ] Desenhar e criar os pacotes da Arquitetura Hexagonal (`domain`, `application`, `adapters.in.web`, `adapters.out.persistence`, `infrastructure.config`).
- [ ] Implementar Entidade rica `Employee` e Value Object de e-mail no domínio.
- [ ] Implementar Portas e Casos de Uso (`CreateEmployee`, `ListEmployees`, `DeleteEmployee`).
- [ ] Implementar Controllers REST e DTOs com validação Bean Validation.
- [ ] Implementar Adaptadores JPA com PostgreSQL e migrações Flyway.
- [ ] Implementar testes unitários (JUnit 5 + Mockito) cobrindo todos os critérios de aceitação.
- [ ] Criar `Dockerfile` e `docker-compose.yml`.

### 3. O que só poderá ser finalizado no encerramento do projeto (Fase 3):
- [ ] Preenchimento final dos números de tempo e % de código gerado no `AI_USAGE.md`.
- [ ] Validação do link do Swagger UI e dos comandos curl com a aplicação rodando.
- [ ] Validação final da execução containerizada via Docker.
- [ ] Exportação opcional das sessões higienizadas para `docs/ai-sessions/`.
- [ ] Merge final da branch `develop` para `main` com tag de entrega.

---

## Decisões Arquiteturais Registradas

1. **GitFlow:** Branches `main` (produção/estável) e `develop` (desenvolvimento ativo). Commits manuais com mensagens em português seguindo Conventional Commits.
2. **Spring Boot:** Estritamente versão 3.x (exigência formal do edital).
3. **Arquitetura de Software:** Arquitetura Hexagonal (Ports & Adapters) proporcional e enxuta, com domínio isolado de anotações de frameworks.
4. **Camada de IA:** 3 agentes focados (Mentor, Reviewer, Test Engineer), 3 skills reutilizáveis e prompts padronizados, com total transparência e supervisão humana.
5. **OmniRoute:** Documentado como serviço local de roteamento do ambiente, sem confundir com orquestrador de arquivos markdown do projeto.

---

## Última Atividade Realizada

Finalização e auditoria completa da Etapa 1 (Arquitetura e Infraestrutura de IA), com a criação do `README.md`, `docs/prd.md`, `docs/spec.md`, catálogo de prompts em `cloud/prompts/`, expansão completa do `AGENTS.md`, preenchimento das 10 seções do `AI_USAGE.md` e mapeamento de pendências futuras.

---

## 🎯 Próximo Passo Exato (Para Início da Nova Sessão)

> **Iniciar a Fase 2 (Arquitetura de Software):**
> 1. Ajustar a versão do Spring Boot no `pom.xml` para 3.x.
> 2. Desenhar e criar **exclusivamente a estrutura de pacotes da Arquitetura Hexagonal** (`domain`, `application`, `adapters.in.web`, `adapters.out.persistence`, `infrastructure.config`).
> 3. **Não criar classes, entidades ou interfaces antecipadamente.** Validar e aprovar a estrutura de pacotes antes de qualquer implementação de funcionalidade.

---

## Protocolo de Retomada de Sessão

Qualquer modelo ou agente que assumir a próxima sessão deve seguir a seguinte ordem de leitura:
1. `AGENTS.md` (regras gerais, comandos e anti-patterns).
2. `PROJECT_STATUS.md` (estado atual e próximo passo exato).
3. `CLOUD.md` (visão geral técnica e decisões).
4. `docs/spec.md` (especificação da API).
5. Executar `git status` e verificar a branch atual (`develop`).
