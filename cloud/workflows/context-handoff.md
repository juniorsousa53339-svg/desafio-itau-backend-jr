# Workflow: retomada e transferência de contexto

## Acionamento

O `AGENTS.md` direciona para este workflow ao detectar uma nova sessão, troca de modelo/provedor ou solicitação de retomada.

## Ao iniciar uma sessão

1. Ler `AGENTS.md`.
2. Ler `PROJECT_STATUS.md`.
3. Ler `CLOUD.md`.
4. Ler `AI_USAGE.md` quando o trabalho envolver IA, agents, rules ou skills.
5. Verificar branch e estado do Git.
6. Ler apenas os arquivos relacionados à próxima tarefa.

## Ao finalizar uma etapa

1. Registrar o que foi concluído.
2. Registrar arquivos afetados.
3. Registrar decisões e pendências.
4. Registrar problemas ou testes executados.
5. Escrever um próximo passo específico em `PROJECT_STATUS.md`.

## Limites

O contexto persistente não substitui a leitura do código nem garante memória automática entre provedores. A nova IA deve validar o estado real do repositório antes de continuar.
