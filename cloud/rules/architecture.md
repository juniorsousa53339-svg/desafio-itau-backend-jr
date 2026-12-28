# Regras de arquitetura

- A aplicação deve seguir Arquitetura Hexagonal de forma proporcional ao escopo.
- O domínio não deve depender de Spring MVC, JPA ou detalhes de infraestrutura.
- Controllers devem adaptar HTTP e delegar aos casos de uso.
- Regras de negócio não devem ficar exclusivamente em controllers.
- A aplicação deve depender de portas, não de implementações técnicas.
- Adaptadores de persistência devem ficar isolados da lógica de negócio.
- Não criar abstrações, módulos ou value objects sem benefício demonstrável.
- Qualquer exceção à direção de dependências deve ser justificada e documentada.
