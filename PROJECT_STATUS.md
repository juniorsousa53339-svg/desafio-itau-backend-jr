# Status do projeto

Atualizado em 30/12/2026.

## Concluído

- [x] `POST`, `GET`, `PUT` e `DELETE` de colaboradores.
- [x] Domínio com invariantes, casos de uso e persistência com H2 e Flyway.
- [x] Tratamento de erros `400`, `404` e `409`.
- [x] Swagger/OpenAPI.
- [x] Docker Compose validado localmente em 30/12/2026, com `scripts/smoke-test.sh` sem falhas (CA-09).
- [x] 18 testes passando no Java 17.
- [x] Commits separados por funcionalidade, enviados para `develop`.
- [x] Documentação revisada com base no código.
- [x] CI verde na `main`, incluindo o teste da aplicação em container.
- [x] `develop` integrada na `main`; repositório público.

## Pendente

- [ ] Revisão final da documentação.

## Opcional

- PostgreSQL e Testcontainers.
- Exportar sessões para `docs/ai-sessions/`.
- Remover `.mcp.json` do repositório.
