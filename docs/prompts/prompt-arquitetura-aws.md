# Prompt: arquitetura de homologação na AWS (proposta)

> A arquitetura descrita aqui é uma **proposta de evolução**. A aplicação não está implantada na AWS e o CI atual não faz deploy.

Copie o bloco abaixo e cole na ferramenta de IA escolhida.

```text
Você é um arquiteto de soluções AWS. Crie um diagrama de uma arquitetura SIMPLES de HOMOLOGAÇÃO para a minha API e explique-a. Vou apresentá-la em uma entrevista técnica de desenvolvedor júnior.

É uma PROPOSTA para evolução futura. Nada disso está implantado. Escreva isso no título e em um selo visível no diagrama: "Proposta: ainda não implantada".

==============================
1. O QUE EXISTE HOJE (fatos)
==============================
- Employee API: API REST monolítica em Java 17 e Spring Boot 4.2.1, com Arquitetura Hexagonal.
- Endpoints: POST, GET, PUT e DELETE de colaboradores em /employees. Porta 8080.
- Banco H2 em memória (os dados somem quando a aplicação encerra). Schema criado pelo Flyway, Hibernate apenas valida.
- Dockerfile multi-stage (Temurin 17), com usuário sem privilégios (UID 10001).
- docker-compose.yml apenas para uso local: ativa o perfil "h2" e publica a porta só em 127.0.0.1.
- Spring Boot Actuator no projeto, com health check em /actuator/health.
- Swagger/OpenAPI desligado por padrão.
- GitHub Actions: a cada push e pull request roda build, testes, relatório JaCoCo e, depois, sobe o container e testa a API. NÃO publica imagem e NÃO faz deploy.
- NÃO há autenticação, HTTPS, PostgreSQL nem recursos na AWS.

==============================
2. ARQUITETURA PROPOSTA
==============================
Uma única Region, uma VPC.

CI/CD
- Developer faz push para a branch main no GitHub.
- GitHub Actions: build e testes -> teste do container -> build da imagem -> push para o Amazon ECR, com a tag igual ao SHA do commit -> deploy.
- O job de deploy é novo, roda somente na main, depois dos testes, e usa o ambiente "homologacao" do GitHub.
- Autenticação do GitHub na AWS por OIDC, assumindo uma IAM Role temporária. Nenhuma access key salva no GitHub.
- O deploy usa o AWS Systems Manager Run Command para mandar a instância baixar a imagem e reiniciar o container. Sem SSH: a porta 22 fica fechada.
- Ao final, o pipeline aguarda o comando terminar e confere /actuator/health na própria instância (localhost). Se falhar, o job falha.

Aplicação
- Uma instância Amazon EC2 pequena, x86_64 (a imagem é construída em x86_64), em subnet pública, com Docker instalado, executando um único container da API.
- Security group da EC2: entrada somente na porta 8080 e somente dos IPs da equipe.
- A instância tem IP público para acessar ECR, Systems Manager e Secrets Manager pelo Internet Gateway. Sem NAT Gateway.
- IAM Role da instância com o mínimo necessário: ler a imagem no ECR, ler um único secret, usar o Systems Manager e gravar logs.
- Logs do container no Amazon CloudWatch Logs (driver awslogs do Docker).

Banco
- Amazon RDS for PostgreSQL, instância pequena, Single-AZ, sem acesso público, em subnets privadas (o DB subnet group exige subnets em duas Availability Zones).
- Security group do RDS: porta 5432 aceitando apenas o security group da EC2.
- Conexão com TLS e verificação do certificado (sslmode=verify-full), usando o certificado da AWS para o RDS, legível pelo usuário do container.
- Criptografia em repouso e backups automáticos ativados.
- Credenciais de um usuário próprio da aplicação no AWS Secrets Manager. O script de deploy lê o secret com a IAM Role da instância e entrega os valores ao container como variáveis de ambiente. Nada de senha no repositório, na imagem ou nos logs.
- Não usar rotação automática nesse secret, pois a aplicação lê a senha apenas ao iniciar. Ao trocar a senha, refazer o deploy.

==============================
3. O QUE PRECISA MUDAR NO PROJETO (desenhar como lista "antes de implantar")
==============================
- Adicionar o driver do PostgreSQL e o módulo do Flyway para PostgreSQL (flyway-database-postgresql).
- Parametrizar a conexão por ambiente. Hoje o application.properties fixa a URL e o driver do H2.
- Validar a migration V1 e a persistência contra PostgreSQL (por exemplo, com Testcontainers).
- Disponibilizar o certificado do RDS para o container.
- Criar o job de deploy no GitHub Actions.
- Na nuvem, não usar o perfil "h2" nem o docker-compose.yml local. Se a equipe precisar do Swagger, habilitar com SPRINGDOC_API_DOCS_ENABLED=true e SPRINGDOC_SWAGGER_UI_ENABLED=true.
Não há dados do H2 para migrar, porque ele é em memória: a migração é de tecnologia, e o Flyway cria o schema no PostgreSQL.

==============================
4. ESTILO VISUAL
==============================
- Excalidraw: traços desenhados à mão, fonte manuscrita legível, cantos arredondados, fundo claro, acabamento elegante, formato 16:9, textos em português.
- Identidade visual oficial da AWS: AWS Architecture Icons e o padrão de agrupamentos (Cloud, Region, VPC, Availability Zone, subnet pública e privada). Se não conseguir inserir os ícones oficiais, use caixas com o nome exato e a cor da categoria do serviço, e avise. Não desenhe ícones parecidos fingindo ser oficiais.
- Destaque quatro blocos: "Pipeline (GitHub)", "Infraestrutura AWS", "Container Docker (Spring Boot)", dentro da EC2, e "Amazon RDS for PostgreSQL".
- Fluxo da esquerda para a direita: Developer -> GitHub -> GitHub Actions -> ECR -> EC2/container -> RDS.
- Três tipos de seta, com legenda: deploy (numerada D1, D2, ...), requisição da equipe (numerada R1, R2, ...) e acesso a configuração, segredos e logs (pontilhada).
- Rotule as conexões com protocolo e porta.

==============================
5. EXPLICAÇÃO (curta, em linguagem simples)
==============================
- Função de cada serviço e por que foi escolhido.
- Passo a passo do deploy e de como voltar à versão anterior (implantar a tag anterior; lembrar que migrations do banco não são desfeitas sozinhas).
- Como a aplicação se comunica com o banco com segurança.
- Por que EC2: é simples de explicar e mostra Docker na prática. Custo assumido: cuidar do sistema operacional e das atualizações. Citar ECS com Fargate como alternativa, sem desenhar.
- Limitações: uma única instância (há parada no deploy e não há alta disponibilidade), HTTP sem TLS entre a equipe e a API, e sem autenticação. Por isso o acesso é restrito por IP e só devem ser usados dados fictícios.
- Itens que geram custo (EC2, disco, IP público, RDS, ECR, Secrets Manager, logs) e como reduzir: desligar fora do horário (o RDS parado volta a ligar sozinho após 7 dias). Não informe valores sem consultar a AWS Pricing Calculator.
- O que mudaria para produção (load balancer com HTTPS, autenticação, subnets privadas, mais de uma instância, Multi-AZ), em texto, sem colocar no desenho.
- Roteiro de fala de 2 minutos.

==============================
6. REGRAS
==============================
- Não adicione Kubernetes, microsserviços, filas, cache, API Gateway, CDN, load balancer ou NAT Gateway.
- Não invente funcionalidades na aplicação.
- Não afirme que algo da seção 2 já existe.

ENTREGA: um arquivo .excalidraw (JSON válido) para abrir em excalidraw.com. Se não conseguir, um SVG no mesmo estilo. Depois, a explicação.
```
