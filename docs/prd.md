# PRD — Employee API

> Cópia do PRD fornecido no desafio técnico. Extensões feitas por este projeto estão registradas em [`spec.md`](spec.md).

> **Problema:** as equipes do banco controlam colaboradores em planilhas, sem padrão e sem integração.
> **Objetivo:** ter uma API interna para cadastrar, listar e remover colaboradores, base para integrações futuras.
> **Usuários:** times internos e outros sistemas do banco (via API).
> **Escopo:** cadastro, listagem e remoção de colaboradores.
> **Fora de escopo:** autenticação, departamentos como entidade própria, edição de colaborador.
> **Regras de negócio:**
> - Nome, e-mail e departamento são obrigatórios
> - O e-mail precisa ser válido
> - Não pode existir dois colaboradores com o mesmo e-mail
> **Métrica de sucesso:** API documentada (Swagger), testada e executável via Docker.
