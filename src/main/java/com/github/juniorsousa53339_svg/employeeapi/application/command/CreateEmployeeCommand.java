package com.github.juniorsousa53339_svg.employeeapi.application.command;

/** Dados mínimos necessários para solicitar o cadastro de um colaborador. */
public record CreateEmployeeCommand(String name, String email, String department) {
}
