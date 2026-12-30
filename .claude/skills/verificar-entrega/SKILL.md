---
name: verificar-entrega
description: Verifica se a API atende aos critérios de aceite, rodando build, testes e chamadas HTTP reais. Use antes de commitar ou entregar, ou quando perguntarem se o projeto está funcionando.
allowed-tools: Bash(bash scripts/verificar-entrega.sh)
---

# Verificar entrega

1. Execute `bash scripts/verificar-entrega.sh` na raiz do projeto.
2. Relacione cada linha `OK` ou `FALHOU` com o critério de aceite em `docs/spec.md`.
3. Se algo falhar, mostre a saída, explique a causa provável e proponha a correção. Não altere arquivos sem autorização.
4. Informe o que o script não cobre: execução em Docker (verificada no CI) e Swagger UI no navegador.
