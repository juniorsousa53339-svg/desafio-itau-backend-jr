package com.github.juniorsousa53339_svg.employeeapi.infrastructure.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

/** Configuração estrutural da documentação OpenAPI/Swagger da API. */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Employee API",
                version = "1.0",
                description = "API interna para gerenciamento de colaboradores"
        )
)
public class OpenApiConfig {
}
