# Workflow: ciclo de engenharia assistida por IA

## Objetivo

Organizar o trabalho do requisito à documentação, mantendo participação humana e rastreabilidade.

## Roteamento

O `AGENTS.md` seleciona este workflow para requisitos, planejamento, implementação, testes e revisão. O `cloud/README.md` indica o Agent e as Skills aplicáveis.

## Etapas

1. **Análise:** ler `PROJECT_STATUS.md`, `CLOUD.md`, `AGENTS.md`, requisitos e arquivos afetados.
2. **Especificação:** definir comportamento e critérios de aceite com o Mentor.
3. **Planejamento:** comparar alternativas usando `decision-analysis` quando houver decisão relevante.
4. **Implementação:** realizar uma mudança pequena após autorização, aplicando as rules de arquitetura e código.
5. **Testes:** usar o Test Engineer, executar testes relacionados e analisar falhas.
6. **Revisão:** usar o Code Reviewer e, quando relevante, o Test Engineer.
7. **Documentação:** registrar decisões, intervenções e fontes, usando `official-documentation` para dúvidas técnicas.
8. **Status:** atualizar `PROJECT_STATUS.md` com o próximo passo exato.
9. **Versionamento:** usar `git-commit-assistant` somente quando o desenvolvedor decidir fazer commit.

## Saída esperada

Uma alteração explicável, testada, revisada e documentada, ou um bloqueio claramente registrado.
