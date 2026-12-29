package com.github.juniorsousa53339_svg.employeeapi.application.service;

import com.github.juniorsousa53339_svg.employeeapi.application.command.UpdateEmployeeCommand;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.UpdateEmployeeUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.out.EmployeeRepositoryPort;
import com.github.juniorsousa53339_svg.employeeapi.domain.exception.EmailAlreadyExistsException;
import com.github.juniorsousa53339_svg.employeeapi.domain.exception.EmployeeNotFoundException;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Email;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;

/** Implementação do caso de uso de atualização completa (PUT). */
public class UpdateEmployeeService implements UpdateEmployeeUseCase {

    private final EmployeeRepositoryPort employeeRepository;

    public UpdateEmployeeService(EmployeeRepositoryPort employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee updateEmployee(UpdateEmployeeCommand command) {
        Employee employee = employeeRepository.findById(command.id())
                .orElseThrow(() -> new EmployeeNotFoundException("Colaborador não encontrado"));

        Email email = new Email(command.email());

        if (employeeRepository.existsByEmailAndIdNot(email, employee.getId())) {
            throw new EmailAlreadyExistsException("E-mail já cadastrado");
        }

        employee.updateDetails(command.name(), email, command.department());

        return employeeRepository.save(employee);
    }
}
