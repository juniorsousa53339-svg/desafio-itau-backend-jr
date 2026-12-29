package com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.mapper;

import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.request.CreateEmployeeRequest;
import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.request.PatchEmployeeRequest;
import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.request.UpdateEmployeeRequest;
import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.response.EmployeeResponse;
import com.github.juniorsousa53339_svg.employeeapi.application.command.CreateEmployeeCommand;
import com.github.juniorsousa53339_svg.employeeapi.application.command.PatchEmployeeCommand;
import com.github.juniorsousa53339_svg.employeeapi.application.command.UpdateEmployeeCommand;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;

/** Converte contratos HTTP em comandos da aplicação e resultados de domínio em DTOs. */
public interface EmployeeWebMapper {

    CreateEmployeeCommand toCommand(CreateEmployeeRequest request);

    UpdateEmployeeCommand toCommand(Long id, UpdateEmployeeRequest request);

    PatchEmployeeCommand toCommand(Long id, PatchEmployeeRequest request);

    EmployeeResponse toResponse(Employee employee);
}
