# Diário de desenvolvimento com agentes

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

| Parte | Quem fez | Como |
|---|---|---|
| Regras de negócio | Ambos | Discutimos; a decisão final foi minha |
| Arquitetura e decisões técnicas | Ambos | O agente propôs alternativas; eu escolhi |
| Configuração inicial do Spring Boot | Ambos | Versões e dependências definidas em conjunto |
| Contratos, interfaces, ports e DTOs | Principalmente a IA | Gerados a partir da spec |
| Domínio, casos de uso e persistência | Ambos | Implementação majoritariamente por agentes; participei das regras e escrevi trechos da persistência e do `Email` |
| Web, tratamento de erros e testes | Principalmente a IA | Revisei antes de commitar |
| Lombok, remoção do PATCH, CI e documentação | Principalmente a IA | Tarefas repetitivas, sob minha direção |
| Comandos Git e commits | Eu | Controlo o que entra no histórico |

---

## 3. Como foi o fluxo

1. **PRD → spec:** li o desafio com o agente e registrei contrato e critérios de aceite em `docs/spec.md`.
2. **Spec → plano:** preparei o contexto do agente (`AGENTS.md`, rules, skills) e a estrutura de pacotes.
3. **Plano → código:** domínio, aplicação e persistência em blocos pequenos; web e testes em um bloco maior, por causa do prazo.
4. **Revisão:** pedi uma auditoria contra o desafio e separei o resultado em commits por funcionalidade, lendo o diff de cada um.

**Aprovava** quando entendia a mudança e ela respeitava as camadas e o escopo. **Rejeitava** quando ampliava o escopo, mudava a stack ou chegava grande demais para revisar.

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

- Leitura do diff antes dos commits. Foi assim que um `findById` devolvendo sempre vazio foi pego antes de entrar no histórico.
- `./mvnw clean verify` com 18 testes; o agente também compilou e testou cada um dos commits de `8f0a401` a `093137d` isoladamente.
- Chamadas HTTP com a aplicação rodando, incluindo oito cadastros simultâneos com o mesmo e-mail (um `201`, sete `409`), antes da divisão dos commits.

## 8. O que eu não deleguei, e por quê

- **Commits e push:** são o registro do que aceitei.
- **Decisões de escopo e versões:** sou eu quem precisa defendê-las.

## 9. Números

- **Tempo total aproximado:** _a preencher_ (as sessões registradas vão de 28 a 30/12/2026)
- **Origem das linhas de código** (394 linhas de Java e SQL, sem imports, comentários e linhas curtas), medida em 30/12/2026:

| Origem | Produção | Testes | Total |
|---|---|---|---|
| Gravada diretamente por um agente | 204 | 114 | **81%** |
| Mostrada no chat antes de entrar no código | 33 | 15 | **12%** |
| Sem correspondência nos registros da IA | 28 | 0 | **7%** |

**Método:** comparei cada linha atual com o texto produzido pelos agentes nas transcrições locais do Claude Code. É uma aproximação: linhas genéricas podem coincidir, a terceira categoria inclui código gerado por Initializr ou IDE, e o que foi escrito em outras ferramentas não aparece. A medida é de quem redigiu as linhas, não de quem decidiu o que elas fazem.

---

## 10. O que eu faria diferente

- Manteria o `docs/prd.md` idêntico ao original desde o início.
- Commitaria por funcionalidade enquanto implementava, sem separar depois.
- Atualizaria a documentação junto com o código.
- Atualizaria o JDK local antes de começar.
