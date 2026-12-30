# Referência do OmniRoute

## Papel no ambiente local

O OmniRoute é um serviço local utilizado como recurso adicional do ambiente de desenvolvimento. O fluxo observado neste projeto é:

1. Executar `OmniRoute` em um terminal.
2. Manter o serviço local ativo.
3. Consultar o dashboard para acompanhar o provedor utilizado e o consumo de tokens.
4. Executar `claude` em outro terminal para iniciar a interface de IA.
5. Encerrar o serviço fechando o terminal em que o OmniRoute está rodando.

A interface de IA pode se comunicar com o serviço enquanto ele estiver iniciado e configurado. A disponibilidade depende do serviço local, dos provedores, das cotas, das credenciais e das configurações efetivamente utilizadas.

## O que o OmniRoute faz neste ambiente

- Atua como uma camada local entre a interface de IA e os provedores/modelos configurados.
- Permite trabalhar com diferentes provedores e modelos conforme a configuração disponível.
- Disponibiliza um dashboard para acompanhar o uso e identificar o provedor em utilização.
- Pode oferecer alternância ou fallback quando esses recursos estiverem configurados e forem suportados.

## Modelos acessados neste projeto

Pelo OmniRoute o desenvolvedor teve acesso a modelos da **NVIDIA**, ao **Claude Code** e ao **ChatGPT**.

## O que não está integrado ao repositório

O OmniRoute não está conectado automaticamente à arquitetura documental deste projeto. Ele não:

- seleciona o Agent adequado;
- aciona Skills;
- inicia Workflows;
- interpreta `AGENTS.md`;
- atualiza `PROJECT_STATUS.md`;
- compartilha automaticamente o histórico das sessões.

Os Agents, Skills, Rules e Workflows são instruções versionadas e independentes, consultadas pela ferramenta de IA conforme suas próprias capacidades e pelo fluxo definido em `AGENTS.md`.

## Limites

Não afirmar:

- tokens infinitos ou disponibilidade ilimitada;
- memória compartilhada automática entre provedores;
- integração automática com os componentes deste repositório;
- fallback sem configuração;
- compatibilidade garantida entre qualquer provedor, modelo ou ferramenta.

A alternância de provedor pode ampliar a disponibilidade operacional, mas continua limitada às cotas, credenciais, capacidade e comportamento de cada serviço.

## Segurança

Não versionar API keys, tokens, senhas, arquivos de credenciais, dados reais ou URLs privadas. Configurações locais devem permanecer fora do repositório ou ser fornecidas por mecanismos apropriados do ambiente.

## Fonte pública

- https://github.com/cheaper-inference/OmniRoute

Esta referência documenta o uso observado no ambiente deste projeto. Recursos específicos devem ser confirmados na versão e configuração realmente utilizadas.
