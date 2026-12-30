# Prompt: documentação visual da Arquitetura Hexagonal

> Conferido com o código em 30/12/2026. Se o código mudar, o código vale.

**Antes de enviar:** se quiser o logo do Itaú no resultado, anexe junto com o prompt um arquivo oficial (SVG ou PNG). Sem o anexo, a IA deixará um espaço reservado.

Copie o bloco abaixo e cole na ferramenta de IA escolhida.

```text
Você é um arquiteto de software e designer de diagramas. Crie a documentação visual da Arquitetura Hexagonal (Ports & Adapters) da minha API. Vou usá-la em uma entrevista técnica de desenvolvedor júnior para explicar POR QUE escolhi essa arquitetura e COMO ela funciona na prática.

Use somente o que está descrito aqui. Não invente classes, pacotes, camadas nem integrações.

==============================
1. SISTEMA
==============================
Employee API: API REST interna para gerenciar colaboradores, feita para um desafio técnico (Banco Itaú).
Java 17, Spring Boot 4.2.1, Spring Data JPA, H2 em memória, Flyway, Bean Validation, springdoc (Swagger), Lombok, Maven, Docker.
Aplicação única (monolito).
Endpoints:
- POST /employees -> 201 com Location (erros 400, 409)
- GET /employees -> 200
- PUT /employees/{id} -> 200 (erros 400, 404, 409)
- DELETE /employees/{id} -> 204 (erros 400, 404)
Não existe GET por id nem PATCH.

==============================
2. PACOTES E COMPONENTES (lista completa)
==============================
Pacote base: com.github.juniorsousa53339_svg.employeeapi
Raiz: EmployeeApiApplication (inicia o Spring Boot)

domain (centro)
- model.Employee: entidade com comportamento. Valida nome (obrigatório, até 100) e departamento (obrigatório, até 50), exige Email e tem updateDetails(), que valida tudo antes de alterar qualquer campo.
- model.Email: value object (record). Obrigatório, formato válido, até 150 caracteres, guardado em minúsculas.
- exception.InvalidEmployeeDataException, EmailAlreadyExistsException, EmployeeNotFoundException

application
- ports.in (interfaces): CreateEmployeeUseCase, ListEmployeesUseCase, UpdateEmployeeUseCase, DeleteEmployeeUseCase
- service: CreateEmployeeService, ListEmployeesService, UpdateEmployeeService, DeleteEmployeeService (cada um implementa a porta de entrada correspondente)
- command: CreateEmployeeCommand, UpdateEmployeeCommand
- ports.out (interface): EmployeeRepositoryPort, com save, findById, findAll, deleteById, existsByEmail, existsByEmailAndIdNot

adapters.in.web (adaptador de entrada)
- EmployeeController
- dto.request: CreateEmployeeRequest, UpdateEmployeeRequest (validados com Bean Validation)
- dto.response: EmployeeResponse
- mapper.EmployeeWebMapper (Request -> Command; Employee -> Response)
- handler.GlobalExceptionHandler
- exception.ApiErrorResponse

adapters.out.persistence (adaptador de saída)
- EmployeePersistenceAdapter (implementa EmployeeRepositoryPort)
- mapper.EmployeePersistenceMapper (Employee <-> EmployeeJpaEntity)
- entity.EmployeeJpaEntity (tabela employees)
- repository.SpringDataEmployeeRepository (estende JpaRepository)

infrastructure.config
- UseCaseConfig: cria os quatro services como beans e injeta neles o EmployeeRepositoryPort
- OpenApiConfig: metadados do Swagger

resources
- db/migration/V1__create_table_employees.sql (Flyway; e-mail com UNIQUE)
- application.properties e application-h2.properties

Fora da aplicação
- Cliente HTTP / Swagger UI (o Swagger só fica ativo com o perfil "h2" ou por configuração)
- Banco H2 em memória

==============================
3. REGRAS DE DEPENDÊNCIA
==============================
- domain não depende de nenhuma outra camada, nem de Spring, JPA ou Jakarta. Usa apenas o JDK e, em Employee, o @Getter do Lombok (tempo de compilação).
- application depende só de domain (e de Lombok). Não conhece HTTP, banco nem Spring.
- adapters.in.web depende de application (portas de entrada e commands) e de domain (Employee na resposta e exceções). Nunca usa o repositório.
- adapters.out.persistence depende de application (porta de saída) e de domain.
- infrastructure conhece a aplicação para montar os objetos.
- As portas ficam em application, não em domain.

==============================
4. FLUXOS
==============================
Fluxo principal, POST /employees (numerar, incluindo o retorno):
1. O cliente envia o JSON.
2. EmployeeController recebe um CreateEmployeeRequest validado com @Valid.
3. EmployeeWebMapper gera um CreateEmployeeCommand.
4. O controller chama a porta CreateEmployeeUseCase.
5. CreateEmployeeService cria Email e Employee, que validam as regras.
6. O service consulta existsByEmail pela EmployeeRepositoryPort; se já existir, lança EmailAlreadyExistsException.
7. O service chama save pela porta.
8. Em tempo de execução, quem atende é o EmployeePersistenceAdapter.
9. EmployeePersistenceMapper converte Employee em EmployeeJpaEntity.
10. SpringDataEmployeeRepository grava no H2.
11. Retorno: entidade JPA -> mapper -> Employee -> service -> controller.
12. EmployeeWebMapper gera EmployeeResponse, e o controller responde 201 com Location.

Outros fluxos (quadro resumido):
- GET: Controller -> ListEmployeesUseCase -> findAll -> lista de EmployeeResponse.
- PUT: findById (404 se não existir) -> new Email -> existsByEmailAndIdNot (409) -> employee.updateDetails -> save -> 200.
- DELETE: findById (404 se não existir) -> deleteById -> 204.

Caminho de erro (GlobalExceptionHandler, resposta ApiErrorResponse):
- Falha de Bean Validation, InvalidEmployeeDataException, corpo ilegível ou id de tipo errado -> 400
- EmployeeNotFoundException -> 404
- EmailAlreadyExistsException ou DataIntegrityViolationException (UNIQUE do banco, em cadastros simultâneos) -> 409

==============================
5. O QUE ENTREGAR
==============================
Quatro quadros, em formato 16:9:
A) Visão geral: o hexágono, com domain no centro, application em volta, portas nas bordas, adaptadores de entrada à esquerda, de saída à direita, cliente e banco fora. infrastructure aparece como "montagem", fora do hexágono.
B) Sequência do POST /employees, com ida e volta numeradas.
C) Inversão de dependência, em destaque: CreateEmployeeService -> EmployeeRepositoryPort <- EmployeePersistenceAdapter. Mostrar lado a lado "quem chama em tempo de execução" e "quem depende de quem no código", e o papel do UseCaseConfig.
D) "Por que Hexagonal?": motivos, custos e testes.

Motivos:
- O desafio pede DDD e Clean ou Hexagonal.
- Regras de negócio isoladas de Spring e JPA.
- Casos de uso criados com "new" e testados com um repositório falso, sem subir o Spring.
- Trocar o banco afeta configuração, migrations e o adaptador, não o domínio. A troca por PostgreSQL é uma possibilidade futura, não foi implementada: não a desenhe como componente.
Custos assumidos:
- Mais classes e mapeamentos do que em um CRUD em camadas.
- Um método de configuração por caso de uso.
- E-mail único verificado duas vezes (service e banco).
Testes (18): domínio; caso de uso com Mockito; persistência com H2; HTTP com MockMvc; documentação OpenAPI.

Depois dos quadros, escreva:
- Uma frase sobre a responsabilidade de cada camada e como ela se comunica com as vizinhas.
- Um roteiro de fala de 2 minutos, em linguagem simples.
- Cinco perguntas prováveis do entrevistador, com respostas curtas.

==============================
6. ESTILO VISUAL
==============================
- Excalidraw: traços desenhados à mão, fonte manuscrita legível, cantos arredondados, fundo claro, acabamento profissional, bastante espaço em branco.
- Cores: domain amarelo, application verde, entrada azul, saída roxo, infrastructure cinza. Erros em vermelho discreto.
- Seta contínua = chamada em tempo de execução. Seta tracejada = dependência de código (apontando para dentro). Triângulo vazado = implementa interface. Incluir legenda.
- Textos em português; nomes de classes, métodos e pacotes exatamente como listados.
- Priorize a leitura em projeção: se ficar apertado, mostre os detalhes nos quadros B e C e deixe o quadro A limpo.

Logo do Itaú:
- Se eu anexar o arquivo do logo, use-o pequeno, em um canto, sem alterar cores ou proporções e sem cobrir conteúdo.
- Se não houver anexo, deixe um espaço reservado discreto com o texto "logo Itaú". Não desenhe nem recrie o logo.
- Rodapé: "Projeto de desafio técnico. Não é um documento oficial do Itaú."

ENTREGA: um arquivo .excalidraw (JSON válido) para abrir em excalidraw.com, seguido dos textos pedidos. Se não conseguir, um SVG no mesmo estilo.
```
