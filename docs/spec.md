# Especificação técnica — Employee API

## Status

Especificação atualizada para a arquitetura aprovada, incluindo PUT e PATCH.

## Objetivo técnico

Construir uma API REST para gerenciar colaboradores, aplicando DDD, princípios SOLID e Arquitetura Hexagonal proporcional ao escopo.

## Casos de uso

### Cadastrar colaborador

Entrada mínima:

```json
{
  "name": "Arnaldo Pereira",
  "email": "arnaldo@banco.com.br",
  "department": "Arquitetura"
}
```

Comportamento esperado:

- aceitar dados válidos;
- rejeitar nome ausente ou em branco;
- rejeitar e-mail ausente ou em branco;
- rejeitar departamento ausente ou em branco;
- rejeitar e-mail inválido;
- rejeitar e-mail já cadastrado;
- persistir e retornar o colaborador criado conforme o contrato definido.

### Listar colaboradores

Comportamento esperado:

- retornar os colaboradores cadastrados;
- retornar uma coleção vazia quando não houver colaboradores;
- não expor dados além do contrato público definido.

### Atualizar colaborador com PUT

- Substituir integralmente os dados identificados pelo ID.
- Rejeitar campos obrigatórios ausentes ou inválidos.
- Rejeitar e-mail já utilizado por outro colaborador.
- Retornar erro consistente quando o ID não existir.

### Atualizar colaborador com PATCH

- Atualizar somente os campos informados.
- Preservar os campos não informados.
- Rejeitar valores inválidos e e-mail utilizado por outro colaborador.
- Retornar erro consistente quando o ID não existir.

### Remover colaborador

Comportamento esperado:

- remover o colaborador identificado pelo caminho;
- retornar o status HTTP definido para remoção bem-sucedida;
- retornar erro consistente quando o identificador não existir.

## Contrato HTTP aprovado para implementação

- `POST /employees`: `201 Created` e recomendação de `Location` para o recurso criado.
- `GET /employees`: `200 OK`, incluindo coleção vazia como `[]`.
- `PUT /employees/{id}`: `200 OK` após substituição completa.
- `PATCH /employees/{id}`: `200 OK` após atualização parcial.
- `DELETE /employees/{id}`: `204 No Content` após remoção.
- Dados inválidos: `400 Bad Request`.
- Colaborador inexistente: `404 Not Found`.
- E-mail duplicado: `409 Conflict`.
- Erros devem usar um formato público consistente, sem stack trace ou detalhes de SQL.

### Semântica do PATCH

- Campos não informados devem ser preservados.
- Campos informados devem respeitar Bean Validation e as invariantes do domínio.
- A diferença entre ausência e `null` deve ser decidida explicitamente antes da implementação do DTO.

## Regras de domínio

- Um colaborador precisa ter nome, e-mail e departamento.
- O e-mail precisa respeitar o formato válido adotado pela aplicação.
- O e-mail deve ser único.
- Regras de negócio não devem ficar exclusivamente no controller.
- A unicidade deve ser protegida também pela persistência para lidar com concorrência.

## Arquitetura planejada

A aplicação deverá ser organizada em quatro áreas conceituais:

- `domain`: entidade, comportamento e regras de negócio.
- `application`: casos de uso e portas de entrada/saída.
- `adapters`: entrada HTTP, DTOs e conversão de contratos.
- `infrastructure`: persistência JPA, configurações e integrações técnicas.

A direção de dependências deve apontar para o domínio. O domínio não deve depender de Spring MVC, JPA ou detalhes do banco.

## Critérios de aceitação

| ID | Critério | Teste esperado |
|---|---|---|
| CA-01 | É possível listar colaboradores | Teste de caso de uso e/ou integração HTTP |
| CA-02 | É possível cadastrar colaborador válido | Teste de caso de uso e/ou integração HTTP |
| CA-03 | É possível remover colaborador existente | Teste de caso de uso e/ou integração HTTP |
| CA-04 | Nome, e-mail e departamento são obrigatórios | Testes de validação para entradas ausentes/brancas |
| CA-05 | E-mail deve ser válido | Teste de formato inválido |
| CA-06 | E-mail não pode duplicar | Teste de regra e restrição de persistência |
| CA-07 | Colaborador inexistente produz erro consistente ao remover | Teste de caso de uso e/ou integração HTTP |
| CA-08 | API é documentada com OpenAPI | Verificação da documentação e endpoint Swagger |
| CA-09 | Aplicação executa via Docker | Verificação de build e execução do container |
| CA-10 | É possível atualizar integralmente via PUT | Teste do caso de uso e integração HTTP |
| CA-11 | É possível atualizar parcialmente via PATCH | Teste do caso de uso e integração HTTP |

## Decisões registradas

- Spring Boot 4.2.1 foi aprovado e permanece no projeto.
- H2 será usado como banco exclusivo em desenvolvimento, testes e Docker.
- Flyway será usado para migrations.
- Requests serão separados por operação; Commands serão separados por caso de uso.
- `EmployeeResponse` manterá `Long id` nesta API interna.
- PUT exige todos os campos obrigatórios; PATCH aceita campos opcionais.
- Resta decidir a semântica de `null` no PATCH antes da implementação.

## Estado desta especificação

- A estrutura arquitetural já foi criada e commitada em `bc34a44`.
- O comportamento funcional, os testes, a execução Docker e a validação Swagger continuam pendentes.
- Esta especificação deve ser usada como base da próxima implementação.
