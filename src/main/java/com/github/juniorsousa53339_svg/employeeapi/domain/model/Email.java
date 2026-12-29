package com.github.juniorsousa53339_svg.employeeapi.domain.model;

import com.github.juniorsousa53339_svg.employeeapi.domain.exception.InvalidEmployeeDataException;

import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Value Object responsável por representar o endereço de e-mail do colaborador.
 */
public record Email(String value) {

    private static final Pattern BASIC_EMAIL_PATTERN =
            Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

    private static final String ALLOWED_DOMAIN = "itau.com.br";

    private static final int MAX_EMAIL_LENGTH = 150;

    public Email {
        if (value == null
                || value.isBlank()
                || !value.equals(value.toLowerCase(Locale.ROOT))
                || !BASIC_EMAIL_PATTERN.matcher(value).matches()
                || !hasAllowedDomain(value)
                || !hasAllowedLength(value)){

            throw new InvalidEmployeeDataException("E-mail inválido");
        }
    }

    private static boolean hasAllowedDomain(String email) {
        int atIndex = email.lastIndexOf('@');

        if (atIndex <= 0) {
            return false;
        }

        String domain = email.substring(atIndex + 1);
        return domain.equals(ALLOWED_DOMAIN);
    }

    private static boolean hasAllowedLength(String email) {
        return email != null && email.length() <= MAX_EMAIL_LENGTH;
    }
}
