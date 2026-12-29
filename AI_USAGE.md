# Diário de Desenvolvimento com Agentes de IA (`AI_USAGE.md`)

Este documento cumpre o requisito obrigatório do Desafio Técnico para Engenheiro(a) de Software Júnior do Banco Itaú. Ele detalha com total transparência o setup tecnológico, a divisão do trabalho, as decisões técnicas, as intervenções humanas e o uso consciente de IA ao longo do projeto.

---

## 1. Setup

- **Ferramenta(s) e modelo(s) usados:**
  - Interface de agente: Claude Code CLI integrada ao terminal Linux / IntelliJ IDEA.
  - Modelos utilizados: Família Claude (Claude 3.5 Sonnet / Fable) e Gemini/GPT via roteamento.
  - Camada de Roteamento Local: **OmniRoute** (executado localmente na máquina, permitindo alternância entre provedores e visualização de consumo em dashboard).
- **Por que escolhi essa ferramenta:**
  - A combinação do Claude Code no terminal com o OmniRoute local oferece independência de provedor único, acesso direto à inspeção dos arquivos do projeto e acompanhamento de cotas, sem depender de "caixas pretas".
- **Arquivo de contexto criado (`AGENTS.md` / `CLOUD.md`) e o que coloquei nele:**
  - `AGENTS.md` na raiz: Stack do projeto (Java 17+, Spring Boot 4.2.1), comandos do Maven Wrapper (`./mvnw`), regras de isolamento das camadas hexagonais (o que pode depender do quê), convenções de testes comportamentais e lista expressa de anti-patterns a evitar.
  - `CLOUD.md`: Contexto ampliado do projeto, requisitos obrigatórios vs diferenciais, status arquitetural e links para documentação oficial.
- **Criei skills, comandos ou agentes? Quais e para quê?**
  - **Agentes Especializados (`cloud/agents/`):**
    - `mentor.md`: Engenheiro sênior para mentoria didática, perguntas reflexivas e orientação passo a passo sem entrega de código pronto.
    - `code-reviewer.md`: Focado em SOLID, qualidade, legibilidade e limites estritos da Arquitetura Hexagonal.
    - `test-engineer.md`: Focado em derivar cenários a partir dos critérios de aceite da spec (testes comportamentais e cenários negativos).
  - **Skills Reutilizáveis (`cloud/skills/`):**
    - `official-documentation`: Procedimento para priorizar e referenciar estritamente as documentações oficiais do Java e Spring Boot.
    - `decision-analysis`: Procedimento para mapear contexto, alternativas, trade-offs e riscos antes de qualquer decisão técnica.
    - `git-commit-assistant`: Procedimento que me guia passo a passo em cada comando do Git com Conventional Commits em português, sem automação destrutiva.
  - **Workflows (`cloud/workflows/`):**
    - `engineering-lifecycle.md`: Ciclo do requisito à documentação.
    - `context-handoff.md`: Retomada de contexto e handoff seguro entre sessões.

---

## 2. Divisão do Trabalho

| Parte do Projeto | Quem fez | Por quê |
|---|---|---|
| Inicialização Git, Branches e Conexão SSH | Ambos | Eu executei cada comando no terminal Linux para fixar o fluxo; o agente orientou a sequência e resolução do merge inicial. |
| Análise do Desafio e PRD (`docs/prd.md`) | Ambos | O agente extraiu os requisitos do documento oficial e eu revisei o escopo (cadastro, listagem, remoção). |
| Especificação Funcional e Técnica (`docs/spec.md`) | Ambos | O agente estruturou os critérios de aceite e contratos HTTP; eu validei a aderência às regras de negócio. |
| Arquitetura de IA (Agents, Rules, Skills) | Ambos | Estruturamos os papéis colaborativos em conjunto, com auditoria de código e eliminação de suposições falsas. |
| Estrutura de Pacotes Hexagonal (Fase 2) | Eu com mentoria do agente | O agente orientará o desenho dos limites (domain, application, adapters, infra); eu criarei e validarei os pacotes. |
| Implementação das Classes e Entidades (Fase 2) | Eu com mentoria do agente | Eu escreverei o código compreendendo cada classe; o agente atuará orientando e revisando. |
| Testes Automatizados (Fase 2) | Ambos | O Test Engineer derivará a matriz de cobertura; eu implementarei os testes com JUnit 5 e Mockito. |
| Code Review e Ajustes (Fase 2) | Ambos | O Code Reviewer apontará eventuais violações de camadas; eu avaliarei e aplicarei as correções. |

---

## 3. Como foi o fluxo

1. **Do PRD para a Spec:** Lemos integralmente o arquivo do desafio fornecido (`teste junior.md`), extraímos o problema de colaboradores em planilhas para `docs/prd.md` e detalhamos cada endpoint, regra de validação, erro esperado e critério de aceitação em `docs/spec.md`.
2. **Da Spec para o Plano:** Antes de qualquer linha de código Java, definimos a infraestrutura de apoio com IA (`AGENTS.md`, `rules/`, `skills/`), garantindo que o agente tivesse limites claros e conhecesse a stack exigida.
3. **Do Plano para a Implementação:** Dividimos a esteira em duas fases rígidas: Fase 1 (Infraestrutura de IA e Contexto) e Fase 2 (Arquitetura Hexagonal e Implementação). Nenhuma classe de software foi criada na Fase 1.
4. **Critérios de Revisão e Aprovação:**
   - Só aprovei mudanças que li, compreendi e verifiquei no diff.
   - Rejeitei qualquer tentativa de "fazer tudo de uma vez" ou automatizar passos que eu desejava executar manualmente (ex: commits).
   - Exigi que o agente declarasse a verdade sobre a ferramenta (sem inventar que o OmniRoute orquestra arquivos markdown).

---

## 4. Decisões Técnicas

| # | Decisão | O que o agente sugeriu | O que eu decidi | Por quê | Commit |
|---|---|---|---|---|---|
| 1 | Versão do Spring Boot | Sugeriu regredir para 3.x com base no edital antigo | Manter versão estável atual 4.2.1 do Initializr | Confirmação técnica de que o requisito de 3.x estava desatualizado; compilação e dependências 100% resolvidas | `ce20d04` |
| 2 | Quantidade de Agentes | Sugestão de múltiplos agentes (DevOps, DB, etc.) | Limitar a 3 agentes focados (Mentor, Reviewer, Test Engineer) | Evitar complexidade artificial; escopo júnior exige simplicidade e clareza | `ce20d04` |
| 3 | Papel do OmniRoute | Documentar como camada de orquestração do projeto | Separar como serviço local de roteamento do ambiente | Transparência técnica: OmniRoute roteia modelos via terminal, mas a persistência do projeto está no Git | Pendente |
| 4 | Fluxo de Git e Idioma | Sugestão inicial de commits automáticos em inglês | GitFlow manual (`main`/`develop`) com mensagens em português | Praticar os comandos no terminal Linux e padronizar o histórico do repositório em português | `ce20d04` |
| 5 | Ordem de Implementação | Iniciar criando pacotes e classes de uma vez | Concluir e auditar a arquitetura de IA antes de qualquer pacote Java | "Spec antes do prompt" e isolamento de etapas de engenharia | `ce20d04` |
| 6 | Estrutura de Requests e Commands | Unificar tipos semelhantes em uma abstração comum | Manter DTOs separados por operação e Commands mínimos por caso de uso | POST, PUT e PATCH possuem semânticas diferentes; unificação agora adicionaria acoplamento sem ganho claro | `bc34a44` |
| 7 | Identificador nas Responses | Ocultar o ID interno por privacidade | Manter `Long id` no `EmployeeResponse` nesta API interna | O ID identifica o recurso e dá suporte a PUT/PATCH/DELETE; ocultação não substitui autorização | `bc34a44` |
| 8 | Semântica de PATCH | Usar uma única atualização genérica | Separar `PatchEmployeeUseCase` e manter campos opcionais | PATCH exige preservar campos omitidos e validar somente campos informados | Pendente até implementação |
| 9 | Estrutura inicial | Criar domínio e implementação completos em uma única etapa | Commitar primeiro uma arquitetura estrutural e aguardar nova fase | Evitar antecipar lógica sem especificação detalhada e criar uma base revisável | `bc34a44` |

---

## 5. Intervenções Humanas (Mínimo 3 documentadas)

### Intervenção 1 — Alinhamento da realidade do OmniRoute vs Arquitetura Documental
- **O que o agente fez:** Escreveu textos sugerindo que o OmniRoute atuava como um orquestrador integrado aos arquivos markdown do projeto, como se o software roteasse automaticamente os agentes.
- **Como percebi:** Li atentamente o texto gerado no diff e confrontei com a realidade da minha máquina (onde o OmniRoute roda no terminal local e fornece o proxy, sem ler arquivos markdown do projeto).
- **Como corrigi:** Ordenei a reformulação imediata dos documentos para deixar explícito que o OmniRoute é um recurso local de roteamento do ambiente de desenvolvimento, enquanto os agentes e regras são documentações do repositório.
- **O que mudei para não repetir:** Criei uma seção específica em `AI_USAGE.md` e `cloud/omniroute/README.md` delimitando o que é serviço local e o que é arquivo do projeto.

### Intervenção 2 — Decisão da versão do Spring Boot: Initializr moderno (4.2.1) vs Edital (3.x)
- **O que o agente fez:** Durante a análise preliminar, ao notar referências antigas a Spring Boot 3.x na documentação, propôs alterar o `pom.xml` para regredir para a versão 3.x.
- **Como percebi:** Ao ler a proposta do agente alertando sobre a divergência entre o POM (4.2.1) e as menções documentais a 3.x.
- **Como corrigi:** Intervim informando que confirmei com os responsáveis pelo teste que a referência a 3.x estava legada/desatualizada e que a decisão deliberada foi manter a versão estável atual gerada pelo Spring Initializr (4.2.1), instruindo o agente a atualizar todos os documentos do projeto.
- **O que mudei para não repetir:** Atualizei `AGENTS.md`, `CLOUD.md`, `README.md` e `PROJECT_STATUS.md` para registrar formalmente a versão 4.2.1 como a versão oficial do projeto.

### Intervenção 3 — Recusa de Commits Automáticos e Padronização de Idioma
- **O que o agente fez:** Sugeriu mensagens de commit em inglês e preparou para executar commits diretamente pelo terminal.
- **Como percebi:** Ao ler a resposta com a sugestão de mensagem em inglês e comandos compostos.
- **Como corrigi:** Interrompi a execução, determinei que todos os commits seriam digitados manualmente por mim passo a passo, e estabeleci que as mensagens seguiriam Conventional Commits em português.
- **O que mudei para não repetir:** Atualizei a skill `git-commit-assistant` para proibir categoricamente a execução automática de comandos Git pela IA.

---

## 6. Prompts

### Prompts que funcionaram bem:

#### Prompt 1 — Auditoria honesta de automação
```text
Quero que você faça uma auditoria final da nossa arquitetura de IA antes de realizarmos o commit na branch develop.
Analise os seguintes pontos:
1. Skills: confirme se são descobertas e utilizadas automaticamente ou se dependem de instrução.
2. Workflows: verifique se estão conectados aos agentes.
3. Não invente testes ou confirme funcionalidades sem evidências.
Ao final, quero uma conclusão sincera: nossa arquitetura está pronta para ser versionada?
```
*Por que funcionou:* O prompt proibiu expressamente a alucinação ("não invente testes sem evidências"), forçando o modelo a admitir com clareza a diferença entre uma integração executável e um catálogo declarativo em Markdown.

#### Prompt 2 — Isolamento da Fase de IA vs Fase de Pacotes
```text
Antes de encerrarmos a arquitetura de IA, faça uma última análise objetiva:
O que ainda podemos implementar agora, sem depender da estrutura de pacotes do software, de classes ou de funcionalidades que ainda não existem?
Depois desse commit, iniciaremos a arquitetura do software, começando exclusivamente pela criação e organização dos pacotes da Arquitetura Hexagonal. Não crie classes ainda.
```
*Por que funcionou:* Delimitou uma fronteira de escopo clara, impedindo que o modelo gerasse código Java prematuro antes do planejamento dos pacotes.

### Prompt que não funcionou bem e o aprendizado:

#### Prompt inicial sobre acionamento automático de Skills
```text
Quero que os agentes identifiquem automaticamente quais Skills precisam utilizar, sem que eu precise pedir individualmente.
```
*O que aprendi:* Arquivos Markdown não possuem motor de execução próprio. Pedir "automação" sem um orquestrador executável levou o modelo a tentar embelezar a descrição. Aprendi que é fundamental especificar o mecanismo esperado (ex: roteamento via `AGENTS.md`) e exigir que o modelo aponte as limitações da ferramenta em vez de prometer automação mágica.

---

## 7. Como verifiquei o código e as documentações geradas

- Inspeção visual de cada arquivo criado via IntelliJ IDEA e terminal Linux.
- Análise de consistência e referências cruzadas entre `AGENTS.md`, `cloud/README.md`, `cloud/agents/` e `cloud/skills/`.
- Verificação de formatação e ausência de problemas de whitespace com `git diff --check`.
- Verificação do status de versionamento com `git status` e `git diff --cached --stat`.
- Validação estrita contra os requisitos do edital (`teste junior.md`).

---

## 8. O que eu não deleguei ao agente, e por quê

- **Digitação e execução de comandos Git:** Fiz questão de digitar cada comando (`git status`, `git add`, `git commit`, `git push`) no meu terminal Linux para consolidar o aprendizado prático de GitFlow.
- **Tomada de decisão arquitetural:** O agente apresentou alternativas e prós/contras, mas a decisão final (ex: adotar 3 agentes, manter Spring Boot 4.2.1, usar Hexagonal) foi minha.
- **Validação de escopo:** Não permiti que o agente adicionasse bibliotecas ou funcionalidades fora de escopo (como Spring Boot Admin ou múltiplos módulos Maven desnecessários).

---

## 9. Números (Etapa 1 — Arquitetura de IA)

- **Tempo total aproximado nesta etapa:** ~4 horas de análise, desenho e refinamento documental.
- **% estimada de documentação escrita com apoio do agente:** ~85% (estruturação textual colaborativa, com 100% de revisão e validação humana).
- **% estimada de código Java da aplicação escrito pelo agente:** Estrutura arquitetural criada com apoio de IA; a implementação funcional ainda não começou. A execução desta etapa será registrada antes da primeira implementação.

---

## 10. Estado atual e próximo passo

- A estrutura arquitetural inicial foi commitada como `bc34a44` na `develop` e enviada para `origin/develop`.
- H2 em memória é o banco único configurado para aplicação local, testes e Docker; Swagger UI e console ficam habilitados apenas com perfil explícito `h2`.
- O starter oficial `spring-boot-h2console` foi adicionado porque o Spring Boot 4.2 requer esse módulo para a configuração do console H2.
- Nesta etapa, as classes de teste relacionadas à configuração foram esvaziadas conforme decisão do desenvolvedor; foi executada somente a compilação de classes de teste.
- O runtime da imagem e o ambiente local consultado usam Eclipse Temurin/SapMachine; OpenJ9 não está configurado.
- O documento OpenAPI ainda não lista paths: os métodos REST do controller continuam sem implementação, fora do escopo desta etapa.
- A validação da execução Docker e da pipeline permanece pendente.
- O próximo trabalho deve começar pela entidade rica, Commands, ports e casos de uso, após confirmar o contrato HTTP e a semântica de PATCH.

## 11. O que eu faria diferente

- Teria alinhado antecipadamente a versão do Spring Boot 4.2.1 no PRD e na especificação para evitar refações documentais decorrentes de referências legadas ao 3.x.
- Teria definido a separação entre OmniRoute (ferramenta local) e repositório logo no primeiro prompt, evitando refações na documentação explicativa.
