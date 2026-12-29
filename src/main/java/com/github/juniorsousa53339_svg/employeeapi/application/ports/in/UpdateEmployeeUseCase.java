package com.github.juniorsousa53339_svg.employeeapi.application.ports.in;

import com.github.juniorsousa53339_svg.employeeapi.application.command.UpdateEmployeeCommand;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;

/** Porta de entrada para a atualização completa de um colaborador (PUT). */
public interface UpdateEmployeeUseCase {

    Employee updateEmployee(UpdateEmployeeCommand command);
}
