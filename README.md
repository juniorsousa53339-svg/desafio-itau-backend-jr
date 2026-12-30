# Employee API

[![CI](https://github.com/juniorsousa53339-svg/desafio-itau-backend-jr/actions/workflows/ci.yml/badge.svg)](https://github.com/juniorsousa53339-svg/desafio-itau-backend-jr/actions/workflows/ci.yml)

API REST interna para gerenciar colaboradores, desenvolvida para um desafio técnico de Engenheiro(a) de Software Júnior (Banco Itaú) com **Java 17**, **Spring Boot**, **DDD** e **Arquitetura Hexagonal**.

## Funcionalidades

| Método | Endpoint | Função | Sucesso |
|---|---|---|---|
| `POST` | `/employees` | Cadastrar colaborador | `201` + `Location` |
| `GET` | `/employees` | Listar colaboradores | `200` |
| `PUT` | `/employees/{id}` | Substituir os dados de um colaborador | `200` |
| `DELETE` | `/employees/{id}` | Remover colaborador | `204` |

`PUT` é uma extensão deliberada: o [PRD](docs/prd.md) deixa a edição fora de escopo. Não há consulta por ID.

### Regras de negócio

- Nome (até 100 caracteres), e-mail (até 150) e departamento (até 50) são obrigatórios.
- O e-mail precisa ter formato válido e é guardado em minúsculas.
- Dois colaboradores não podem ter o mesmo e-mail. A regra é verificada no caso de uso e garantida por `UNIQUE` no banco.
- O domínio do e-mail não é restrito, porque o PRD exige apenas formato válido e unicidade.

## Tecnologias

Java 17 · Spring Boot 4.2.1 · Spring Data JPA · H2 em memória · Flyway · Bean Validation · springdoc (Swagger) · Lombok · Maven Wrapper · JUnit 5, AssertJ e Mockito · JaCoCo · GitHub Actions

> O desafio cita Spring Boot 3.x; o uso da versão 4.2.1 foi autorizado pela pessoa responsável pelo teste.

## Arquitetura

Hexagonal (Ports & Adapters): as dependências apontam para o centro.

```mermaid
flowchart LR
    C([Cliente HTTP]) --> W[adapters/in/web<br/>Controller]
    W --> PI{{Portas de entrada}}
    PI --- S[application<br/>Services]
    S --> D((domain<br/>Employee, Email))
    S --> PO{{Porta de saída}}
    P[adapters/out/persistence<br/>Adapter JPA] -. implementa .-> PO
    P --> H[(H2)]
```

```text
src/main/java/.../employeeapi/
├── domain/            Employee, Email (value object) e exceções
├── application/       commands, portas de entrada/saída e services
├── adapters/in/web/   controller, DTOs, mapper e tratamento de erros
├── adapters/out/persistence/  adapter, mapper, entidade JPA e repositório
└── infrastructure/    configuração (beans dos casos de uso e OpenAPI)
```

### Decisões e motivos

| Decisão | Motivo | Custo aceito |
|---|---|---|
| Entidade JPA separada de `Employee` | Domínio sem JPA | Um mapper a mais |
| Services sem anotações do Spring, registrados em `UseCaseConfig` | Testar com `new` e um repositório falso | Um método de configuração por caso de uso |
| `Email` como value object | Validação e normalização em um só lugar | Conversão nas bordas |
| Unicidade no service e no banco | Mensagem clara e proteção contra cadastros simultâneos | Regra verificada duas vezes |
| Só `PUT` para atualizar | Evitar a semântica de `null` do `PATCH` | O cliente envia todos os campos |

## Como executar

Pré-requisitos: JDK 17 e Git.

```bash
git clone https://github.com/juniorsousa53339-svg/desafio-itau-backend-jr.git
cd desafio-itau-backend-jr
./mvnw spring-boot:run -Dspring-boot.run.profiles=h2
```

O perfil `h2` habilita o Swagger e o console do banco. Sem ele, a API funciona e os dois ficam desligados.

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI: http://localhost:8080/v3/api-docs
- Console H2: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:employeeapi`, usuário `sa`, sem senha)

Os dados ficam em memória e **são perdidos quando a aplicação encerra**.

### Nota sobre Java 17 e cgroups

O JDK 17.0.2 pode falhar ao ler cgroups v2 em alguns Linux. O Maven já passa `-XX:-UseContainerSupport` na execução e nos testes. Ao rodar o JAR direto nesse JDK, use `java -XX:-UseContainerSupport -jar target/*.jar`, ou atualize o JDK 17.

## Exemplos de chamadas

```bash
curl -i -X POST http://localhost:8080/employees \
  -H "Content-Type: application/json" \
  -d '{"name":"Arnaldo Pereira","email":"arnaldo@banco.com.br","department":"Arquitetura"}'

curl http://localhost:8080/employees

curl -X PUT http://localhost:8080/employees/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Arnaldo Pereira","email":"arnaldo@banco.com.br","department":"E-commerce"}'

curl -i -X DELETE http://localhost:8080/employees/1
```

Resposta do cadastro:

```json
{"id":1,"name":"Arnaldo Pereira","email":"arnaldo@banco.com.br","department":"Arquitetura"}
```

### Erros

`400` para dados inválidos, `404` para colaborador inexistente e `409` para e-mail duplicado:

```json
{
  "timestamp": "2026-12-30T12:57:58Z",
  "status": 409,
  "error": "Conflict",
  "message": "E-mail já cadastrado",
  "path": "/employees",
  "details": []
}
```

Erros do próprio protocolo (`405`, `415`, rota inexistente) usam o formato padrão do Spring.

## Testes

Verificação completa (build, testes e chamadas HTTP reais), também disponível como a skill `/verificar-entrega`:

```bash
bash scripts/verificar-entrega.sh
```

Somente os testes:

```bash
./mvnw clean verify
```

São 18 testes. O relatório de cobertura fica em `target/site/jacoco/index.html`.

| Nível | O que verifica |
|---|---|
| Domínio | invariantes de `Employee` e `Email` |
| Caso de uso (Mockito) | não salva e-mail duplicado |
| Persistência (H2) | salvar, buscar, remover e unicidade |
| HTTP (MockMvc) | contrato dos endpoints e códigos de erro |
| Documentação | endpoints obrigatórios no OpenAPI |

## Docker

O projeto tem `Dockerfile` (multi-stage, usuário sem privilégios) e `docker-compose.yml`. Validado localmente com `bash scripts/smoke-test.sh` após o `up`. O CI também constrói a imagem, sobe o Compose e roda `scripts/smoke-test.sh` contra o container.

```bash
docker compose up -d --build
docker compose down
```

## CI

O [GitHub Actions](.github/workflows/ci.yml) roda a cada push e pull request: build, testes, relatório JaCoCo como artefato e, em seguida, o teste da aplicação em container.

## Desenvolvimento com IA

Usei agentes de IA como ferramenta de produtividade, com o **OmniRoute** como roteador de modelos (NVIDIA, Claude Code e ChatGPT).

- **Minha parte:** participei da arquitetura hexagonal e dos contratos, defini e validei as regras de negócio, direcionei os agentes com contexto e documentação oficial, revisei e corrigi o que produziram e validei a aplicação (testes, Swagger e container).
- **Parte da IA:** redigiu a maior parte do código, cerca de 80% das linhas, além de testes e documentação.
- **Minha estimativa de participação (não auditada):** 80% nas decisões de arquitetura e técnicas e 30% no desenvolvimento do código, contando direção, implementação, revisão, correção e testes.

Decisões, prompts, erros corrigidos e o método de medição estão no [`AI_USAGE.md`](AI_USAGE.md); as instruções dadas ao agente, no [`AGENTS.md`](AGENTS.md).

## Documentos

[PRD](docs/prd.md) · [Especificação](docs/spec.md) · [Status](PROJECT_STATUS.md)
