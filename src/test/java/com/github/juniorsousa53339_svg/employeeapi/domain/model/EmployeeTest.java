package com.github.juniorsousa53339_svg.employeeapi.domain.model;

import com.github.juniorsousa53339_svg.employeeapi.domain.exception.InvalidEmployeeDataException;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class EmployeeTest {

    private final Email email = new Email("ana@empresa.com");

    @Test
    void deveRejeitarColaboradorSemNome() {
        assertThatThrownBy(() -> new Employee(" ", email, "TI"))
                .isInstanceOf(InvalidEmployeeDataException.class);
    }

    @Test
    void deveRemoverEspacosDasPontasDoNomeEDoDepartamento() {
        Employee employee = new Employee("  Ana  ", email, " TI ");

        assertThat(employee.getName()).isEqualTo("Ana");
        assertThat(employee.getDepartment()).isEqualTo("TI");
    }

    @Test
    void naoDeveAlterarNenhumCampoQuandoAtualizacaoForInvalida() {
        Employee employee = new Employee("Ana", email, "TI");

        assertThatThrownBy(() -> employee.updateDetails("Bia", email, ""))
                .isInstanceOf(InvalidEmployeeDataException.class);
        assertThat(employee.getName()).isEqualTo("Ana");
    }
}
