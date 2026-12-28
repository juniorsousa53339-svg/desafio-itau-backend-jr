# Entrada da arquitetura de IA

Este arquivo é o ponto de entrada do projeto para ferramentas de agentes que suportam `AGENTS.md`. Se a ferramenta não carregar este arquivo automaticamente, o agente deve ser instruído a lê-lo no início da sessão.

## Inicialização obrigatória

Antes de responder ou agir:

1. Ler `PROJECT_STATUS.md`.
2. Ler `CLOUD.md`.
3. Verificar a branch e o estado do Git.
4. Classificar a solicitação usando `cloud/README.md`.
5. Consultar o Agent, as Skills e as rules indicados no mapa de roteamento.
6. Confirmar com o desenvolvedor antes de modificar arquivos ou executar operações relevantes.

## Roteamento por tarefa

| Solicitação | Agent | Skills obrigatórias | Workflow | Rules principais |
|---|---|---|---|---|
| Análise de requisito ou planejamento | Mentor | `decision-analysis` quando houver decisão; `official-documentation` para Java/Spring | `engineering-lifecycle` | `workflow` |
| Decisão arquitetural | Mentor | `decision-analysis` | `engineering-lifecycle` | `architecture`, `workflow` |
| Implementação Java/Spring | Mentor | `official-documentation` quando houver dúvida de API ou versão | `engineering-lifecycle` | `architecture`, `coding-standards`, `workflow` |
| Testes ou estratégia de qualidade | Test Engineer | `official-documentation` quando aplicável | `engineering-lifecycle` | `testing`, `security`, `workflow` |
| Revisão de código ou arquitetura | Code Reviewer | `decision-analysis` para trade-offs; `official-documentation` para compatibilidade | `engineering-lifecycle` | `architecture`, `coding-standards`, `security` |
| Retomada de sessão ou troca de modelo | — | — | `context-handoff` | `workflow` |
| Preparação de commit | — | `git-commit-assistant` | `engineering-lifecycle` | `workflow` |

## Regras de seleção

- Não carregar todas as Skills por padrão; carregar somente as indicadas pelo tipo de tarefa.
- `official-documentation` é obrigatória quando a resposta depender de API, comportamento ou compatibilidade de Java, Spring ou biblioteca técnica.
- `decision-analysis` é obrigatória antes de uma decisão relevante, mas não para alterações mecânicas já aprovadas.
- `git-commit-assistant` somente deve ser usada quando o desenvolvedor disser que deseja preparar um commit.
- `context-handoff` deve ser aplicado ao iniciar uma nova sessão ou quando houver troca de modelo/provedor.
- Ao final de uma etapa relevante, atualizar `PROJECT_STATUS.md` com o próximo passo exato.

## Limites

- Este arquivo orienta ferramentas compatíveis; não executa Skills ou Workflows por conta própria.
- OmniRoute roteia modelos conforme sua configuração, mas não é considerado executor destes Markdown.
- Não executar `git commit`, `git push`, merge ou rebase sem autorização explícita.
- Não modificar arquivos sem autorização explícita.
- Se uma convenção não for suportada pela ferramenta em uso, declarar a limitação e seguir o mapa manualmente.
