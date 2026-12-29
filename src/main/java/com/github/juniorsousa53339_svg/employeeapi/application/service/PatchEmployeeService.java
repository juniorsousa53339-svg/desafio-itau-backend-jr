package com.github.juniorsousa53339_svg.employeeapi.application.service;

import com.github.juniorsousa53339_svg.employeeapi.application.command.PatchEmployeeCommand;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.PatchEmployeeUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.out.EmployeeRepositoryPort;
import com.github.juniorsousa53339_svg.employeeapi.domain.exception.EmailAlreadyExistsException;
import com.github.juniorsousa53339_svg.employeeapi.domain.exception.EmployeeNotFoundException;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Email;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;

/** Implementação do caso de uso de atualização parcial (PATCH). */
public class PatchEmployeeService implements PatchEmployeeUseCase {

    private final EmployeeRepositoryPort employeeRepository;

    public PatchEmployeeService(EmployeeRepositoryPort employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee patchEmployee(PatchEmployeeCommand command) {
        Employee employee = employeeRepository.findById(command.id())
                .orElseThrow(() -> new EmployeeNotFoundException("Colaborador não encontrado"));

        if (command.name() != null) {
            employee.updateName(command.name());
        }

        if (command.email() != null) {
            Email email = new Email(command.email());

            if (employeeRepository.existsByEmailAndIdNot(email, employee.getId())) {
                throw new EmailAlreadyExistsException("E-mail já cadastrado");
            }

            employee.updateEmail(email);
        }

        if (command.department() != null) {
            employee.updateDepartment(command.department());
        }

        return employeeRepository.save(employee);
    }
}
