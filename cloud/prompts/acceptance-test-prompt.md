# Prompt: Derivação de Cenários de Teste a partir de Critérios de Aceite

**Perfil de Atuação:** Test Engineer (Agente Test Engineer)  
**Rules associadas:** `cloud/rules/testing.md`, `cloud/rules/security.md`  
**Objetivo:** Mapear casos de teste unitários e de integração antes ou durante a implementação.

---

## Template do Prompt

```text
Atue como o Test Engineer no projeto employee-api.

Com base na especificação funcional (docs/spec.md) para a funcionalidade: [INFORMAR FUNCIONALIDADE, ex: Remoção de Colaborador], ajude a estruturar a estratégia de testes.

Diretrizes da análise:
1. Mapeie cada critério de aceitação para um cenário de teste explícito:
   - Cenários de caminho feliz (sucesso esperado e status HTTP correspondente).
   - Cenários de erro de validação (ex: campos inválidos, obrigatórios ou duplicados).
   - Cenários de recurso inexistente (ex: tentar remover ID não encontrado).
2. Valide se os testes propostos testam comportamento real de negócio, evitando testes que apenas verificam chamadas triviais a mocks.
3. Indique se o cenário deve ser coberto por teste unitário puro (domínio/caso de uso) ou teste de integração (controller/adaptador).
4. Utilize JUnit 5 e Mockito para os cenários Java.

Não crie as classes ainda. Apresente primeiro a matriz de cobertura para nossa revisão e aprovação.
```
