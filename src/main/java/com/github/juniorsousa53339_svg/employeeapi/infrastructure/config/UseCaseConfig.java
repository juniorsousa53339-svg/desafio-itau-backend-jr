package com.github.juniorsousa53339_svg.employeeapi.infrastructure.config;

import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.CreateEmployeeUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.ListEmployeesUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.DeleteEmployeeUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.UpdateEmployeeUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.out.EmployeeRepositoryPort;
import com.github.juniorsousa53339_svg.employeeapi.application.service.CreateEmployeeService;
import com.github.juniorsousa53339_svg.employeeapi.application.service.ListEmployeesService;
import com.github.juniorsousa53339_svg.employeeapi.application.service.DeleteEmployeeService;
import com.github.juniorsousa53339_svg.employeeapi.application.service.UpdateEmployeeService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Registra os casos de uso como beans, mantendo a camada de aplicação livre do Spring. */
@Configuration
public class UseCaseConfig {

    @Bean
    public CreateEmployeeUseCase createEmployeeUseCase(EmployeeRepositoryPort repository) {
        return new CreateEmployeeService(repository);
    }

    @Bean
    public ListEmployeesUseCase listEmployeesUseCase(EmployeeRepositoryPort repository) {
        return new ListEmployeesService(repository);
    }

    @Bean
    public DeleteEmployeeUseCase deleteEmployeeUseCase(EmployeeRepositoryPort repository) {
        return new DeleteEmployeeService(repository);
    }

    @Bean
    public UpdateEmployeeUseCase updateEmployeeUseCase(EmployeeRepositoryPort repository) {
        return new UpdateEmployeeService(repository);
    }
}
