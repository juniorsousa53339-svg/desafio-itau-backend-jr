package com.github.juniorsousa53339_svg.employeeapi.domain.exception;

/** Exceção de domínio lançada quando os invariantes de Employee são violados. */
public class InvalidEmployeeDataException extends RuntimeException {

    public InvalidEmployeeDataException(String message) {
        super(message);
    }
}
