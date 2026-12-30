package com.github.juniorsousa53339_svg.employeeapi.application.service;

import lombok.RequiredArgsConstructor;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.ListEmployeesUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.out.EmployeeRepositoryPort;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;

import java.util.List;

/** Implementação do caso de uso de listagem de colaboradores. */
@RequiredArgsConstructor
public class ListEmployeesService implements ListEmployeesUseCase {

    private final EmployeeRepositoryPort employeeRepository;

    @Override
    public List<Employee> listEmployees() {
        return employeeRepository.findAll();
    }
}
