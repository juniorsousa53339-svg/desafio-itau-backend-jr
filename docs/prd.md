# PRD — Employee API

## Origem

Documento baseado no desafio técnico para Engenheiro(a) de Software Júnior do Banco Itaú.

## Problema

As equipes controlam colaboradores em planilhas, sem padrão e sem integração.

## Objetivo

Disponibilizar uma API interna para cadastrar, listar e remover colaboradores, servindo como base para integrações futuras.

## Usuários

- Times internos.
- Outros sistemas do banco, por meio da API REST.

## Escopo

- Cadastro de colaborador.
- Listagem de colaboradores.
- Atualização integral de colaborador (PUT).
- Atualização parcial de colaborador (PATCH).
- Remoção de colaborador.

## Fora de escopo

- Autenticação e controle de acesso.
- Departamento como entidade própria.

## Regras de negócio

- Nome, e-mail e departamento são obrigatórios.
- O e-mail precisa ser válido.
- Não pode existir mais de um colaborador com o mesmo e-mail.

## Endpoints obrigatórios

| Método | Endpoint | Objetivo |
|---|---|---|
| GET | `/employees` | Listar colaboradores |
| POST | `/employees` | Cadastrar colaborador |
| PUT | `/employees/{id}` | Atualizar colaborador integralmente |
| PATCH | `/employees/{id}` | Atualizar colaborador parcialmente |
| DELETE | `/employees/{id}` | Remover colaborador |

## Modelo Employee

- `name` — String.
- `email` — String.
- `department` — String.

## Métrica de sucesso

A API deve ser documentada com Swagger/OpenAPI, testada e executável via Docker.

## Restrições tecnológicas

- Java 17 ou superior.
- Spring Boot 4.2.1 (versão estável mais atual gerada pelo Spring Initializr).
- JPA com H2 ou PostgreSQL.
- Bean Validation.
- Swagger/OpenAPI.
- Testes unitários com JUnit 5 e Mockito ou equivalente.
- Arquitetura DDD com Clean Architecture ou Hexagonal Architecture.
