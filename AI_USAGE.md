# Diário de desenvolvimento com agentes

> Usei a IA como ferramenta de produtividade e apoio à implementação. As decisões, o direcionamento e a validação técnica são minha responsabilidade. A seção 2 traz minha autoavaliação de participação; a seção 9, a medição de quem redigiu o código.

## 1. Setup

- **Ferramentas e modelos:** Claude Code no terminal Linux e IntelliJ IDEA. O **OmniRoute** foi usado como roteador de modelos, com acesso a modelos da NVIDIA, ao Claude Code e ao ChatGPT. As transcrições das sessões registram modelos Gemini, GPT, MAI Code, Grok e Claude; a fase final foi feita com Claude Sonnet 5.6.
- **Por que essa ferramenta:** o OmniRoute permite alternar entre provedores sem depender de um só e acompanhar o consumo de tokens em um dashboard. O Claude Code lê os arquivos, roda comandos e mostra o diff no próprio projeto. Detalhes em [`cloud/omniroute/README.md`](cloud/omniroute/README.md).
- **Arquivo de contexto:** [`AGENTS.md`](AGENTS.md), com stack e versões, regra das camadas, convenções de nomes e testes, comandos Maven e o que o agente não deve fazer.
- **Skills:** quatro, em [`.claude/skills/`](.claude/skills/), o local onde o Claude Code as descobre. Elas são acionadas pela descrição ou com `/nome`:
  - `verificar-entrega`: roda `scripts/verificar-entrega.sh` (build, testes e chamadas HTTP) e relaciona o resultado com os critérios de aceite. Escolhi porque troca uma conferência manual por uma repetível.
  - `git-commit-assistant`: prepara commits sem executá-los, já lendo o `git status`.
  - `official-documentation`: evita APIs de versão errada.
  - `decision-analysis`: compara alternativas antes de decidir.
- **Agentes:** três papéis em [`cloud/agents/`](cloud/README.md) (mentor, revisor e testes), que são instruções em Markdown, sem execução automática.

---

## 2. Divisão do trabalho

Estimativa minha, **não auditada**:

| Dimensão | Eu | IA |
|---|---|---|
| Arquitetura e decisões técnicas | 80% | 20% |
| Desenvolvimento do código (direcionar, implementar, revisar, corrigir e testar) | 30% | 70% |

Os 30% medem participação no desenvolvimento, **não linhas digitadas**. A autoria das linhas está medida na seção 9.

| Parte do projeto | Quem fez | Por quê (minha atuação e apoio da IA) |
|---|---|---|
| Arquitetura hexagonal e pacotes | Ambos | Participei da definição das camadas e dependências; a IA propôs desenhos e explicou os custos |
| Contratos (HTTP, ports, DTOs) | Ambos | Revisei, aprovei e decidi manter só o `PUT`; a IA redigiu a maior parte |
| Regras de negócio | Ambos | Defini e validei o que entra no domínio; a IA comparou com o PRD e apontou riscos |
| Contexto e prompts do agente | Ambos | Dei as instruções e exigi documentação oficial; a IA redigiu arquivos de contexto |
| Configuração do Spring Boot | Ambos | Definimos versões e dependências; a IA ajustou o build |
| Implementação | Ambos | Participei das regras, escrevi trechos da persistência e do `Email` e apontei correções; a IA redigiu a maior parte |
| Testes | Ambos | Escrevi os primeiros, defini o foco no essencial e executei a suíte; a IA escreveu a maior parte |
| Script de verificação | Agente | Pedi uma conferência repetível; a IA escreveu o script |
| Validação manual | Eu | Testei os endpoints no Swagger, subi o container e rodei o teste de contrato |
| Commits e push | Eu | Separei por funcionalidade, com agrupamentos preparados pela IA |

---

## 3. Como foi o fluxo

1. **PRD → spec:** li o desafio com o agente e registrei contrato e critérios de aceite em `docs/spec.md`.
2. **Spec → plano:** preparei o contexto do agente (`AGENTS.md`, rules, skills) e a estrutura de pacotes.
3. **Plano → código:** domínio, aplicação e persistência em blocos pequenos; web e testes em um bloco maior, por causa do prazo.
4. **Revisão:** pedi uma auditoria contra o desafio e separei o resultado em commits por funcionalidade, lendo o diff de cada um.

**Aprovava** quando entendia a mudança e ela respeitava as camadas e o escopo. **Rejeitava** quando ampliava o escopo, mudava a stack ou chegava grande demais para revisar.

### Como direcionei o agente

Trechos das minhas instruções, como foram escritas, e o efeito de cada uma:

| Instrução | Efeito |
|---|---|
| "lembrando que eu n quero que vc altere nada sem me explicar e ter minha aprovação" | O agente passou a explicar antes de alterar |
| "Quero priorizar os testes mais relevantes e importantes" | Poucos testes, ligados aos critérios de aceite |
| "Não quero aprovar alterações automaticamente. Estou revisando o código e preciso compreender o que foi feito." | Auditoria arquivo por arquivo |
| "o projeto utiliza Java 17, não Java 25. Garanta que todos os testes e implementações sejam compatíveis com Java 17." | Correção no build (`2154b04`) |
| "vamos manter somente o método `PUT`. Remova completamente o PATCH do projeto" | Escopo reduzido (`8f0a401`) |

### Contexto e consumo de tokens

- Mantive o contexto do projeto em arquivos (`AGENTS.md`, spec e status), para não reexplicar a cada sessão.
- Reduzi o esforço do modelo (`/effort medium`), pedi respostas objetivas e compactei o contexto (`/compact`).
- Acompanhei o consumo pelo dashboard do OmniRoute.

## 4. Decisões

| # | Decisão | O que o agente sugeriu | O que eu decidi | Por quê | Commit |
|---|---|---|---|---|---|
| 1 | Versão do Spring Boot | Voltar para 3.x, como diz o desafio | Manter 4.2.1 | Autorizado pela pessoa responsável pelo teste | `ce20d04` |
| 2 | Edição de colaborador | Remover `PUT` e `PATCH`, fora do PRD | Manter só o `PUT` | Mostrar atualização sem a complexidade do PATCH | `8f0a401`, `13c092d` |
| 3 | Domínio do e-mail | Não restringir a domínio corporativo | Aceitar a sugestão | O PRD exige só formato válido e unicidade | — |
| 4 | Caixa do e-mail | Guardar em minúsculas | Aceitar | Evitar duplicidade por maiúsculas | `d9b64d6` |
| 5 | Beans dos casos de uso | Registrar em `UseCaseConfig`, sem `@Service` | Aceitar | Manter a aplicação sem Spring | `a558ee3` |
| 6 | Lombok | Só `@Getter` e `@RequiredArgsConstructor` | Aceitar | `@Setter` permitiria pular as validações | `2625dce` |
| 7 | Histórico | Commits por funcionalidade, sem reescrever o que já foi publicado | Aceitar | Histórico legível e verdadeiro | `8f0a401`–`093137d` |
| 8 | Status HTTP no Swagger | Anotar o controller com `@ApiResponse` | Questionei se o tratamento de exceções já não fazia isso e aceitei após a explicação | O handler define o comportamento; as anotações documentam o contrato | `06e541d` |
| 9 | Quantidade de testes | Acrescentar testes unitários | Manter só os necessários para os critérios e o desafio | Evitar testes redundantes ou que só verificam mock | `d52da18` |

## 5. Intervenções

### 1. Java 25 no lugar de Java 17
- **O que o agente fez:** diante de testes que falhavam no meu JDK 17.0.2, passou a rodá-los com Java 25.
- **Como percebi:** li a explicação do agente.
- **Como corrigi:** exigi Java 17. A causa era a leitura de cgroups v2; a correção foi configurar o `maven-surefire-plugin`.
- **Para não repetir:** regra no `AGENTS.md`.
- **Commit:** `2154b04`

### 2. Escopo além do PRD
- **O que o agente fez:** a spec montada com ele incluía `PUT` e `PATCH`, e o `docs/prd.md` foi alterado para incluí-los.
- **Como percebi:** auditoria comparando o repositório com o documento original do desafio.
- **Como corrigi:** removi o `PATCH`, registrei o `PUT` como extensão e restaurei o PRD.
- **Para não repetir:** regra no `AGENTS.md`.
- **Commit:** `8f0a401`

### 3. Muitos arquivos de uma vez
- **O que o agente fez:** implementou a camada web e os testes em um bloco único.
- **Como percebi:** não conseguia acompanhar o diff.
- **Como corrigi:** pedi explicação de cada arquivo e dividi em commits por funcionalidade, revisando um a um.
- **Para não repetir:** regra no `AGENTS.md`.
- **Commits:** `a558ee3`, `3590364`, `13c092d`, `0d2965b`

### 4. OmniRoute descrito como orquestrador
- **O que o agente fez:** escreveu que o OmniRoute coordenava os arquivos Markdown do projeto.
- **Como percebi:** li o texto e comparei com o funcionamento real.
- **Como corrigi:** separei nos documentos o serviço de roteamento das instruções do repositório.

### 5. Commits automáticos
- **O que o agente fez:** sugeriu executar os commits, com mensagens em inglês.
- **Como percebi:** ao ler os comandos propostos.
- **Como corrigi:** passei a digitar todos os commits, em português.
- **Para não repetir:** regra no `AGENTS.md` e na skill `git-commit-assistant`.

### 6. Testes redundantes
- **O que o agente fez:** propôs e escreveu testes que repetiam o que os testes HTTP já cobriam, um deles verificando só a chamada ao mock.
- **Como percebi:** ao acompanhar a proposta, pedi que não enchesse o projeto de testes desnecessários.
- **Como corrigi:** pedi uma análise da suíte contra o desafio; os redundantes foram retirados.
- **Commit:** `d52da18`

## 6. Prompts

### Funcionou: auditoria sem suposições
```text
Quero que você faça uma auditoria final da nossa arquitetura de IA antes de realizarmos o commit na branch develop.
Analise os seguintes pontos:
1. Skills: confirme se são descobertas e utilizadas automaticamente ou se dependem de instrução.
2. Workflows: verifique se estão conectados aos agentes.
3. Não invente testes ou confirme funcionalidades sem evidências.
Ao final, quero uma conclusão sincera: nossa arquitetura está pronta para ser versionada?
```
**Por que:** exigir evidências fez o agente separar o que era integração real do que era só documento.

### Funcionou: organizar commits sem mexer no código
```text
Vamos focar exclusivamente na organização dos commits neste momento.

Quero que você analise todas as alterações atuais do projeto e proponha uma estratégia para dividir esse conjunto de mudanças em commits separados por funcionalidades (*features*).

A ideia é agrupar todos os arquivos que fazem parte de um mesmo fluxo, como Controller, Service, Mapper, Adapter, persistência e testes, criando commits pequenos, coerentes e independentes sempre que possível.

**Siga esta ordem:**

1. Analise o `git status`, o histórico e o diff completo das alterações.
2. Identifique quais funcionalidades foram implementadas e quais arquivos pertencem a cada uma.
3. Proponha uma sequência de commits, com os arquivos de cada grupo e sugestões de mensagens seguindo Conventional Commits.
4. Ensine-me a separar e executar cada commit passo a passo. Quero revisar cada grupo antes de confirmar.
5. Não perca nenhuma alteração e não misture funcionalidades diferentes.

**Importante:** neste momento, não altere nenhum código, não refatore, não implemente melhorias e não faça testes. Nosso único objetivo é organizar e registrar corretamente as alterações existentes no Git.

Depois que todos os commits estiverem concluídos, vamos revisar o projeto, executar os testes, validar os endpoints pelo Swagger e, por último, configurar o Docker e finalizar a documentação.

Quero fazer isso de maneira organizada, aprendendo como separar as alterações por feature e construindo um histórico de commits profissional e coerente.
```
**Por que:** um objetivo único, ordem definida e limites claros. O agente preparou um patch por funcionalidade, sem alterar os arquivos.

### Não funcionou: acionamento automático de skills
```text
Quero que os agentes identifiquem automaticamente quais Skills precisam utilizar, sem que eu precise pedir individualmente.
```
**Aprendizado:** Markdown não executa nada. É preciso dizer qual mecanismo se espera e pedir que o agente aponte as limitações.

## 7. Como verifiquei o código gerado

- **Revisão de diffs** antes dos commits, grupo por grupo. Numa delas, o agente apontou um `findById` que devolvia sempre vazio, e corrigi antes de commitar.
- **Testes unitários e de integração:** executei a suíte; a versão atual tem 20 testes (`./mvnw clean verify`).
- **Validação manual:** testei os endpoints pelo Swagger UI.
- **Container:** subi a aplicação com Docker Compose e rodei `scripts/smoke-test.sh`, com nove verificações e nenhuma falha.
- **CI:** o GitHub Actions repete o build, os testes e o teste em container a cada push.
- **Apoio do agente:** compilou e testou isoladamente cada commit de `8f0a401` a `093137d` e disparou oito cadastros simultâneos com o mesmo e-mail (um `201`, sete `409`).

A validação final de cada funcionalidade e a revisão antes da entrega são minha responsabilidade.

---

## 8. O que eu não deleguei, e por quê

- **Decisões de escopo, versões e regras de negócio:** sou eu quem precisa defendê-las.
- **Aprovação do código:** nada foi commitado sem eu receber o grupo para revisar.
- **Commits e push:** são o registro do que aceitei.

---

## 9. Números

- **Código escrito pelo agente** (pergunta do desafio): cerca de **80%** das linhas, pela medição abaixo.
- **Tempo total aproximado:** cerca de 15 horas de sessões ativas no Claude Code, entre 28 e 30/12/2026 (soma dos intervalos de até 15 minutos entre mensagens; não inclui estudo fora das sessões).
- **Ajustes finais:** depois da medição abaixo, o agente implementou anotações do Swagger, `@Size`, remoção de espaços, testes e documentação, com a minha autorização. A tabela não inclui essas linhas.
- **Origem das linhas de código** (383 linhas de Java e SQL, sem imports, comentários e linhas curtas), medida em 30/12/2026:

| Origem | Produção | Testes | Total |
|---|---|---|---|
| Gravada diretamente por um agente | 199 | 109 | **80%** |
| Mostrada no chat antes de entrar no código | 31 | 15 | **12%** |
| Sem correspondência nos registros da IA | 29 | 0 | **8%** |

**Método:** comparei cada linha atual com o texto produzido pelos agentes nas transcrições locais do Claude Code. É uma aproximação: linhas genéricas podem coincidir, a terceira categoria inclui código gerado por Initializr ou IDE, e o que foi escrito em outras ferramentas não aparece. A medida é de quem redigiu as linhas, não de quem decidiu o que elas fazem: as decisões estão nas seções 2 a 5.

---

## 10. O que eu faria diferente

- Manteria o `docs/prd.md` idêntico ao original desde o início.
- Commitaria por funcionalidade enquanto implementava, sem separar depois.
- Atualizaria a documentação junto com o código.
- Atualizaria o JDK local antes de começar.
