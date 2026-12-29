package com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.response;

/** Representação pública de um colaborador no contrato da API. */
public record EmployeeResponse(
        Long id,
        String name,
        String email,
        String department
) {
}
