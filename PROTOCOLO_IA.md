# PROTOCOLO_IA.md — Manual de continuidade da Employee API

> Documento temporário de transferência de contexto. Existe para que outra IA consiga continuar o Desafio Técnico de Engenheiro(a) de Software Júnior do Banco Itaú **sem acesso ao histórico de conversas** e **sem depender do OmniRoute**.
>
> Data de elaboração: 29 de dezembro de 2026.
> Base de evidência: código no disco, histórico Git e o documento original do desafio (`/home/luciano/Downloads/teste jr.md`, fora do repositório).
> Nenhuma linha de código foi alterada para produzir este documento.

---

## 0. Leia isto antes de qualquer coisa

### 0.1. Onde o projeto realmente está

O projeto **não está** no estado que `PROJECT_STATUS.md`, `CLOUD.md`, `docs/SESSION_HANDOFF.md`, `docs/spec.md` e `README.md` descrevem. Esses arquivos pararam em 29/12/2026 por volta das 12h–13h e ainda dizem que a implementação funcional "não começou". Desde então houve três commits de implementação.

| Fonte | O que afirma | O que o código mostra |
|---|---|---|
| `PROJECT_STATUS.md` (seção "Pendente") | Entidade `Employee`, Value Object `Email`, portas e casos de uso ainda não implementados | `Employee` e `Email` têm regras reais (commits `eae5266`, `03db917`); as portas de entrada e saída têm contratos reais (commit `1f3ffb5`); os *services* continuam vazios |
| `docs/spec.md` (linha 131) | "O comportamento funcional, os testes, a execução Docker e a validação Swagger continuam pendentes" | Verdadeiro para testes, Docker e Swagger; falso para o domínio, que já tem comportamento |
| `README.md` (linha 35) | "A implementação funcional dos casos de uso, endpoints, persistência e testes ainda está pendente" | Parcialmente verdadeiro: casos de uso, endpoints e persistência continuam esqueletos; o domínio não |
| `AI_USAGE.md` (seção 10) | "O documento OpenAPI ainda não lista paths: os métodos REST do controller continuam sem implementação" | Continua verdadeiro |

**Regra para a próxima IA:** quando um documento de status contradisser o código, o código vence. Atualizar esses documentos é uma pendência em si (ver seção 7), mas não deve ser feito junto com implementação de código sem autorização.

### 0.2. Estado Git no momento desta escrita

- Branch: `develop`.
- HEAD local = `origin/develop` = `1f3ffb534b7c9445adfe941429fcf35eff6367ca`.
- Não há commits locais à frente do remoto.
- **Há uma alteração não commitada** em `src/main/java/.../application/service/CreateEmployeeService.java`: um `import org.springframework.stereotype.Service;` adicionado e não utilizado. A classe continua `abstract` e vazia. Não remova nem complete esse arquivo sem entender que a mudança está fora do Git.
- A compilação foi verificada nesta sessão com `./mvnw -q test-compile` e terminou com código de saída 0. Isso prova apenas que o código compila, **não** que há testes passando: nenhuma classe de teste contém `@Test`.

### 0.3. O documento original do desafio não está no repositório

O edital foi lido de `/home/luciano/Downloads/teste jr.md`. Os documentos `docs/prd.md` e `docs/spec.md` foram derivados dele, mas **não são cópias fiéis**: os dois acrescentam PUT e PATCH, que o edital original declara fora de escopo. A seção 1 registra exatamente o que o edital diz e onde o projeto divergiu.

---

## 1. O documento original do Itaú

Fonte: `/home/luciano/Downloads/teste jr.md`, lido integralmente em 29/12/2026. Nada desta seção foi inferido.

### 1.1. Objetivo da aplicação

O banco precisa de uma aplicação interna para **gerenciar colaboradores**, permitindo que equipes cadastrem, consultem e removam funcionários, expondo uma **API RESTful** para integrações futuras com outros sistemas.

O PRD embutido no edital define o problema de origem: as equipes controlam colaboradores em planilhas, sem padrão e sem integração.

### 1.2. O que o desafio avalia de fato

O edital deixa explícito que avalia duas coisas ao mesmo tempo:

1. A capacidade de construir o backend com Java e Spring Boot, aplicando DDD, SOLID, boa arquitetura e testes, pronto para container.
2. **Como a pessoa trabalha com agentes de IA**: especificar antes de codificar, dar contexto em vez de pedir "faz tudo", revisar, testar e corrigir o que o agente entrega, e conseguir explicar cada linha do repositório.

Citação direta do edital: *"Vibe coding não é o que buscamos. Aceitar o que o agente gera sem ler, sem testar e sem entender é o principal motivo de reprovação neste desafio."* A ferramenta usada não pontua; o processo pontua.

### 1.3. Requisitos funcionais (obrigatórios)

Endpoints exigidos pelo edital, e somente estes:

| Método | Endpoint | Função |
|---|---|---|
| GET | `/employees` | Listar todos os funcionários |
| POST | `/employees` | Cadastrar novo funcionário |
| DELETE | `/employees/{id}` | Remover um funcionário |

Modelo `Employee`:

| Campo | Tipo |
|---|---|
| `name` | String |
| `email` | String |
| `department` | String |

Regras de negócio declaradas no PRD do edital:

- Nome, e-mail e departamento são obrigatórios.
- O e-mail precisa ser válido.
- Não pode existir dois colaboradores com o mesmo e-mail.

O exemplo de resposta do edital para `GET /employees` é uma lista JSON com `name`, `email` e `department` — **sem `id`**. O projeto decidiu incluir `id` (decisão 7 do `AI_USAGE.md`); isso é uma divergência consciente e deve ser mantida, não "corrigida" para bater com o exemplo.

### 1.4. O que o edital declara fora de escopo

Texto literal do PRD: *"Fora de escopo: autenticação, departamentos como entidade própria, edição de colaborador."*

Consequência direta: **PUT e PATCH não são requisitos do Itaú**. Foram adicionados pelo projeto em `docs/prd.md` e `docs/spec.md` como extensão própria. Já existem contratos, DTOs e esqueletos para eles, então abandoná-los agora deixaria código morto. A orientação é terminá-los, mas **depois** dos três endpoints obrigatórios (ver seção 6).

### 1.5. Requisitos não funcionais e tecnológicos

Obrigatórios segundo o edital:

- Java 17+.
- Spring Boot **3.x** (ver divergência abaixo).
- JPA com banco H2 **ou** PostgreSQL.
- Bean Validation (o edital cita `@Email` e `@NotBlank` como exemplo).
- Swagger/OpenAPI documentando a API.
- Projeto pronto para execução via Docker.
- Testes unitários obrigatórios, cobrindo no mínimo a lógica de domínio ou de service, com JUnit 5 e Mockito ou equivalente. Cada critério de aceite da spec deve ter pelo menos um teste. Testes de integração são "bem-vindos", não obrigatórios.
- DDD obrigatório, com Clean Architecture **ou** Arquitetura Hexagonal, separação clara entre `domain`, `application`, `infrastructure` e `adapters` (ou similar), SOLID, e entidades não anêmicas — as regras de negócio encapsuladas nas entidades.

### 1.6. Requisitos arquiteturais

- DDD com entidades ricas.
- Clean Architecture ou Hexagonal, com a direção de dependências apontando para o domínio.
- SOLID.
- O exemplo de intervenção do próprio edital mostra a expectativa concreta: validação de e-mail duplicado **não** fica no controller; fica num caso de uso da camada `application`, consultando o e-mail por uma porta de repositório.

### 1.7. Critérios de avaliação

Não há uma rubrica numérica. O que o edital diz que será observado:

- Spec antes do prompt.
- Contexto dado ao agente em vez de "crie o projeto inteiro".
- Revisão, teste e correção do que o agente produz.
- Capacidade de explicar cada linha do repositório.
- `AGENTS.md` escrito para este projeto, não copiado de modelo genérico.
- `AI_USAGE.md` honesto, com no mínimo 3 intervenções documentadas.
- Anti-patterns explícitos: testes que só verificam chamada de mock, esconder o uso de IA, aceitar código sem entendê-lo.

### 1.8. Entregáveis obrigatórios

Estrutura exigida na raiz:

```text
/
├── AGENTS.md          (ou CLAUDE.md / regras da ferramenta)
├── AI_USAGE.md        (10 seções definidas pelo edital)
├── README.md
├── docs/
│   ├── prd.md         (cópia do PRD fornecido)
│   ├── spec.md
│   └── ai-sessions/   (opcional)
└── src/...
```

O `README.md` deve conter: como compilar e executar localmente, como rodar os testes, como rodar em Docker, exemplos de chamada (curl ou Postman), link do Swagger UI e resumo do trabalho com o agente apontando para `AI_USAGE.md`.

Entrega final: repositório Git público com o histórico de commits preservado, e o link enviado à equipe técnica. O e-mail de dúvidas no edital está mascarado (`desafio-tech-xxxx`); o endereço real não consta no documento e **não deve ser inventado**.

### 1.9. Diferenciais (explicitamente não obrigatórios)

- Spring Boot Admin.
- PostgreSQL com migrations (Flyway ou Liquibase).
- Testes com Testcontainers.
- Docker Compose.
- Pipeline CI/CD, mesmo simples.
- Relatório de cobertura com JaCoCo.
- Skill ou comando personalizado reutilizado no projeto.
- Sessões exportadas em `docs/ai-sessions/`.

### 1.10. Divergências já decididas entre o edital e o projeto

Estas decisões estão registradas no `AI_USAGE.md` e **não devem ser revertidas** por uma IA que "queira aderir ao edital":

| # | Edital diz | Projeto decidiu | Onde está registrado |
|---|---|---|---|
| 1 | Spring Boot 3.x | Spring Boot 4.2.1, versão do Spring Initializr, confirmada com os responsáveis pelo teste | `AI_USAGE.md`, decisão 1, commit `ce20d04` |
| 2 | Banco H2 ou PostgreSQL | H2 em memória como banco exclusivo de execução local, testes e Docker | commit `c6197c9` |
| 3 | Edição de colaborador fora de escopo | PUT e PATCH incluídos na spec do projeto | `docs/spec.md`, `docs/prd.md` |
| 4 | Exemplo de resposta sem `id` | `EmployeeResponse` expõe `Long id` | `AI_USAGE.md`, decisão 7 |
| 5 | Flyway é diferencial (junto de PostgreSQL) | Flyway adotado mesmo com H2 | `V1__create_table_employees.sql` |

O que já está feito entre os diferenciais: Docker Compose (`docker-compose.yml`), pipeline CI (`.github/workflows/ci.yml`), JaCoCo configurado no `pom.xml`, e skills em `cloud/skills/`. O que **não** foi feito e não deve ser iniciado sem pedido: Spring Boot Admin, PostgreSQL, Testcontainers, exportação de sessões para `docs/ai-sessions/`.

---

## 2. Auditoria do código atual

Pacote base: `com.github.juniorsousa53339_svg.employeeapi`.

Verificação feita lendo o conteúdo de cada arquivo, não apenas o nome. "Compila" foi confirmado com `./mvnw test-compile` nesta sessão.

### 2.1. Estrutura de pacotes

```text
src/main/java/com/github/juniorsousa53339_svg/employeeapi/
├── EmployeeApiApplication.java
├── domain/
│   ├── model/        Employee.java, Email.java
│   └── exception/    InvalidEmployeeDataException.java,
│                     EmployeeNotFoundException.java,
│                     EmailAlreadyExistsException.java
├── application/
│   ├── command/      CreateEmployeeCommand, UpdateEmployeeCommand, PatchEmployeeCommand
│   ├── ports/in/     cinco interfaces de caso de uso
│   ├── ports/out/    EmployeeRepositoryPort
│   └── service/      cinco classes abstratas VAZIAS
├── adapters/
│   ├── in/web/       EmployeeController (abstrata, vazia)
│   │   ├── dto/request/   Create, Update, Patch
│   │   ├── dto/response/  EmployeeResponse
│   │   ├── mapper/        EmployeeWebMapper (interface sem implementação)
│   │   ├── handler/       GlobalExceptionHandler (abstrata, vazia)
│   │   └── exception/     ApiErrorResponse
│   └── out/persistence/   EmployeePersistenceAdapter (abstrata, vazia)
│       ├── entity/        EmployeeJpaEntity (só o id)
│       ├── repository/    SpringDataEmployeeRepository (sem métodos próprios)
│       └── mapper/        EmployeePersistenceMapper (interface vazia)
└── infrastructure/
    ├── config/       UseCaseConfig, PersistenceConfig (vazias), OpenApiConfig (funcional)
    └── properties/   ApplicationProperties (record vazio)
```

`src/test/java` espelha essa estrutura com **13 classes de teste, todas sem nenhum método e sem `@Test`**.

### 2.2. Domínio — implementado e revisável

#### `domain/model/Employee.java` — IMPLEMENTADO

Entidade rica, sem anotação de framework. Dois construtores: um para colaborador novo (`id` nulo) e um para reconstrução de colaborador já persistido. Campos `name`, `email` (`Email`) e `department` são mutáveis por métodos de comportamento; `id` é `final`.

Invariantes aplicadas em todo ponto de entrada (construtores, `updateName`, `updateEmail`, `updateDepartment`, `updateDetails`):

- Nome obrigatório, não branco, no máximo 100 caracteres.
- E-mail obrigatório (não nulo); o formato é responsabilidade de `Email`.
- Departamento obrigatório, não branco, no máximo 50 caracteres.
- Violação lança `InvalidEmployeeDataException` com mensagem descritiva.

`updateDetails` valida os três campos antes de atribuir qualquer um, então uma atualização inválida não deixa o objeto pela metade.

Coerência arquitetural: correta. Não depende de Spring, JPA ou Jakarta.

Ajustes necessários: nenhum bloqueante. Observação menor — a validação de tamanho (100/50/150) não vem do edital; foi alinhada à migration `V1`, que usa exatamente esses limites. É uma boa decisão e deve ser preservada.

#### `domain/model/Email.java` — IMPLEMENTADO

Record com validação no construtor compacto. Regras: não nulo, não branco, comprimento máximo de 150, e casar com a expressão `^[^\s@]+@[^\s@]+\.[^\s@]+$`.

Ajustes necessários:

- **Não há normalização.** `"A@B.com"` e `"a@b.com"` são instâncias diferentes, e `record` compara por valor. A unicidade por e-mail ficará sensível a maiúsculas enquanto nada converter para minúsculas. Decisão em aberto (seção 5.2).
- Não há teste nenhum para esta classe. O commit `eae5266` se chama "validar e-mail corporativo", mas a regex aceita qualquer domínio (`gmail.com`, `x.y`), não apenas domínios corporativos. O nome do commit promete mais do que o código faz; não reforce essa expectativa na documentação futura.

#### `domain/exception/InvalidEmployeeDataException.java` — IMPLEMENTADO

`RuntimeException` com mensagem. Usada de verdade pelo domínio.

#### `domain/exception/EmployeeNotFoundException.java` — ESBOÇO

`RuntimeException` sem mensagem, sem campo `id` e sem construtor útil. Nenhuma linha de código a lança. Precisa ser completada quando os casos de uso de atualização e remoção forem escritos.

#### `domain/exception/EmailAlreadyExistsException.java` — ESBOÇO

Mesma situação: classe vazia, nunca lançada. A regra de unicidade ainda não existe em lugar nenhum do código Java; existe apenas como `UNIQUE` na migration.

### 2.3. Aplicação — contratos prontos, comportamento ausente

#### Portas de entrada — IMPLEMENTADAS como contrato

| Interface | Assinatura | Estado |
|---|---|---|
| `CreateEmployeeUseCase` | `Employee createEmployee(CreateEmployeeCommand)` | Contrato definido, sem implementação |
| `ListEmployeesUseCase` | `List<Employee> listEmployees()` | Contrato definido, sem implementação |
| `UpdateEmployeeUseCase` | `Employee updateEmployee(UpdateEmployeeCommand)` | Contrato definido, sem implementação |
| `PatchEmployeeUseCase` | `Employee patchEmployee(PatchEmployeeCommand)` | Contrato definido, sem implementação |
| `DeleteEmployeeUseCase` | `void deleteEmployee(Long id)` | Contrato definido, sem implementação |

#### `EmployeeRepositoryPort` — IMPLEMENTADA como contrato

```java
Employee save(Employee employee);
Optional<Employee> findById(Long id);
List<Employee> findAll();
void deleteById(Long id);
boolean existsByEmail(Email email);
boolean existsByEmailAndIdNot(Email email, Long employeeId);
```

O par `existsByEmail` / `existsByEmailAndIdNot` é a decisão correta para separar "e-mail já existe" (cadastro) de "e-mail pertence a outro colaborador" (atualização). Não substitua por um único método genérico.

#### Commands — IMPLEMENTADOS

Records simples e suficientes: `CreateEmployeeCommand(name, email, department)`, `UpdateEmployeeCommand(id, name, email, department)`, `PatchEmployeeCommand(id, name, email, department)`.

Limitação real do `PatchEmployeeCommand`: os quatro campos são `String` simples, então **não distingue campo omitido de campo enviado como `null`**. Os dois chegam como `null`. Essa é exatamente a decisão que `docs/spec.md` (linha 126) e `PROJECT_STATUS.md` (decisão 9) mandaram tomar antes de implementar o PATCH, e ela continua em aberto. Ver seção 5.3.

#### Services — ESQUELETO, não implementados

`CreateEmployeeService`, `ListEmployeesService`, `UpdateEmployeeService`, `PatchEmployeeService` e `DeleteEmployeeService` são classes `abstract`, sem campos, sem construtor e sem métodos. Não há orquestração, não há regra de aplicação, não há verificação de unicidade.

Problema concreto a corrigir na implementação: como estão `abstract` e não têm métodos, o Spring não tem o que instanciar. Além disso, o `CreateEmployeeService` no disco (não commitado) importa `@Service` sem usá-lo. A forma coerente com a arquitetura já escolhida é torná-los classes concretas, com construtor recebendo `EmployeeRepositoryPort`, sem anotação de framework se o `UseCaseConfig` fizer o registro como `@Bean`. Não invente injeção por anotação espalhada se a configuração centralizada já foi o caminho desenhado.

### 2.4. Adaptador de entrada web — contratos prontos, nada executável

#### DTOs de request — IMPLEMENTADOS

- `CreateEmployeeRequest`: `name`, `email`, `department`, com `@NotBlank` e `@Email`.
- `UpdateEmployeeRequest`: idêntico ao de criação.
- `PatchEmployeeRequest`: três campos sem `@NotBlank`, apenas `@Email` no e-mail. Correto para atualização parcial, mas combina com a limitação do command descrita acima.

Os DTOs **não** impõem os limites de 100/50/150 caracteres que o domínio impõe. Isso é aceitável — a fronteira rígida é o domínio —, mas a consequência é que um nome de 101 caracteres passa pela Bean Validation e só falha dentro do domínio, virando um 400 vindo de `InvalidEmployeeDataException` em vez de um erro de validação de campo. O `GlobalExceptionHandler` precisa tratar os dois caminhos com o mesmo formato de resposta.

#### `EmployeeResponse` — IMPLEMENTADO

Record com `id`, `name`, `email`, `department`.

#### `ApiErrorResponse` — IMPLEMENTADO

Record com `timestamp`, `status`, `error`, `message`, `path` e `details`. Formato público já escolhido; use-o em vez de criar outro.

#### `EmployeeWebMapper` — SÓ A INTERFACE

Declara `toCommand` para os três requests e `toResponse(Employee)`. Não existe classe que a implemente.

#### `EmployeeController` — ESQUELETO

`@RestController` com `@RequestMapping("/employees")`, classe `abstract`, sem nenhum método. Não há endpoint funcional. O `README.md` (linha 119) confirma: "O OpenAPI ainda não lista operações, pois os métodos do controller não foram implementados."

#### `GlobalExceptionHandler` — ESQUELETO

`@RestControllerAdvice` abstrato com dois métodos abstratos (`handleValidationException`, `handleDomainException`) sem `@ExceptionHandler`. Não trata nada. Do jeito que está, também não é instanciável pelo Spring.

### 2.5. Adaptador de saída — persistência esboçada

#### `EmployeeJpaEntity` — INCOMPLETA e hoje incoerente com o banco

Tem `@Entity`, `@Table(name = "employees")` e somente o campo `id`. **Não tem `name`, `email` nem `department`.** Como `application.properties` define `spring.jpa.hibernate.ddl-auto=validate`, no momento em que a aplicação subir o Hibernate vai comparar o mapeamento com a tabela criada pelo Flyway e falhar, porque a tabela tem quatro colunas e a entidade declara uma. Este é o primeiro defeito real que a próxima etapa de persistência precisa corrigir.

#### `SpringDataEmployeeRepository` — ESBOÇO

Estende `JpaRepository<EmployeeJpaEntity, Long>` e não declara nenhum método. Faltam as consultas derivadas para `existsByEmail` e `existsByEmailAndIdNot`.

#### `EmployeePersistenceMapper` — INTERFACE VAZIA

Sem métodos. Precisa converter `Employee` ↔ `EmployeeJpaEntity`, lembrando que o e-mail de domínio é um `Email` e o da entidade JPA será `String`.

#### `EmployeePersistenceAdapter` — ESQUELETO

Classe `abstract` que implementa `EmployeeRepositoryPort` sem implementar nenhum método. Não compilaria se não fosse abstrata: é a abstração que está segurando a compilação. Ao torná-la concreta, os seis métodos da porta passam a ser obrigatórios.

### 2.6. Infraestrutura

| Arquivo | Estado | Observação |
|---|---|---|
| `EmployeeApiApplication` | Implementado | `@SpringBootApplication` padrão |
| `application.properties` | Implementado | H2 em memória `jdbc:h2:mem:employeeapi`, Flyway ligado, `ddl-auto=validate`, `open-in-view=false`, console H2 e Swagger **desligados** por padrão |
| `application-h2.properties` | Implementado | Liga console H2 em `/h2-console` e Swagger |
| `application-test.properties` | Implementado | H2 separado (`employeeapi-test`), console e Swagger desligados |
| `V1__create_table_employees.sql` | Implementado | `id BIGINT IDENTITY`, `name VARCHAR(100) NOT NULL`, `email VARCHAR(150) NOT NULL UNIQUE`, `department VARCHAR(50) NOT NULL` |
| `OpenApiConfig` | Implementado | `@OpenAPIDefinition` com título, versão e descrição. Não há anotação de operação porque não há endpoint |
| `UseCaseConfig` | Vazio | `@Configuration` sem `@Bean`. É aqui que os services devem ser registrados |
| `PersistenceConfig` | Vazio | Ponto previsto para registrar o adaptador de persistência |
| `ApplicationProperties` | Record vazio | `@ConfigurationProperties(prefix = "employee-api")` sem campos. Não há `application.properties` com esse prefixo, então hoje não faz nada. Não crie campos sem uma propriedade real para ler |

### 2.7. Build, container e pipeline

| Arquivo | Estado | Verificado? |
|---|---|---|
| `pom.xml` | Spring Boot 4.2.1, Java 17, JaCoCo 0.8.13, dependências de web, JPA, Flyway, validation, actuator, H2, `spring-boot-h2console`, springdoc-openapi 3.2.1, Lombok | Compilação verificada. **Lombok não é usado por nenhuma classe** — é dependência sem uso atual |
| `Dockerfile` | Build multi-stage com `eclipse-temurin:17-jdk`, JAR executado por usuário não-root (`employee-api`, uid 10001), porta 8080 | **Não executado nesta sessão.** Existência do arquivo não significa que a imagem sobe |
| `docker-compose.yml` | Sobe só a API com `SPRING_PROFILES_ACTIVE=h2`, porta publicada apenas em `127.0.0.1:8080` | **Não executado** |
| `.github/workflows/ci.yml` | Em push e pull request roda `./mvnw clean verify` com Temurin 17 e publica o relatório JaCoCo | **Não executado.** Como `verify` gera o relatório e os testes estão vazios, o pipeline tende a ficar verde sem provar comportamento nenhum |

O `pom.xml` adiciona `-XX:-UseContainerSupport` apenas ao `spring-boot-maven-plugin`, para contornar uma falha de leitura de cgroups v2 no JDK local (commit `ade26bd`). Essa flag **não** entra na imagem Docker, e não deve entrar.

### 2.8. Testes — nenhum implementado

Treze classes, zero métodos, zero anotações de teste:

| Classe | O que o comentário promete | O que contém |
|---|---|---|
| `EmployeeTest` | Cenários de validação e invariantes | Vazio |
| `CreateEmployeeServiceTest` | Testes comportamentais do cadastro | Vazio |
| `ListEmployeesServiceTest` | Testes da listagem | Vazio |
| `UpdateEmployeeServiceTest` | Testes do PUT | Vazio |
| `PatchEmployeeServiceTest` | Testes do PATCH | Vazio |
| `DeleteEmployeeServiceTest` | Testes da remoção | Vazio |
| `EmployeeControllerTest` | Contratos HTTP dos cinco endpoints | Vazio |
| `EmployeePersistenceAdapterTest` | Integração do adaptador de persistência | Vazio |
| `EmployeeApiInfrastructureTest` | Contexto e configuração dos ambientes | Vazio |
| `EmployeeApiApplicationTests` | (sem comentário) | Vazio |
| `DefaultProfileExposureTests` | (sem comentário) | Vazio |

`EmployeeApiApplicationTests` e `DefaultProfileExposureTests` **tinham conteúdo e foram esvaziados de propósito** no commit `c6197c9`, por decisão do desenvolvedor registrada no `PROJECT_STATUS.md`. Não reponha esses testes assumindo que foram perdidos por engano; pergunte antes.

Consequência prática: `./mvnw clean test` deve terminar verde hoje e isso não significa nada. O edital exige teste por critério de aceite, e a spec lista CA-01 a CA-11. A cobertura real desses critérios hoje é zero.

### 2.9. Documentação de apoio já existente

Não recriar; ler antes de agir:

- `AGENTS.md` — regras de camada, comandos Maven, anti-patterns.
- `cloud/rules/architecture.md`, `coding-standards.md`, `testing.md`, `security.md`, `workflow.md`.
- `cloud/agents/` — `mentor.md`, `code-reviewer.md`, `test-engineer.md`.
- `cloud/skills/` — `official-documentation`, `decision-analysis`, `git-commit-assistant`.
- `cloud/workflows/` — `engineering-lifecycle.md`, `context-handoff.md`.

---

## 3. Responsabilidades por camada

Esta seção descreve o que **deve** existir, não apenas o que existe. Os exemplos mostram a forma esperada; não são código para colar sem revisão.

### 3.1. Domain

O que mora aqui: tudo que continua verdadeiro mesmo que o banco e o HTTP deixem de existir.

- **Entidades.** `Employee` protege seus próprios invariantes. Quem chama `updateName("")` recebe exceção; ninguém de fora precisa lembrar de validar antes.
- **Value objects.** `Email` existe porque o formato do e-mail é uma regra com identidade própria, reusada na criação e na atualização. Não crie value objects para `name` ou `department`: são strings com validação simples e a regra do projeto (`cloud/rules/architecture.md`) proíbe abstração sem benefício demonstrável.
- **Enums.** Não há nenhum hoje e o domínio não pede nenhum. Departamento é `String` de propósito: o edital exclui "departamento como entidade própria". Não transforme departamento em enum ou tabela.
- **Regras de negócio.** Obrigatoriedade, formato e limites de tamanho de nome, e-mail e departamento. A unicidade de e-mail **não** cabe aqui: a entidade não tem como saber o que já está persistido.
- **Exceções de domínio.** Sinalizam violação de regra para as camadas de fora traduzirem. Não carregam status HTTP.

O teste de pureza é simples: `domain` não pode importar `org.springframework`, `jakarta.persistence`, `jakarta.servlet` nem `io.swagger`. Hoje não importa, e deve continuar assim.

```java
// Correto: a entidade rejeita sozinha um estado inválido.
employee.updateDepartment("   ");   // lança InvalidEmployeeDataException

// Errado: validar no controller e deixar a entidade aceitar qualquer coisa.
if (department.isBlank()) return badRequest();
employee.setDepartment(department);
```

### 3.2. Application

O que mora aqui: a orquestração de um caso de uso, numa classe por operação.

Diferença que importa: **regra de negócio** diz o que torna um colaborador válido (domínio); **orquestração** diz em que ordem as coisas acontecem (aplicação). Verificar se o e-mail já existe é orquestração — exige consultar a porta de saída e decidir o que fazer com a resposta. Validar o formato do e-mail é regra de negócio — acontece sozinha quando `new Email(...)` é chamado.

Sequência esperada do cadastro:

1. Receber o `CreateEmployeeCommand`.
2. Construir `new Email(command.email())` e `new Employee(...)`. Se os dados forem inválidos, o domínio já lança e o service não trata.
3. Consultar `repository.existsByEmail(email)`. Se verdadeiro, lançar `EmailAlreadyExistsException`.
4. Chamar `repository.save(employee)` e devolver o `Employee` retornado, que agora tem `id`.

```java
public Employee createEmployee(CreateEmployeeCommand command) {
    Email email = new Email(command.email());
    if (repository.existsByEmail(email)) {
        throw new EmailAlreadyExistsException();
    }
    Employee employee = new Employee(command.name(), email, command.department());
    return repository.save(employee);
}
```

A checagem na aplicação existe para responder 409 com uma mensagem clara. Ela **não** substitui o `UNIQUE` do banco: duas requisições simultâneas podem passar pela checagem juntas. A constraint é a garantia real; a checagem é a experiência de uso. As duas são necessárias, como `docs/spec.md` já registra.

Transação: o service não conhece banco, então não anota `@Transactional`. A transação fica no adaptador de persistência que implementa a porta, em torno de `save` e `deleteById`. Para estas operações de uma única escrita, a transação default do Spring Data já cobre; só exponha controle transacional próprio se uma operação passar a fazer mais de uma escrita.

### 3.3. Ports

**Portas de entrada** (`application/ports/in`) são o que o mundo de fora pode pedir à aplicação. Cada uma representa uma operação, recebe tipos da aplicação (`Command`) ou primitivos, e devolve tipos do domínio. O controller depende da interface, nunca da classe `...Service`.

**Porta de saída** (`EmployeeRepositoryPort`) é o que a aplicação precisa do mundo de fora. Fala em `Employee` e `Email`, nunca em `EmployeeJpaEntity`. Quem a implementa é o adaptador de persistência.

Regra prática: se uma assinatura precisa mencionar `HttpStatus`, `ResponseEntity`, `EmployeeJpaEntity` ou SQL, ela está na porta errada.

### 3.4. Adapters

#### O que fica no controller

Traduzir HTTP em chamada de caso de uso e chamada de caso de uso em HTTP. Nada mais.

- Declarar verbo, rota e código de status.
- Receber o DTO já validado (`@Valid`) e delegar a conversão ao mapper.
- Chamar **uma** porta de entrada.
- Devolver `ResponseEntity` com o `EmployeeResponse` e, no POST, o cabeçalho `Location`.

#### O que não fica no controller

- Verificar se o e-mail já existe.
- Decidir se um campo ausente deve ser preservado.
- Montar `Employee` na mão.
- Capturar exceção de domínio para escolher o status — isso é papel do `GlobalExceptionHandler`.
- Acessar `EmployeeRepositoryPort` ou `SpringDataEmployeeRepository` diretamente.

```java
@PostMapping
public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody CreateEmployeeRequest request) {
    Employee created = createEmployeeUseCase.createEmployee(webMapper.toCommand(request));
    URI location = URI.create("/employees/" + created.getId());
    return ResponseEntity.created(location).body(webMapper.toResponse(created));
}
```

#### Mappers

`EmployeeWebMapper` converte DTO → Command e Employee → `EmployeeResponse`. É o único lugar que conhece os dois lados. Mantê-lo como interface permite trocar a implementação (classe manual ou gerador), mas só vale a pena ter interface se houver uma implementação; hoje não há nenhuma.

#### Adaptador de persistência

`EmployeePersistenceAdapter` implementa `EmployeeRepositoryPort`: converte `Employee` em `EmployeeJpaEntity` pelo `EmployeePersistenceMapper`, chama o Spring Data e converte de volta. Também é o lugar que traduz uma `DataIntegrityViolationException` causada pela constraint `UNIQUE` em `EmailAlreadyExistsException`, para que a concorrência não vaze erro de SQL para o cliente.

### 3.5. Infrastructure

Detalhe técnico que não é nem regra nem orquestração:

- **Configuração Spring.** `UseCaseConfig` e `PersistenceConfig` registram os beans que conectam porta e implementação. Concentrar isso aqui evita espalhar `@Service` e `@Component` pelo núcleo.
- **Banco.** H2 em memória, sem senha, usuário `sa`. Os dados morrem quando o processo morre — comportamento assumido e documentado no README.
- **JPA.** `ddl-auto=validate`: o Hibernate só confere, nunca cria nem altera tabela. Toda mudança de esquema entra por migration nova (`V2__...`), nunca por edição da `V1`, que já pode ter rodado em outros ambientes.
- **Migrations.** Flyway ligado nos três perfis. A `V1` já garante `NOT NULL` e `UNIQUE`.
- **Segurança.** Não há autenticação e não deve haver: está fora de escopo no edital e no PRD do projeto. O que existe de cuidado é não expor stack trace, não publicar o console H2 fora do perfil local e restringir a porta do Compose a `127.0.0.1`.
- **Tratamento de erros.** `GlobalExceptionHandler` traduz:

| Origem | Exceção | Status |
|---|---|---|
| Bean Validation | `MethodArgumentNotValidException` | 400 |
| Domínio | `InvalidEmployeeDataException` | 400 |
| Domínio | `EmployeeNotFoundException` | 404 |
| Domínio | `EmailAlreadyExistsException` | 409 |

Todas respondem com `ApiErrorResponse`, sem stack trace e sem SQL, como `docs/spec.md` exige.

- **Integrações externas.** Não há nenhuma. Não adicione cliente HTTP, mensageria ou serviço externo.

---

## 4. Inventário: feito, parcial e pendente

### 4.1. IMPLEMENTADO

Componentes com comportamento real, lidos e coerentes com a arquitetura:

| Componente | Arquivo | Responsabilidade |
|---|---|---|
| Entidade de colaborador | `domain/model/Employee.java` | Invariantes de nome, e-mail e departamento; atualização total e por campo |
| Value object de e-mail | `domain/model/Email.java` | Formato e tamanho máximo do e-mail |
| Exceção de dados inválidos | `domain/exception/InvalidEmployeeDataException.java` | Sinalizar violação de invariante |
| Contratos dos casos de uso | `application/ports/in/*.java` | O que cada operação recebe e devolve |
| Porta de persistência | `application/ports/out/EmployeeRepositoryPort.java` | Persistência expressa em tipos de domínio |
| Commands | `application/command/*.java` | Dados mínimos de cada operação |
| DTOs de entrada | `adapters/in/web/dto/request/*.java` | Contrato HTTP com Bean Validation |
| DTO de saída | `adapters/in/web/dto/response/EmployeeResponse.java` | Representação pública do colaborador |
| Formato de erro | `adapters/in/web/exception/ApiErrorResponse.java` | Contrato público de erro |
| Migration inicial | `db/migration/V1__create_table_employees.sql` | Tabela com `NOT NULL` e e-mail `UNIQUE` |
| Configuração de ambiente | `application.properties`, `application-h2.properties`, `application-test.properties` | H2, Flyway, validação de esquema, Swagger só no perfil `h2` |
| Documentação OpenAPI | `infrastructure/config/OpenApiConfig.java` | Metadados da API |
| Build | `pom.xml` | Spring Boot 4.2.1, Java 17, JaCoCo |
| Imagem | `Dockerfile` | Build multi-stage, usuário não-root |
| Orquestração local | `docker-compose.yml` | API com perfil `h2`, porta local |
| Pipeline | `.github/workflows/ci.yml` | `./mvnw clean verify` e upload do JaCoCo |

### 4.2. PARCIALMENTE IMPLEMENTADO

Existe arquivo e alguma estrutura, mas falta comportamento ou há defeito conhecido:

| Componente | O que já existe | O que falta ou está errado |
|---|---|---|
| `EmployeeNotFoundException` | Classe declarada | Mensagem e identificador; ninguém a lança |
| `EmailAlreadyExistsException` | Classe declarada | Mensagem; ninguém a lança; regra de unicidade inexistente em Java |
| `EmployeeJpaEntity` | `@Entity` com `id` | Campos `name`, `email`, `department` com tamanhos e nulabilidade coerentes com a `V1`. **Como está, impede a aplicação de subir** por causa de `ddl-auto=validate` |
| `SpringDataEmployeeRepository` | Estende `JpaRepository` | Consultas de existência por e-mail |
| `EmployeePersistenceMapper` | Interface vazia | Os dois sentidos da conversão |
| `EmployeePersistenceAdapter` | Classe abstrata sem métodos | Implementação real dos seis métodos da porta |
| `EmployeeWebMapper` | Interface com quatro assinaturas | Uma classe que as implemente |
| `EmployeeController` | Rota base declarada | Os cinco métodos HTTP |
| `GlobalExceptionHandler` | Estrutura anotada | Os `@ExceptionHandler` concretos e o mapeamento de status |
| `UseCaseConfig`, `PersistenceConfig` | Classes `@Configuration` | Os `@Bean` que ligam interface e implementação |
| `EmployeeTest` | Classe criada | Todos os cenários de invariante |
| Testes de service, controller, persistência e infraestrutura | 12 classes criadas | Todos os métodos de teste |
| `README.md` | Instruções, curl, link do Swagger | Os exemplos de GET, POST e DELETE ainda não funcionam, porque não há endpoint |

### 4.3. PENDENTE

#### P1. Casos de uso

- **O que desenvolver:** o corpo dos cinco services, começando por cadastro, listagem e remoção.
- **Pacote:** `application/service`.
- **Responsabilidade:** orquestrar porta de saída e domínio; lançar `EmailAlreadyExistsException` e `EmployeeNotFoundException` nos pontos certos.
- **Usa:** `EmployeeRepositoryPort`, `Employee`, `Email`, os três commands, as três exceções de domínio.
- **Requisitos do Itaú:** os três endpoints obrigatórios e as três regras de negócio. PUT e PATCH atendem a spec do projeto, não o edital.
- **Testes:** um teste de service por cenário da seção 6, com `EmployeeRepositoryPort` em mock e asserção sobre o `Employee` devolvido ou a exceção lançada — nunca apenas `verify()`.

#### P2. Persistência

- **O que desenvolver:** completar `EmployeeJpaEntity`, as consultas do repositório Spring Data, o mapper e o adaptador concreto, incluindo a tradução de violação de `UNIQUE` para `EmailAlreadyExistsException`.
- **Pacote:** `adapters/out/persistence` e subpacotes `entity`, `repository`, `mapper`.
- **Responsabilidade:** única ponte entre domínio e banco.
- **Usa:** `EmployeeRepositoryPort`, Flyway, `V1`.
- **Requisitos do Itaú:** JPA com H2 e a garantia de e-mail único mesmo sob concorrência.
- **Testes:** teste de integração com H2 real cobrindo salvar, buscar, listar, remover, e-mail duplicado e a distinção entre "mesmo colaborador" e "outro colaborador" na troca de e-mail.

#### P3. Borda HTTP

- **O que desenvolver:** implementação do `EmployeeWebMapper`, métodos do `EmployeeController` e handlers concretos.
- **Pacote:** `adapters/in/web`.
- **Responsabilidade:** contrato HTTP definido na spec — 201, 200, 204, 400, 404, 409 — sem regra de negócio.
- **Usa:** as cinco portas de entrada, os DTOs, `ApiErrorResponse`.
- **Requisitos do Itaú:** os três endpoints, Bean Validation, respostas no formato documentado.
- **Testes:** teste de contrato HTTP (`@WebMvcTest` ou equivalente) para cada status da spec, inclusive corpo de erro sem stack trace.

#### P4. Ligação dos beans

- **O que desenvolver:** `@Bean` em `UseCaseConfig` e `PersistenceConfig` apontando cada interface para sua implementação.
- **Pacote:** `infrastructure/config`.
- **Responsabilidade:** manter o núcleo livre de anotações de framework.
- **Usa:** services e adaptadores concretos.
- **Requisitos do Itaú:** separação de camadas exigida pela arquitetura.
- **Testes:** subida do contexto Spring. As classes `EmployeeApiApplicationTests` e `DefaultProfileExposureTests` foram esvaziadas por decisão explícita; confirme com o desenvolvedor antes de reaproveitá-las para isso.

#### P5. Suíte de critérios de aceite

- **O que desenvolver:** os testes dos critérios CA-01 a CA-11 de `docs/spec.md`.
- **Onde:** nas classes de teste já criadas, sem abrir classes novas enquanto as existentes servirem.
- **Requisitos do Itaú:** "cada critério de aceite da spec deve ter pelo menos um teste".
- Mapeamento sugerido na seção 6.4.

#### P6. Verificação de execução

- **O que desenvolver:** nada de código. Executar e registrar o resultado de `./mvnw clean verify`, `docker compose up --build` e o acesso ao Swagger UI com o perfil `h2`.
- **Requisitos do Itaú:** métrica de sucesso do PRD — API documentada, testada e executável via Docker.
- Nenhum desses três foi executado até hoje de ponta a ponta com a funcionalidade presente, porque a funcionalidade ainda não existe.

#### P7. Fechamento documental da entrega

- **O que desenvolver:** preencher os números finais do `AI_USAGE.md` (seção 9), atualizar `PROJECT_STATUS.md`, `CLOUD.md`, `docs/SESSION_HANDOFF.md` e a linha 35 do `README.md`, que descrevem um estado anterior.
- **Quando:** só no encerramento, como o próprio `PROJECT_STATUS.md` prevê na fase 3. Não misture com os blocos de código.

---

## 5. Regras de negócio e diferenciação

### 5.1. Regras necessárias para a aplicação funcionar

Estas não são melhorias; sem elas a API não cumpre o que promete:

1. **Obrigatoriedade e formato no domínio**, já implementados em `Employee` e `Email`. Falta apenas o teste que trava a regra.
2. **Unicidade de e-mail na aplicação**, ainda inexistente: `existsByEmail` no cadastro e `existsByEmailAndIdNot` na atualização, lançando `EmailAlreadyExistsException`.
3. **Unicidade de e-mail no banco**, já garantida pelo `UNIQUE` da `V1`, mas sem ninguém traduzindo a violação para uma resposta 409.
4. **Colaborador inexistente**: atualizar ou remover um `id` ausente lança `EmployeeNotFoundException`, que o handler traduz em 404. Hoje a exceção nem carrega o `id`.
5. **PUT substitui tudo.** Os três campos são obrigatórios e passam por `updateDetails`, que valida antes de alterar.
6. **PATCH preserva o que não foi informado.** Só chama `updateName`, `updateEmail` ou `updateDepartment` para campos realmente enviados.
7. **Erros públicos consistentes**, via `ApiErrorResponse`, sem stack trace e sem SQL.

### 5.2. Normalização de e-mail — decisão em aberto

`Email` compara por valor exato. `"Ana@Banco.com.br"` e `"ana@banco.com.br"` seriam dois colaboradores válidos hoje, apesar de a regra de negócio dizer que não pode haver dois com o mesmo e-mail.

Recomendação: normalizar para minúsculas e remover espaços nas bordas dentro do construtor de `Email`, num único lugar, antes de persistir. Custa uma linha e elimina uma classe inteira de duplicidade. Não recomendo validar domínio corporativo (`@banco.com.br`): o edital não pede, o exemplo do edital usa esse domínio apenas como ilustração, e rejeitar outros domínios seria inventar requisito.

### 5.3. Semântica de `null` no PATCH — decisão em aberto e bloqueante

`docs/spec.md` registra desde a especificação: "Resta decidir a semântica de `null` no PATCH antes da implementação." Continua sem decisão.

O problema concreto: com `PatchEmployeeRequest(String name, String email, String department)`, o Jackson entrega `null` tanto quando o campo foi omitido quanto quando veio `"name": null`. O service não consegue diferenciar "preserve o nome" de "apague o nome".

Opções, da mais simples para a mais trabalhosa:

1. **Tratar `null` como ausência.** Campo nulo é ignorado e o valor atual permanece; para limpar um campo o cliente simplesmente não tem como, o que é coerente porque nenhum campo é opcional no domínio. Exige zero infraestrutura nova e cabe na decisão já tomada de "preservar campos omitidos". **Recomendada.**
2. **Distinguir com `JsonNullable` ou `Optional`.** Permite rejeitar `null` explícito com 400 e preservar omissão. Mais correto do ponto de vista de protocolo, mas adiciona dependência ou tipo próprio para um ganho que a opção 1 já cobre na prática.
3. **JSON Merge Patch (RFC 7396).** Fora de proporção para o escopo.

Não implemente o PATCH escolhendo uma opção em silêncio. Registre a escolha no `docs/spec.md` antes, porque a spec condiciona a implementação a essa decisão.

### 5.4. Melhorias que agregam sem inflar

Avaliação do que não está no edital mas se sustenta no que já foi construído:

| Melhoria | Agrega? | Recomendação |
|---|---|---|
| `Location` no POST | Sim, já está na spec do projeto e é uma linha no controller | Fazer junto com o endpoint |
| `GET /employees/{id}` | Sim, é o recurso que o `Location` aponta e hoje não existe | Fazer **depois** dos obrigatórios; é um endpoint novo, então confirme antes |
| Paginação da listagem | Não neste momento. O edital diz "listar todos" e não há volume previsto | Não fazer |
| Bean Validation com `@Size` nos DTOs | Pouco. O domínio já valida o tamanho; duplicar diverge no dia em que um lado mudar | Não fazer; deixe o domínio como fonte única |
| Tradução de `DataIntegrityViolationException` | Sim, é o que torna o `UNIQUE` visível para o cliente em vez de um erro 500 | Fazer junto com a persistência |
| Remover Lombok não utilizado | Sim, é dependência sem uso e o edital pede revisão de dependência | Propor, não fazer sem autorização |
| Spring Boot Admin, PostgreSQL, Testcontainers | São diferenciais do edital, mas cada um abre uma frente nova com o núcleo ainda incompleto | Não fazer agora |
| Autenticação | O edital e o PRD excluem explicitamente | Não fazer |
| Departamento como entidade ou enum | O edital exclui explicitamente | Não fazer |

### 5.5. Qualidade do contrato HTTP

Decisões já tomadas que devem aparecer no contrato final:

- POST devolve 201 com corpo e `Location`.
- GET devolve 200 com lista, e lista vazia como `[]`, nunca 204.
- PUT e PATCH devolvem 200 com o recurso resultante.
- DELETE devolve 204 sem corpo.
- 400 para dados inválidos, 404 para `id` inexistente, 409 para e-mail duplicado.
- Um único formato de erro para todos eles.

Não adicione códigos novos (422, 403) sem uma regra que os justifique.

---

## 6. Ordem de implementação

### 6.1. Onde paramos

Última etapa concluída e commitada: **portas de entrada e de saída** (`1f3ffb5`, 29/12/2026 16:44, já em `origin/develop`).

Concluído até aqui, em ordem:

1. Infraestrutura de IA e documentação (`ce20d04`, `db658cf`).
2. Estrutura hexagonal inicial (`bc34a44`).
3. H2 como banco único, Flyway, Docker, CI e JaCoCo (`c6197c9`).
4. Contorno de cgroups no JDK local (`ade26bd`).
5. Value object `Email` (`eae5266`).
6. Entidade `Employee` com invariantes (`03db917`).
7. Contratos das portas (`1f3ffb5`).

### 6.2. Próximo bloco: casos de uso obrigatórios

Antes de escrever código, feche duas decisões com o desenvolvedor: a normalização de e-mail (seção 5.2) e, se for incluir PATCH neste bloco, a semântica de `null` (seção 5.3). O bloco obrigatório não depende da segunda.

**Bloco A — cadastro, listagem e remoção (exigidos pelo Itaú)**

Arquivos a modificar:

- `application/service/CreateEmployeeService.java` — tornar concreto, receber `EmployeeRepositoryPort`, implementar `createEmployee`. Atenção ao import não commitado já presente no arquivo.
- `application/service/ListEmployeesService.java` — implementar `listEmployees`.
- `application/service/DeleteEmployeeService.java` — buscar antes de remover; lançar `EmployeeNotFoundException` quando não existir.
- `domain/exception/EmailAlreadyExistsException.java` e `EmployeeNotFoundException.java` — adicionar mensagem.

Arquivos de teste a preencher:

- `CreateEmployeeServiceTest`, `ListEmployeesServiceTest`, `DeleteEmployeeServiceTest`.

Validação para avançar:

- `./mvnw clean test` verde com asserções de resultado, não de interação.
- Cenários mínimos: cadastro válido devolve colaborador com os dados informados; nome em branco, e-mail inválido e departamento ausente lançam `InvalidEmployeeDataException`; e-mail repetido lança `EmailAlreadyExistsException`; listagem devolve o que foi salvo e devolve lista vazia quando não há nada; remoção de `id` existente completa sem erro; remoção de `id` ausente lança `EmployeeNotFoundException`.

**Bloco B — atualização (extensão do projeto, não do edital)**

Arquivos a modificar:

- `application/service/UpdateEmployeeService.java` — buscar, verificar e-mail de outro colaborador, chamar `updateDetails`, salvar.
- `application/service/PatchEmployeeService.java` — só depois da decisão sobre `null`; aplicar cada campo informado isoladamente.
- `UpdateEmployeeServiceTest`, `PatchEmployeeServiceTest`.

Validação para avançar:

- PUT com campo faltando falha; PUT mantendo o próprio e-mail passa; PUT usando e-mail de outro colaborador lança `EmailAlreadyExistsException`; PUT com `id` inexistente lança `EmployeeNotFoundException`.
- PATCH alterando só o departamento preserva nome e e-mail; PATCH com valor inválido não altera nenhum campo.

### 6.3. Blocos seguintes

**Bloco C — persistência.** Completar `EmployeeJpaEntity` (é o que destrava a subida da aplicação), `SpringDataEmployeeRepository`, `EmployeePersistenceMapper` e `EmployeePersistenceAdapter`, registrando o bean em `PersistenceConfig`. Validação: teste de integração contra H2 cobrindo o `UNIQUE`, mais a aplicação subindo com `./mvnw spring-boot:run -Dspring-boot.run.profiles=h2` sem erro de validação de esquema.

**Bloco D — HTTP.** Implementar `EmployeeWebMapper`, os métodos de `EmployeeController` e o `GlobalExceptionHandler`, registrando os beans em `UseCaseConfig`. Validação: teste de contrato para 201, 200, 204, 400, 404 e 409, conferindo que o corpo de erro segue `ApiErrorResponse` e não contém stack trace.

**Bloco E — execução real.** `./mvnw clean verify`, `docker compose up -d --build`, chamada curl nos três endpoints obrigatórios e abertura do Swagger UI em `http://localhost:8080/swagger-ui/index.html`. Só este bloco atende a métrica de sucesso do edital. Nada disso foi executado até hoje.

**Bloco F — documentação de entrega.** Atualizar os documentos listados na pendência P7 e completar os números do `AI_USAGE.md`. Por último, porque depende do resultado dos blocos anteriores.

### 6.4. Critérios de aceite e onde testá-los

| ID | Critério (de `docs/spec.md`) | Exigido pelo Itaú? | Onde testar |
|---|---|---|---|
| CA-01 | Listar colaboradores | Sim | `ListEmployeesServiceTest` e teste HTTP |
| CA-02 | Cadastrar colaborador válido | Sim | `CreateEmployeeServiceTest` e teste HTTP |
| CA-03 | Remover colaborador existente | Sim | `DeleteEmployeeServiceTest` e teste HTTP |
| CA-04 | Nome, e-mail e departamento obrigatórios | Sim | `EmployeeTest` |
| CA-05 | E-mail com formato válido | Sim | `EmployeeTest` (via `Email`) |
| CA-06 | E-mail sem duplicata | Sim | `CreateEmployeeServiceTest` e teste de persistência com a constraint |
| CA-07 | Remover `id` inexistente produz erro consistente | Sim | `DeleteEmployeeServiceTest` e teste HTTP do 404 |
| CA-08 | API documentada com OpenAPI | Sim | Verificação manual do Swagger no bloco E |
| CA-09 | Aplicação executa via Docker | Sim | `docker compose up --build` no bloco E |
| CA-10 | Atualização integral por PUT | Não (extensão do projeto) | `UpdateEmployeeServiceTest` e teste HTTP |
| CA-11 | Atualização parcial por PATCH | Não (extensão do projeto) | `PatchEmployeeServiceTest` e teste HTTP |

### 6.5. Checklist de progresso

- [x] Documentação de contexto e regras de IA
- [x] Estrutura de pacotes hexagonal
- [x] H2, Flyway, Docker, CI e JaCoCo configurados
- [x] `Email` com validação de formato e tamanho
- [x] `Employee` com invariantes e métodos de atualização
- [x] Portas de entrada e porta de saída definidas
- [x] Commands e DTOs definidos
- [ ] Testes do domínio (`EmployeeTest`)
- [ ] Casos de uso de cadastro, listagem e remoção
- [ ] Casos de uso de PUT e PATCH
- [ ] `EmployeeJpaEntity` completa e coerente com a `V1`
- [ ] Adaptador de persistência concreto
- [ ] Controller com os endpoints e cabeçalho `Location`
- [ ] `GlobalExceptionHandler` produzindo 400, 404 e 409
- [ ] Beans registrados em `UseCaseConfig` e `PersistenceConfig`
- [ ] Testes dos critérios CA-01 a CA-11
- [ ] `./mvnw clean verify` executado e verde com testes reais
- [ ] Docker Compose executado de ponta a ponta
- [ ] Swagger UI verificado com as operações listadas
- [ ] Documentos de status atualizados para refletir o código

---

## 7. Orientações para a próxima IA

Siga esta ordem ao assumir o projeto:

1. Leia este arquivo inteiro antes de propor qualquer alteração.
2. Consulte o documento original do desafio. Se ele não estiver acessível no ambiente, releia a seção 1 e trate como pendente de confirmação qualquer requisito que não esteja reproduzido lá.
3. Leia o código atual dos arquivos que pretende tocar. Não confie em `PROJECT_STATUS.md`, `CLOUD.md`, `docs/SESSION_HANDOFF.md` nem na linha 35 do `README.md` para saber o que está pronto — eles descrevem um estado anterior ao commit `1f3ffb5`.
4. Respeite as decisões já tomadas: Spring Boot 4.2.1, H2 como banco único, Arquitetura Hexagonal, um command por caso de uso, um service por caso de uso, `Long id` na resposta, `UNIQUE` no banco além da checagem na aplicação, e erros no formato `ApiErrorResponse`.
5. Não recriе classes existentes. As 13 classes de teste, os cinco services, o controller, o handler e o adaptador de persistência já existem e devem ser preenchidos, não duplicados.
6. Não invente requisitos. PUT e PATCH são extensão do projeto; autenticação, departamento como entidade, paginação e PostgreSQL não são trabalho a fazer. Quando houver dúvida entre o edital e a spec do projeto, aponte a divergência em vez de escolher sozinho.
7. Explique a decisão antes de implementá-la quando ela envolver regra de negócio, contrato HTTP ou direção de dependência. As duas decisões ainda abertas — normalização de e-mail e semântica de `null` no PATCH — exigem confirmação do desenvolvedor antes do código.
8. Siga o que o projeto já consolidou: Java 17, records para dados imutáveis, Bean Validation na borda HTTP, invariantes no domínio, construtor para receber dependências, nomes de teste descrevendo cenário e resultado, mensagens de commit em português no padrão Conventional Commits.
9. Trabalhe por bloco. Termine o bloco A antes de abrir o bloco B, e não comece persistência e HTTP ao mesmo tempo.
10. Valide cada bloco com os testes da seção 6 antes de avançar. Uma suíte verde sem `@Test` não conta como validação.

Sobre autonomia: implemente sem pedir autorização o que for estrutural e já decidido — corpo de service seguindo a sequência da seção 3.2, mapeamento JPA coerente com a `V1`, conversão de DTO, anotação de `@ExceptionHandler`. Pare e justifique quando a decisão mudar comportamento observável: código de status, formato de resposta, regra de validação, nova dependência no `pom.xml`, novo endpoint, ou qualquer alteração em migration já aplicada.

Sobre o Git: não faça commit, push, merge ou rebase. O desenvolvedor faz os commits manualmente, em português. A alteração não commitada em `CreateEmployeeService.java` deve ser preservada ou incorporada de forma consciente, nunca descartada com `git checkout`.

---

## 8. Pendências de confirmação

Itens que não consegui verificar e que não devem ser assumidos como verdade:

- **Execução Docker.** `Dockerfile` e `docker-compose.yml` foram lidos, não executados. Não há evidência de que a imagem constrói ou de que o container sobe.
- **Pipeline CI.** `.github/workflows/ci.yml` foi lido, não executado. Não há evidência de execução no GitHub.
- **Swagger em execução.** A configuração existe e o README descreve as URLs, mas nenhuma aplicação foi iniciada nesta análise. O próprio README afirma que o OpenAPI ainda não lista operações.
- **Subida da aplicação.** Não executei `spring-boot:run`. Pela combinação de `ddl-auto=validate` com `EmployeeJpaEntity` sem colunas, a expectativa fundamentada é que a aplicação falhe ao validar o esquema — mas isso é dedução a partir da configuração, não um erro observado em execução.
- **Conteúdo de `docs/ai-sessions/`.** O diretório não existe. O edital o trata como opcional.
- **E-mail de contato do desafio.** O edital mascara o endereço (`desafio-tech-xxxx`); o real não está em nenhum arquivo do projeto.
- **Confirmação externa sobre Spring Boot 4.2.1.** O `AI_USAGE.md` afirma que a versão foi confirmada com os responsáveis pelo teste. Não há evidência dessa conversa no repositório; há apenas o registro da decisão.
