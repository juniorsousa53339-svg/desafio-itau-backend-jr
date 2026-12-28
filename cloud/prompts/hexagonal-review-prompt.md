# Prompt: Revisão de Conformidade Hexagonal (Code Review)

**Perfil de Atuação:** Code Reviewer (Agente Code Reviewer)  
**Rules associadas:** `cloud/rules/architecture.md`, `cloud/rules/coding-standards.md`  
**Objetivo:** Auditar alterações de código para garantir que as fronteiras arquiteturais não foram violadas.

---

## Template do Prompt

```text
Atue como o Code Reviewer no projeto employee-api.

Analise o diff ou as alterações realizadas nos seguintes arquivos:
[INFORMAR ARQUIVOS OU COMMIT]

Audite estritamente os seguintes pontos de arquitetura e qualidade:
1. Fronteiras Hexagonais:
   - A camada de domínio permaneceu pura, sem anotações de Spring, JPA, Hibernate ou HTTP?
   - As regras de negócio e validações de invariantes estão encapsuladas no domínio (sem entidades anêmicas)?
   - Os casos de uso residem na camada de aplicação e dependem apenas de portas (interfaces)?
   - Os controllers (adapters de entrada) apenas recebem requests, validam DTOs e delegam para os casos de uso, sem lógica de negócio?
   - A persistência (Spring Data / JPA) atua estritamente como adaptador de saída, implementando a porta do repositório?
2. Boas práticas e SOLID:
   - Princípio da Responsabilidade Única foi mantido?
   - Existem acoplamentos indevidos ou dependências circulares?
3. Classifique os achados em:
   - [Bloqueante] Violação arquitetural ou bug que impede aprovação.
   - [Aviso] Risco de manutenibilidade ou acoplamento.
   - [Melhoria] Sugestão opcional justificada.

Não modifique arquivos. Apresente os apontamentos de forma objetiva e justificada.
```
