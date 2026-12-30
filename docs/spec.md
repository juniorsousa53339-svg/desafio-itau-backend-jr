# Especificação técnica — Employee API

## Objetivo

API REST para cadastrar, listar e remover colaboradores ([PRD](prd.md)), com DDD, SOLID e Arquitetura Hexagonal proporcional ao escopo.

**Extensão ao PRD:** atualização completa com `PUT`. O PRD deixa a edição fora de escopo; o `PATCH` chegou a ser especificado e foi removido para não ampliar ainda mais o escopo.

## Contrato HTTP

| Operação | Sucesso | Erros |
|---|---|---|
| `POST /employees` | `201`, corpo e `Location` | `400`, `409` |
| `GET /employees` | `200`, `[]` se vazio | — |
| `PUT /employees/{id}` | `200` | `400`, `404`, `409` |
| `DELETE /employees/{id}` | `204` | `400`, `404` |

Corpo de `POST` e `PUT`: `name`, `email` e `department`, todos obrigatórios. Resposta: `id`, `name`, `email`, `department`.

Erros tratados pela aplicação têm `timestamp`, `status`, `error`, `message`, `path` e `details`, sem stack trace nem SQL.

`Location` identifica o recurso criado, mas não existe `GET /employees/{id}`.

## Regras de domínio

- Nome obrigatório, até 100 caracteres.
- E-mail obrigatório, em formato válido, até 150 caracteres, guardado em minúsculas.
- Departamento obrigatório, até 50 caracteres.
- Espaços no início e no fim do nome e do departamento são removidos.
- E-mail único, verificado no caso de uso e por restrição no banco.
- Uma atualização inválida não altera nenhum campo.

## Critérios de aceitação

| ID | Critério | Verificação |
|---|---|---|
| CA-01 | Listar colaboradores | `EmployeeControllerTest` |
| CA-02 | Cadastrar colaborador válido | `EmployeeControllerTest` |
| CA-03 | Remover colaborador | `EmployeeControllerTest` |
| CA-04 | Campos obrigatórios | `EmployeeControllerTest`, `EmployeeTest` |
| CA-05 | E-mail válido | `EmailTest`, `EmployeeControllerTest` |
| CA-06 | E-mail único | `CreateEmployeeServiceTest`, `EmployeePersistenceAdapterTest`, `EmployeeControllerTest` |
| CA-07 | Remover inexistente retorna erro | `EmployeeControllerTest` |
| CA-08 | API documentada com OpenAPI | `EmployeeApiInfrastructureTest` |
| CA-09 | Executar via Docker | `scripts/smoke-test.sh` contra o container, localmente e no job `docker` do CI |
| CA-10 | Atualizar com PUT | `EmployeeControllerTest`, `EmployeeTest` |

## Decisões

- Spring Boot 4.2.1, autorizado pela pessoa responsável pelo teste; Java 17.
- H2 em memória em desenvolvimento e testes; Flyway controla o schema.
- DTOs e commands separados por operação.
- Um único `application.properties`, sem perfis. Swagger e console H2 ficam ligados para a avaliação; em produção, deveriam ser desligados.
- `id` exposto na resposta por ser uma API interna; isso não substitui autorização.
