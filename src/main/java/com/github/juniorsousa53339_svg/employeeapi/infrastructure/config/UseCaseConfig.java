package com.github.juniorsousa53339_svg.employeeapi.infrastructure.config;

import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.CreateEmployeeUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.out.EmployeeRepositoryPort;
import com.github.juniorsousa53339_svg.employeeapi.application.service.CreateEmployeeService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Registra os casos de uso como beans, mantendo a camada de aplicação livre do Spring. */
@Configuration
public class UseCaseConfig {

    @Bean
    public CreateEmployeeUseCase createEmployeeUseCase(EmployeeRepositoryPort repository) {
        return new CreateEmployeeService(repository);
    }
}
