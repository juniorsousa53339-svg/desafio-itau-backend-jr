# Especificação técnica — Employee API

## Status

Rascunho inicial para revisão antes da criação dos pacotes da aplicação. Este documento transforma o PRD em critérios verificáveis sem antecipar classes ou implementações.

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

### Remover colaborador

Comportamento esperado:

- remover o colaborador identificado pelo caminho;
- retornar o status HTTP definido para remoção bem-sucedida;
- retornar erro consistente quando o identificador não existir.

## Contrato HTTP preliminar

Os status codes e o formato final de erro ainda devem ser validados durante o planejamento dos adaptadores HTTP. A decisão deve ser registrada antes da implementação.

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

## Decisões pendentes

- Confirmar a versão estável de Spring Boot 3.x a utilizar.
- Escolher H2, PostgreSQL ou ambos conforme o custo-benefício.
- Definir os status codes e o contrato de erro.
- Definir estratégia de migração e persistência.
- Definir a estrutura final dos pacotes antes de criar classes.

## Fora do escopo desta etapa

- Criar classes da aplicação.
- Criar pacotes Java da Arquitetura Hexagonal.
- Implementar controllers, casos de uso ou entidades.
- Configurar banco, Docker ou Swagger.
