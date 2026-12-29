package com.github.juniorsousa53339_svg.employeeapi.application.command;

/** Dados usados em uma substituição completa do colaborador (PUT). */
public record UpdateEmployeeCommand(Long id, String name, String email, String department) {
}
