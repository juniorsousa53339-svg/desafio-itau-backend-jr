package com.github.juniorsousa53339_svg.employeeapi.domain.exception;

/** Exceção de domínio lançada quando um colaborador não pode ser encontrado. */
public class EmployeeNotFoundException extends RuntimeException {

    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
