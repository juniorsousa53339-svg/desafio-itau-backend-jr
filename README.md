# Employee API

[![CI](https://github.com/juniorsousa53339-svg/desafio-itau-backend-jr/actions/workflows/ci.yml/badge.svg)](https://github.com/juniorsousa53339-svg/desafio-itau-backend-jr/actions/workflows/ci.yml)

API REST interna para gerenciar colaboradores, desenvolvida para um desafio técnico de Engenheiro(a) de Software Júnior (Banco Itaú) com **Java 17**, **Spring Boot**, **DDD** e **Arquitetura Hexagonal**.

## Começo rápido

Com Docker (não precisa de JDK):

```bash
git clone https://github.com/juniorsousa53339-svg/desafio-itau-backend-jr.git
cd desafio-itau-backend-jr
docker compose up -d --build
```

Depois abra o **Swagger UI: http://localhost:8080/swagger-ui.html**. O primeiro build demora mais, porque baixa as dependências. Para encerrar: `docker compose down`.

### Roteiro de teste pelo Swagger

Em cada operação, clique em **Try it out**, preencha e clique em **Execute**.

| Passo | Operação | Entrada | Esperado |
|---|---|---|---|
| 1 | `POST /employees` | `{"name":"Arnaldo Pereira","email":"arnaldo@banco.com.br","department":"Arquitetura"}` | `201` e o `id` gerado |
| 2 | `GET /employees` | — | `200` com o colaborador |
| 3 | `POST /employees` | o mesmo corpo do passo 1 | `409` e-mail duplicado |
| 4 | `POST /employees` | `{"name":"","email":"invalido","department":""}` | `400` com os campos em `details` |
| 5 | `PUT /employees/{id}` | o `id` do passo 1 e outro departamento | `200` |
| 6 | `DELETE /employees/{id}` | o `id` do passo 1 | `204` |
| 7 | `DELETE /employees/{id}` | o mesmo `id` | `404` |

## Diferenciais do desafio

| Diferencial | Onde ver |
|---|---|
| Docker Compose | [`docker-compose.yml`](docker-compose.yml) |
| CI com teste da aplicação em container | [`ci.yml`](.github/workflows/ci.yml) |
| Cobertura de testes (JaCoCo) | `target/site/jacoco/index.html` e artefato do CI |
| Migrations (Flyway, com H2) | [`db/migration`](src/main/resources/db/migration) |
| Skills reutilizadas no projeto | [`.claude/skills/`](.claude/skills/), explicadas no [`AI_USAGE.md`](AI_USAGE.md) |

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
- Espaços no início e no fim do nome e do departamento são removidos.
- O e-mail precisa ter formato válido e é guardado em minúsculas.
- Dois colaboradores não podem ter o mesmo e-mail. A regra é verificada no caso de uso e garantida por `UNIQUE` no banco.
- O domínio do e-mail não é restrito, porque o PRD exige apenas formato válido e unicidade.

## Tecnologias

Java 17 · Spring Boot 4.2.1 · Spring Data JPA · H2 em memória · Flyway · Bean Validation · springdoc (Swagger) · Lombok · Maven Wrapper · JUnit 5, AssertJ e Mockito · Actuator · JaCoCo · Docker · GitHub Actions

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

## Executar sem Docker

Pré-requisitos: JDK 17 e Git.

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=h2
```

No Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=h2"
```

Se a porta 8080 estiver ocupada, acrescente `-Dspring-boot.run.arguments=--server.port=8081` e use essa porta nos endereços.

O perfil `h2` habilita o Swagger e o console do banco. Sem ele, a API funciona e os dois ficam desligados.

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI: http://localhost:8080/v3/api-docs
- Saúde da aplicação (Actuator): http://localhost:8080/actuator/health
- Console H2: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:employeeapi`, usuário `sa`, sem senha)

O console H2 é para a execução sem Docker: por padrão ele recusa conexões vindas de fora do container.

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

São 20 testes. O relatório de cobertura fica em `target/site/jacoco/index.html`.

| Nível | O que verifica |
|---|---|
| Domínio | invariantes de `Employee` e `Email` |
| Casos de uso (Mockito) | cadastro válido, e-mail duplicado e remoção de inexistente |
| Persistência (H2) | o banco rejeita e-mail duplicado |
| HTTP (MockMvc) | contrato dos endpoints e códigos de erro |
| Documentação | endpoints obrigatórios e status no OpenAPI |

Os critérios de aceite e o teste de cada um estão na [especificação](docs/spec.md).

## Docker

O [`Dockerfile`](Dockerfile) é multi-stage e roda com usuário sem privilégios. O Compose ativa o perfil `h2` e publica a porta apenas em `127.0.0.1`. O CI constrói a imagem, sobe o Compose e roda `scripts/smoke-test.sh` contra o container. Para repetir localmente, com a aplicação no ar:

```bash
bash scripts/smoke-test.sh
```

## CI

O [GitHub Actions](.github/workflows/ci.yml) roda a cada push e pull request: build, testes, relatório JaCoCo como artefato e, em seguida, o teste da aplicação em container.

## Desenvolvimento com IA

Usei agentes de IA como ferramenta de produtividade, com o **OmniRoute** como roteador de modelos (NVIDIA, Claude Code e ChatGPT).

**Minha participação**

- **Arquitetura e decisões:** participei do desenho hexagonal e dos contratos, mantive o Spring Boot 4.2.1 e reduzi a atualização a um `PUT`.
- **Regras de negócio:** defini e validei o que entra no domínio e o que fica de fora.
- **Direcionamento técnico:** escrevi os prompts e o contexto do agente e exigi documentação oficial.
- **Correções:** barrei a troca para Java 25 e pedi o enxugamento de testes redundantes.
- **Revisão e validação:** revisei grupos de alterações antes dos commits, testei pelo Swagger e subi o container.

**Participação da IA:** redigiu a maior parte do código, dos testes e da documentação.

Minha estimativa (não auditada) é de **80% nas decisões de arquitetura e técnicas** e **30% no desenvolvimento do código, com 70% da IA**, contando direção, implementação, revisão, correção e testes. Isso é participação, não autoria de linhas: a medição por linha está na seção 9 do [`AI_USAGE.md`](AI_USAGE.md).

As instruções dadas ao agente estão no [`AGENTS.md`](AGENTS.md). [`CLOUD.md`](CLOUD.md) e a pasta [`cloud/`](cloud/README.md) guardam o contexto e os papéis dos agentes; não são infraestrutura de nuvem.

## Documentos

[PRD](docs/prd.md) · [Especificação](docs/spec.md) · [Status](PROJECT_STATUS.md)
