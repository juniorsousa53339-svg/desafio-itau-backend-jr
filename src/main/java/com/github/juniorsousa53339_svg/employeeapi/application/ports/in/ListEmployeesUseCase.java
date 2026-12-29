package com.github.juniorsousa53339_svg.employeeapi.application.ports.in;

import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;

import java.util.List;

/** Porta de entrada para a listagem de colaboradores. */
public interface ListEmployeesUseCase {

    List<Employee> listEmployees();
}
