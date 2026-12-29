# Retomada de sessão — Employee API

## Estado atual

- Branch ativa: `develop`
- Working tree: consultar `git status` antes de continuar; existem alterações locais não commitadas na configuração H2 e documentação.
- Banco exclusivo: H2 em memória; testes de configuração foram esvaziados por decisão do desenvolvedor.
- Commit: `bc34a44 feat: adicionar arquitetura hexagonal inicial`
- Branch remota sincronizada: `origin/develop`

## O que já foi concluído

- H2 em memória como banco exclusivo; perfil local `h2` habilita Swagger UI e console.
- README atualizado com execução local, URLs e informações sobre OpenJ9 (não configurado).
- Análise do desafio, PRD e especificação.
- Infraestrutura documental de IA em `AGENTS.md`, `AI_USAGE.md`, `cloud/`, `PROJECT_STATUS.md` e `CLOUD.md`.
- Estrutura Hexagonal em `domain`, `application`, `adapters/in/web`, `adapters/out/persistence` e `infrastructure`.
- Ports, Commands, DTOs, services, mappers, controller e adaptadores foram preparados como esqueletos.
- Spring Boot 4.2.1, Java 17, H2, Flyway, Docker, Docker Compose, CI e JaCoCo definidos no projeto.
- Migração `V1__create_table_employees.sql` criada com unicidade de e-mail.
- `./mvnw clean test` validou o estado estrutural e o contexto Spring básico.

## Decisões aprovadas

- H2 em memória é o banco exclusivo para execução local, testes e Docker.
- Manter Spring Boot 4.2.1.
- Manter Arquitetura Hexagonal proporcional ao desafio.
- Separar Requests por operação: criação, substituição PUT e atualização PATCH.
- Separar Commands por caso de uso e transportar apenas dados necessários.
- Separar Services por caso de uso.
- Manter `Long id` em `EmployeeResponse` nesta API interna.
- PUT substitui os dados obrigatórios.
- PATCH preserva campos omitidos e valida campos informados.
- Unicidade de e-mail: verificação na aplicação para UX e constraint UNIQUE no banco para concorrência.
- Contrato HTTP: POST 201, GET/PUT/PATCH 200, DELETE 204, 400 validação, 404 inexistente e 409 duplicidade.
- Erros públicos não devem expor stack traces ou detalhes de SQL.

## Pendente

- Implementar `Employee` rico e `Email` com validação/normalização.
- Implementar casos de uso e portas de persistência.
- Implementar controllers, mappers, exception handler e contratos HTTP.
- Implementar entidade JPA, repositório Spring Data e adaptador de persistência.
- Implementar os testes comportamentais dos critérios CA-01 a CA-11.
- Validar Docker, Docker Compose, Swagger e H2 em execução.
- Decidir e registrar a semântica de `null` no PATCH antes da implementação.
- Preencher métricas finais e intervenções reais no `AI_USAGE.md`.

## Próximo passo exato

Confirmar a semântica de PATCH e o contrato HTTP e implementar a entidade de domínio `Employee` com `Email`, seus invariantes e testes unitários.

Depois seguir por este fluxo:

1. Domínio e testes unitários.
2. Portas e casos de uso.
3. Persistência JPA e Flyway.
4. Adapter HTTP e exception handler.
5. Testes de integração e comportamento.
6. Docker, Swagger e pipeline em execução.

## Regra para nova sessão

Não presuma que Docker, Swagger, testes funcionais ou implementação de negócio estão concluídos. Leia `PROJECT_STATUS.md`, `CLOUD.md`, `docs/spec.md` e o estado Git real antes de continuar.
