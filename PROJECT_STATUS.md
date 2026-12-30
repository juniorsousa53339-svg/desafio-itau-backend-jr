# Status do projeto

Atualizado em 30/12/2026.

## Concluído

- [x] `POST`, `GET`, `PUT` e `DELETE` de colaboradores.
- [x] Domínio com invariantes, casos de uso e persistência com H2 e Flyway.
- [x] Tratamento de erros `400`, `404` e `409`.
- [x] Swagger/OpenAPI com os status de sucesso e erro.
- [x] 24 testes passando no Java 17.
- [x] Docker Compose validado a partir de um clone limpo da `main`, com `scripts/smoke-test.sh` sem falhas (CA-09).
- [x] Ajustes finais integrados na `main`, com CI verde.
- [x] Revisão do código, pacote por pacote.
- [x] Testes de erro do `PUT` (dados inválidos, tamanho máximo e JSON malformado).
- [x] Configuração unificada em um único `application.properties`.
- [x] README com começo rápido, roteiro do Swagger e diferenciais.
- [x] Repositório no GitHub com histórico preservado.

## Pendente

- [ ] Merge da `develop` na `main` e conferência do CI, incluindo o teste em container.
- [ ] Conferir o Swagger UI no navegador antes de entregar.

## Opcional

- PostgreSQL e Testcontainers.
- Spring Boot Admin.
- Exportar sessões para `docs/ai-sessions/`.
