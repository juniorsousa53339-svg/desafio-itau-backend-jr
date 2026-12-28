# Engenharia de software assistida por IA

## 1. Visão geral

Este projeto utiliza inteligência artificial como parte de uma esteira estruturada de engenharia de software. A IA apoia a análise de requisitos, o planejamento, a implementação colaborativa, os testes, a revisão de código e a documentação.

O objetivo não é delegar a construção inteira da aplicação a um modelo. O objetivo é combinar ferramentas de IA, documentação técnica, processos de revisão e participação humana para produzir uma solução que seja compreensível, verificável e tecnicamente justificável.

A utilização da IA segue três princípios:

- contexto antes da execução;
- especificação e planejamento antes do código;
- revisão humana antes da aceitação de qualquer resultado.

## 2. OmniRoute como camada de orquestração

O OmniRoute é utilizado como uma camada de roteamento entre diferentes provedores e modelos de IA. Em vez de depender exclusivamente de uma ferramenta ou fornecedor, o ambiente pode centralizar modelos de provedores como Anthropic, OpenAI, Google Gemini, GitHub Copilot e outros serviços compatíveis com a configuração adotada.

Essa abordagem permite selecionar diferentes modelos conforme a tarefa, alternar entre provedores disponíveis e utilizar mecanismos de fallback quando configurados. O ambiente de desenvolvimento pode acessar essa camada por ferramentas integradas, incluindo o IntelliJ IDEA, de acordo com a configuração local.

### Benefícios técnicos

- **Redução de dependência:** o desenvolvimento não fica operacionalmente limitado a um único provedor.
- **Flexibilidade:** diferentes modelos podem ser escolhidos conforme a necessidade de raciocínio, geração, revisão ou explicação.
- **Disponibilidade:** a alternância entre provedores pode reduzir interrupções causadas por limites, indisponibilidade ou falhas temporárias.
- **Centralização:** as integrações podem ser administradas por uma camada comum, em vez de configurar cada ferramenta de forma isolada.
- **Experimentação controlada:** modelos diferentes podem ser comparados para tarefas específicas sem mudar toda a organização do projeto.

O OmniRoute amplia a flexibilidade e a disponibilidade operacional do ambiente, mas não cria tokens infinitos, não garante disponibilidade ilimitada e não elimina as limitações individuais de cada provedor.

### Limites e precisão técnica

A continuidade do trabalho não acontece automaticamente apenas porque os provedores estão conectados. O OmniRoute realiza o roteamento conforme sua implementação e configuração, mas o contexto técnico do projeto precisa estar disponível para o modelo que assumir a tarefa.

Também é necessário diferenciar:

- funcionalidades fornecidas pelo OmniRoute;
- configurações específicas do ambiente local;
- capacidades da ferramenta de desenvolvimento utilizada;
- processos criados para este projeto.

Não são versionadas chaves de API, tokens, senhas, arquivos de credenciais ou configurações sensíveis.

Fonte pública de referência do OmniRoute:

- https://github.com/cheaper-inference/OmniRoute

## 3. Arquitetura de trabalho com IA

A arquitetura de IA do projeto organiza conhecimento, responsabilidades e procedimentos em componentes versionados:

```text
CLOUD.md
PROJECT_STATUS.md
AI_USAGE.md
        │
        ├── cloud/agents/       papéis especializados
        ├── cloud/rules/        restrições e padrões
        ├── cloud/skills/       procedimentos reutilizáveis
        ├── cloud/workflows/    fluxos de trabalho
        └── cloud/omniroute/    referência da integração
```

Esses componentes não fazem parte da arquitetura executável da API. Eles formam a infraestrutura de desenvolvimento assistido por IA e ajudam os modelos a trabalhar dentro dos limites técnicos definidos para o projeto.

### Agentes especializados

- **Mentor de Engenharia:** orienta o raciocínio, explica Java, Spring, DDD, SOLID, arquitetura Hexagonal e testes. Deve fazer perguntas e evitar entregar uma implementação completa sem participação do desenvolvedor.
- **Code Reviewer:** avalia diffs, qualidade, legibilidade, acoplamento, dependências entre camadas, manutenibilidade e aderência à arquitetura.
- **Test Engineer:** deriva cenários dos requisitos, define critérios de aceitação, avalia testes unitários e de integração e identifica cobertura comportamental ausente.

Cada agente possui objetivo, contexto obrigatório, limites de atuação e critérios de qualidade próprios.

### Rules

As rules definem restrições estáveis para evitar decisões inconsistentes, incluindo:

- fluxo de trabalho;
- limites da Arquitetura Hexagonal;
- padrões de código;
- estratégia de testes;
- práticas básicas de segurança.

### Skills

As skills descrevem procedimentos reutilizáveis, como:

- pesquisa em documentação oficial;
- análise de decisões técnicas;
- orientação manual para commits com Conventional Commits.

Uma skill não substitui um agente. Ela fornece um procedimento que pode ser utilizado por diferentes agentes e em diferentes etapas.

### Workflows

Os workflows organizam atividades recorrentes, como:

- análise, especificação, implementação, testes, revisão e documentação;
- retomada do trabalho e transferência de contexto entre sessões.

## 4. Esteira de engenharia

O desenvolvimento segue um fluxo incremental:

```text
análise de requisitos
        ↓
especificação e critérios de aceitação
        ↓
planejamento e análise de alternativas
        ↓
implementação colaborativa
        ↓
testes e validação
        ↓
code review e revisão arquitetural
        ↓
documentação e atualização do status
```

### Análise

Os requisitos, regras de negócio, critérios de aceite e arquivos afetados são analisados antes da implementação. Requisitos obrigatórios são diferenciados de melhorias opcionais.

### Planejamento

Decisões relevantes são discutidas considerando compatibilidade com os requisitos, impacto arquitetural, complexidade, manutenibilidade, segurança, testes e benefício real para o desafio.

### Implementação

As mudanças são pequenas e explicáveis. A IA pode sugerir código, orientar a implementação ou ajudar a investigar um problema, mas o desenvolvedor participa da construção e precisa compreender o resultado antes de aceitá-lo.

### Testes

Os testes são planejados a partir dos critérios de aceitação e das regras de negócio. A análise considera comportamento, cenários negativos, validações, persistência e limites entre componentes.

### Revisão

O resultado é revisado por leitura do código, análise do diff, execução de testes e avaliação dos limites arquiteturais. Uma resposta plausível ou uma suíte verde não é considerada suficiente sem revisão humana.

### Documentação

Decisões relevantes, intervenções, fontes consultadas e estado do projeto são documentados para preservar rastreabilidade e facilitar a retomada.

## 5. Persistência e continuidade de contexto

A continuidade entre diferentes sessões, modelos e provedores é obtida principalmente por documentação versionada no repositório, e não por uma memória compartilhada entre conversas.

### Fontes persistentes

- `CLOUD.md`: contexto técnico, requisitos principais, arquitetura planejada e decisões pendentes.
- `PROJECT_STATUS.md`: etapa atual, atividades concluídas, problemas conhecidos e próximo passo exato.
- `AI_USAGE.md`: metodologia de utilização da IA e limites do ambiente.
- `cloud/agents/`: responsabilidades e limites dos agentes.
- `cloud/rules/`: padrões e restrições aplicáveis.
- `cloud/skills/`: procedimentos reutilizáveis.
- `cloud/workflows/`: sequência operacional das atividades.
- Histórico Git: registro das alterações aceitas no projeto.

Ao iniciar uma sessão, o agente deve ler primeiro o status, o contexto e os documentos relevantes à tarefa. Em seguida, deve verificar o estado real do código e do Git antes de continuar.

Ao concluir uma etapa, o status deve registrar o que foi feito, os arquivos afetados, os problemas encontrados, as decisões tomadas e o próximo passo específico.

A documentação não substitui a análise do código. Uma nova IA deve validar o estado do repositório, pois arquivos podem estar desatualizados, incompletos ou em revisão.

## 6. Documentação oficial como fonte de conhecimento

Os agentes devem priorizar documentação oficial e compatível com as versões efetivamente utilizadas no projeto:

- Java: https://docs.oracle.com/en/java/
- Spring Boot: https://docs.spring.io/spring-boot/index.html
- Spring Framework: https://docs.spring.io/spring-framework/reference/

Também devem ser consultadas as fontes oficiais de bibliotecas adicionais quando forem adotadas.

O procedimento de pesquisa deve:

1. identificar a versão real no projeto;
2. localizar a API ou comportamento específico;
3. consultar a documentação compatível;
4. registrar a fonte relevante;
5. declarar incertezas ou limitações de verificação.

Blogs, fóruns e exemplos de terceiros podem complementar a investigação, mas não devem ser apresentados como documentação oficial. APIs ou compatibilidades não verificadas não devem ser afirmadas como fatos.

## 7. Supervisão humana e responsabilidades

O desenvolvedor continua responsável por:

- tomar decisões arquiteturais;
- aprovar planos e alterações;
- escrever e compreender o código;
- revisar respostas e diffs;
- validar testes e resultados;
- avaliar dependências e segurança;
- registrar decisões e intervenções;
- executar commits e pushes manualmente.

A IA não deve executar commits, pushes, merges, rebases ou alterações relevantes sem autorização explícita.

A utilização consciente da IA inclui rejeitar sugestões inadequadas, corrigir resultados incorretos e registrar intervenções significativas. O objetivo é demonstrar discernimento técnico, não sugerir que o agente acertou tudo de primeira.

## 8. Registro de uso e transparência

Este documento será atualizado conforme o fluxo real evoluir. Serão registrados, quando relevantes:

- provedores e modelos efetivamente utilizados;
- motivo da escolha de uma ferramenta;
- prompts reutilizáveis;
- decisões apoiadas pela IA;
- erros identificados;
- intervenções humanas;
- forma de validação dos resultados.

Não serão inventados resultados, sessões ou capacidades. O uso de IA será descrito de forma compatível com o que foi realmente configurado e verificado no ambiente.

## 9. Síntese

A proposta deste projeto não é apenas utilizar IA para produzir código. É estruturar um ambiente de engenharia assistida por IA no qual:

- diferentes modelos podem ser orquestrados por uma camada comum;
- agentes possuem responsabilidades especializadas;
- skills e workflows tornam procedimentos reutilizáveis;
- rules preservam padrões e limites arquiteturais;
- o contexto técnico é persistido no repositório;
- decisões e progresso são rastreáveis;
- o desenvolvedor mantém a supervisão, a validação e a responsabilidade final.

Essa abordagem combina flexibilidade de múltiplos provedores com práticas tradicionais de engenharia: especificação, revisão, testes, documentação e controle de versão.
