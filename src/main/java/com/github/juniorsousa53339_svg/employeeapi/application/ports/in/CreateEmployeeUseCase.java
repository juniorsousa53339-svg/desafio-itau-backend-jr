package com.github.juniorsousa53339_svg.employeeapi.application.ports.in;

import com.github.juniorsousa53339_svg.employeeapi.application.command.CreateEmployeeCommand;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;

/** Porta de entrada para o cadastro de colaboradores. */
public interface CreateEmployeeUseCase {

    Employee createEmployee(CreateEmployeeCommand command);
}
