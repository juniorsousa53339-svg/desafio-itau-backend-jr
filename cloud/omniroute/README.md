# Referência do OmniRoute

## Papel no projeto

O OmniRoute é uma camada externa de roteamento entre provedores e modelos de IA configurados no ambiente do desenvolvedor. Pode centralizar acesso, permitir seleção de modelos e oferecer fallback conforme sua configuração e disponibilidade.

## O que esta documentação afirma

- O roteamento reduz a dependência operacional de um único provedor.
- A disponibilidade depende de provedores, cotas, credenciais e configuração.
- A alternância de modelo não cria memória compartilhada automaticamente.
- A continuidade do projeto depende dos arquivos versionados, das rules, das skills e da revisão humana.

## O que não deve ser afirmado

- Tokens infinitos ou disponibilidade ilimitada.
- Preservação automática de todo o histórico de conversas.
- Compatibilidade garantida entre qualquer modelo e ferramenta.
- Fallback sem configuração ou sem possíveis diferenças de comportamento.

## Segurança

Não versionar API keys, tokens, senhas, arquivos de credenciais ou URLs privadas. Configurações locais devem permanecer fora do repositório ou ser fornecidas por variáveis de ambiente, quando aplicável.

## Fonte pública

- https://github.com/cheaper-inference/OmniRoute

Esta referência descreve o papel do OmniRoute no fluxo deste projeto. Capacidades específicas devem ser confirmadas na versão e configuração realmente utilizadas.
