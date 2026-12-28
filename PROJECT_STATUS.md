# Status do projeto

## Objetivo atual

Construir uma API de gerenciamento de colaboradores para o desafio técnico de Engenheiro de Software Júnior do Banco Itaú, com arquitetura Hexagonal, DDD, testes, documentação e execução via Docker.

## Etapa atual

**Etapa 1 — Infraestrutura e contexto para desenvolvimento assistido por IA**

## Concluído

- Projeto inicial criado com Java e Spring Boot.
- Git local inicializado.
- Branches `main` e `develop` configuradas.
- Repositório remoto configurado via SSH.
- Branches publicadas no GitHub.
- Análise inicial do desafio e do `pom.xml` realizada.
- Proposta de arquitetura de IA aprovada.
- `CLOUD.md` criado.
- `AI_USAGE.md` criado.
- `PROJECT_STATUS.md` criado.
- Agentes Mentor, Code Reviewer e Test Engineer criados em `cloud/agents/`.
- Rules de fluxo, arquitetura, código, testes e segurança criadas em `cloud/rules/`.
- Skills de documentação oficial, análise de decisões e Git Commit Assistant criadas em `cloud/skills/`.
- Workflows de ciclo de engenharia e transferência de contexto criados em `cloud/workflows/`.
- Referência do OmniRoute criada em `cloud/omniroute/`.
- Ponto de entrada `AGENTS.md` criado com roteamento declarativo por tipo de tarefa.
- Catálogo de integração criado em `cloud/README.md`.
- Agents e Workflows passaram a declarar Skills e rules associadas.

## Pendente nesta etapa

- Revisar o conteúdo de todos os componentes criados.
- Validar se a ferramenta OmniRoute reconhece alguma convenção adicional no ambiente real.
- Atualizar o `AI_USAGE.md` com o uso real durante o desenvolvimento.
- Decidir quando registrar o primeiro commit da arquitetura de IA.

## Pendências técnicas do projeto

- O `pom.xml` usa Spring Boot `4.2.1`, enquanto o desafio exige Spring Boot `3.x`.
- A API de colaboradores ainda não foi implementada.
- Ainda não existem domínio, casos de uso, portas, adaptadores ou persistência.
- Ainda não existem testes de negócio.
- Ainda não existem Dockerfile, Docker Compose, README ou documentação da especificação.

## Decisões importantes

- Usar GitFlow com `main` estável e `develop` para desenvolvimento.
- Construir a infraestrutura de IA antes da arquitetura da aplicação.
- Usar Arquitetura Hexagonal de forma proporcional ao escopo.
- Manter poucos agentes especializados.
- Priorizar documentação oficial do Java e do Spring.
- Tratar o OmniRoute como roteador externo; a persistência de contexto ficará no repositório.
- Não versionar credenciais, tokens ou dados sensíveis.

## Problemas conhecidos

- A versão do Spring Boot precisa ser decidida e ajustada antes da implementação da API.
- O roteamento declarativo e os componentes de agentes, rules, skills e workflows ainda precisam ser revisados pelo desenvolvedor.

## Última atividade

Foram criados os arquivos de contexto, a estrutura operacional em `cloud/` e o ponto de entrada `AGENTS.md`, conectando tarefas a Agents, Skills, rules e Workflows por um mapa declarativo.

## Próximo passo exato

Revisar `AGENTS.md`, `cloud/README.md` e as referências entre componentes, validar a ausência de duplicações ou conflitos e, após aprovação, preparar manualmente o commit da arquitetura de IA na branch `develop` usando a skill `Git Commit Assistant`.

## Regra de retomada

Ao retornar ao projeto, ler primeiro:

1. `PROJECT_STATUS.md`;
2. `CLOUD.md`;
3. `AI_USAGE.md`;
4. o status do Git e a branch atual.
