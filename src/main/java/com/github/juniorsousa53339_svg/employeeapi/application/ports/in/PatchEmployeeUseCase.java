package com.github.juniorsousa53339_svg.employeeapi.application.ports.in;

import com.github.juniorsousa53339_svg.employeeapi.application.command.PatchEmployeeCommand;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;

/** Porta de entrada para a atualização parcial de um colaborador (PATCH). */
public interface PatchEmployeeUseCase {

    Employee patchEmployee(PatchEmployeeCommand command);
}
