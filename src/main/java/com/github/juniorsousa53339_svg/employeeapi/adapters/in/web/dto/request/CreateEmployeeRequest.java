package com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/** Contrato HTTP para criação de colaboradores. */
public record CreateEmployeeRequest(
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotBlank String department
) {
}
