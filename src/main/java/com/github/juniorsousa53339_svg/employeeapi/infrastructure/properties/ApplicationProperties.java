package com.github.juniorsousa53339_svg.employeeapi.infrastructure.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Agrupa propriedades específicas da aplicação sem espalhar strings de configuração.
 * A declaração fica em infraestrutura e pode ser expandida sem acoplar domínio ou aplicação.
 */
@ConfigurationProperties(prefix = "employee-api")
public record ApplicationProperties(
) {
}
