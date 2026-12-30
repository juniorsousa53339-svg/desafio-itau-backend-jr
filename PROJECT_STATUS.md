# Status do projeto

Atualizado em 30/12/2026.

## Concluído

- [x] `POST`, `GET`, `PUT` e `DELETE` de colaboradores.
- [x] Domínio com invariantes, casos de uso e persistência com H2 e Flyway.
- [x] Tratamento de erros `400`, `404` e `409`.
- [x] Swagger/OpenAPI com os status de sucesso e erro.
- [x] 20 testes passando no Java 17.
- [x] Docker Compose validado localmente antes dos ajustes finais, com `scripts/smoke-test.sh` sem falhas (CA-09).
- [x] README com começo rápido, roteiro do Swagger e diferenciais.
- [x] Repositório no GitHub com histórico preservado.

## Pendente

- [ ] Revisão do código, pacote por pacote.
- [ ] Levar os ajustes finais da `develop` para a `main` e conferir o CI.
- [ ] Repetir o Docker Compose a partir de um clone limpo.

## Opcional

- PostgreSQL e Testcontainers.
- Spring Boot Admin.
- Exportar sessões para `docs/ai-sessions/`.
