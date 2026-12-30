package com.github.juniorsousa53339_svg.employeeapi.domain.model;

import com.github.juniorsousa53339_svg.employeeapi.domain.exception.InvalidEmployeeDataException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class EmailTest {

    @Test
    void deveConverterEmailParaMinusculas() {
        Email email = new Email("Ana@Banco.com.br");

        assertThat(email.value()).isEqualTo("ana@banco.com.br");
    }

    @Test
    void deveRejeitarEmailSemArroba() {
        assertThatThrownBy(() -> new Email("ana.banco.com.br"))
                .isInstanceOf(InvalidEmployeeDataException.class);
    }

    @Test
    void deveRejeitarEmailComMaisDe150Caracteres() {
        String emailLongo = "a".repeat(150) + "@banco.com";

        assertThatThrownBy(() -> new Email(emailLongo))
                .isInstanceOf(InvalidEmployeeDataException.class);
    }
}
