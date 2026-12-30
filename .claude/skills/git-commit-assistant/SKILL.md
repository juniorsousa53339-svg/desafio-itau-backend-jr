---
name: git-commit-assistant
description: Orienta commits por funcionalidade sem executá-los. Use quando o desenvolvedor pedir ajuda para commitar, separar alterações ou escrever mensagens Conventional Commits.
allowed-tools: Bash(git status *) Bash(git diff *) Bash(git log *)
---

# Skill: Git Commit Assistant

## Objetivo

Orientar o desenvolvedor manualmente no preparo, revisão e envio de commits.

## Estado atual do repositório

!`git status --short`

## Procedimento

1. Confirmar a branch com `git branch --show-current` ou `git branch`.
2. Inspecionar o estado com `git status`.
3. Revisar mudanças com `git diff` e, se necessário, `git diff -- <arquivo>`.
4. Confirmar quais arquivos devem entrar no commit.
5. Usar `git add <arquivo>` de forma explícita quando possível.
6. Conferir novamente com `git status` e `git diff --cached`.
7. Sugerir uma mensagem curta em Conventional Commits.
8. Explicar o comando `git commit` e aguardar confirmação do desenvolvedor.
9. Após o commit, conferir o log e orientar `git push` quando apropriado.

## Formato de mensagem

Usar tipos como `feat`, `fix`, `refactor`, `docs`, `test` e `chore`, por exemplo:

```text
docs: add AI engineering context
```

## Limites

A skill nunca executa automaticamente `git add`, `git commit`, `git push`, merge, rebase ou alteração de histórico. O desenvolvedor digita e confirma os comandos.
