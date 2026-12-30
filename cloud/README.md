# Catálogo da arquitetura de IA

Este arquivo conecta o ponto de entrada (`AGENTS.md`) aos componentes operacionais em `cloud/`.

## Fluxo de seleção

```text
solicitação do desenvolvedor
        ↓
AGENTS.md classifica a tarefa
        ↓
Agent responsável + Skills relevantes + rules aplicáveis
        ↓
Workflow correspondente
        ↓
resultado, validação e atualização do PROJECT_STATUS.md
```

## Componentes

| Componente | Local | Função |
|---|---|---|
| Mentor | `agents/mentor.md` | Orientar requisitos, decisões e aprendizagem |
| Code Reviewer | `agents/code-reviewer.md` | Revisar qualidade e arquitetura |
| Test Engineer | `agents/test-engineer.md` | Planejar e avaliar testes |
| Documentação oficial | `../.claude/skills/official-documentation/SKILL.md` | Pesquisar fontes compatíveis |
| Análise de decisões | `../.claude/skills/decision-analysis/SKILL.md` | Avaliar alternativas e riscos |
| Git Commit Assistant | `../.claude/skills/git-commit-assistant/SKILL.md` | Orientar versionamento manual |
| Verificar entrega | `../.claude/skills/verificar-entrega/SKILL.md` | Rodar testes e conferir os critérios de aceite por HTTP |
| Ciclo de engenharia | `workflows/engineering-lifecycle.md` | Organizar uma mudança completa |
| Transferência de contexto | `workflows/context-handoff.md` | Retomar e entregar contexto |
| Rules | `rules/` | Restringir decisões e padrões |
| OmniRoute | `omniroute/README.md` | Documentar o serviço local de roteamento, separado dos componentes do repositório |

## Integração por tarefa

- **Requisito/planejamento:** Mentor + `decision-analysis` quando necessário + `engineering-lifecycle`.
- **Java/Spring:** Mentor ou Reviewer + `official-documentation` + `engineering-lifecycle`.
- **Implementação:** Mentor + rules de arquitetura/código + `engineering-lifecycle`.
- **Testes:** Test Engineer + rules de testes/segurança + `engineering-lifecycle`.
- **Revisão:** Code Reviewer + rules de arquitetura/código/segurança + `engineering-lifecycle`.
- **Commit:** `git-commit-assistant`, sem execução automática.
- **Nova sessão:** `context-handoff`.

## Limitação de automação

O catálogo e os arquivos são uma integração declarativa. Eles permitem roteamento de instruções somente quando a ferramenta de IA carrega `AGENTS.md` e segue os arquivos do projeto.

As skills ficam em `.claude/skills/` e são descobertas pelo Claude Code: ele as aciona pela descrição ou o desenvolvedor as chama com `/nome`. Agents, rules e workflows em `cloud/` continuam sendo instruções que só valem quando lidas. O OmniRoute é um serviço local separado e não executa Agents, Skills ou Workflows. Quando a ferramenta não oferecer descoberta automática, o agente deve usar este catálogo como protocolo de consulta manual.
