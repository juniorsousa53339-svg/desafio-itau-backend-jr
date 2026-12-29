package com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/** Contrato HTTP para substituição completa de colaboradores (PUT). */
public record UpdateEmployeeRequest(
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotBlank String department
) {
}
