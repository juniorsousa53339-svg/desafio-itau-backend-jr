package com.github.juniorsousa53339_svg.employeeapi.application.service;

import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.ListEmployeesUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.out.EmployeeRepositoryPort;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;

import java.util.List;

/** Implementação do caso de uso de listagem de colaboradores. */
public class ListEmployeesService implements ListEmployeesUseCase {

    private final EmployeeRepositoryPort employeeRepository;

    public ListEmployeesService(EmployeeRepositoryPort employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Employee> listEmployees() {
        return employeeRepository.findAll();
    }
}
