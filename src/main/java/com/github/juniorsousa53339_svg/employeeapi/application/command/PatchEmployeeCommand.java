package com.github.juniorsousa53339_svg.employeeapi.application.command;

/** Dados opcionais usados em uma atualização parcial do colaborador (PATCH). */
public record PatchEmployeeCommand(Long id, String name, String email, String department) {
}
