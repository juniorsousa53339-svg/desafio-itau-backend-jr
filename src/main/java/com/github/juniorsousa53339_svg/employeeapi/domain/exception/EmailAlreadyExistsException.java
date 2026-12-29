package com.github.juniorsousa53339_svg.employeeapi.domain.exception;

/** Exceção de domínio lançada quando um e-mail já está associado a outro colaborador. */
public class EmailAlreadyExistsException extends RuntimeException {

    public EmailAlreadyExistsException(String message) {
        super(message);
    }
}
