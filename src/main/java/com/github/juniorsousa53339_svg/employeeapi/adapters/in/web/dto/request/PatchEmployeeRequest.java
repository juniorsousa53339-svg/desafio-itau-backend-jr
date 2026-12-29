package com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.request;

import jakarta.validation.constraints.Email;

/** Contrato HTTP para atualização parcial de colaboradores (PATCH). */
public record PatchEmployeeRequest(
        String name,
        @Email String email,
        String department
) {
}
