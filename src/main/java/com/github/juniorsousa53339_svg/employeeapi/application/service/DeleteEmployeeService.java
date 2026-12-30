package com.github.juniorsousa53339_svg.employeeapi.application.service;

import lombok.RequiredArgsConstructor;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.DeleteEmployeeUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.out.EmployeeRepositoryPort;
import com.github.juniorsousa53339_svg.employeeapi.domain.exception.EmployeeNotFoundException;

/** Implementação do caso de uso de remoção de colaboradores. */
@RequiredArgsConstructor
public class DeleteEmployeeService implements DeleteEmployeeUseCase {

    private final EmployeeRepositoryPort employeeRepository;

    @Override
    public void deleteEmployee(Long id) {
        if (employeeRepository.findById(id).isEmpty()) {
            throw new EmployeeNotFoundException("Colaborador não encontrado");
        }

        employeeRepository.deleteById(id);
    }
}
