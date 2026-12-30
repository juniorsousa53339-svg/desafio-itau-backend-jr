package com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.mapper;

import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.request.CreateEmployeeRequest;
import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.request.UpdateEmployeeRequest;
import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.response.EmployeeResponse;
import com.github.juniorsousa53339_svg.employeeapi.application.command.CreateEmployeeCommand;
import com.github.juniorsousa53339_svg.employeeapi.application.command.UpdateEmployeeCommand;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;
import org.springframework.stereotype.Component;

/** Converte contratos HTTP em comandos da aplicação e resultados de domínio em DTOs. */
@Component
public class EmployeeWebMapper {

    public CreateEmployeeCommand toCommand(CreateEmployeeRequest request) {
        return new CreateEmployeeCommand(request.name(), request.email(), request.department());
    }

    public UpdateEmployeeCommand toCommand(Long id, UpdateEmployeeRequest request) {
        return new UpdateEmployeeCommand(id, request.name(), request.email(), request.department());
    }

    public EmployeeResponse toResponse(Employee employee) {
        return new EmployeeResponse(employee.getId(), employee.getName(),
                employee.getEmail().value(), employee.getDepartment());
    }
}
