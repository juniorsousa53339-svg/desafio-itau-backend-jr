package com.github.juniorsousa53339_svg.employeeapi.application.service;

import lombok.RequiredArgsConstructor;
import com.github.juniorsousa53339_svg.employeeapi.application.command.CreateEmployeeCommand;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.CreateEmployeeUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.out.EmployeeRepositoryPort;
import com.github.juniorsousa53339_svg.employeeapi.domain.exception.EmailAlreadyExistsException;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Email;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;


/** Implementação do caso de uso de cadastro de colaboradores. */
@RequiredArgsConstructor
public class CreateEmployeeService implements CreateEmployeeUseCase {

    private final EmployeeRepositoryPort employeeRepository;

    @Override
    public Employee createEmployee(CreateEmployeeCommand command) {
        Email email = new Email(command.email());

        Employee employee = new Employee(command.name(), email, command.department());

        if (employeeRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("E-mail já cadastrado");
        }

        return employeeRepository.save(employee);
    }
}
