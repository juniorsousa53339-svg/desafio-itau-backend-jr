package com.github.juniorsousa53339_svg.employeeapi.application.service;

import com.github.juniorsousa53339_svg.employeeapi.application.command.CreateEmployeeCommand;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.out.EmployeeRepositoryPort;
import com.github.juniorsousa53339_svg.employeeapi.domain.exception.EmailAlreadyExistsException;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Email;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CreateEmployeeServiceTest {

    private final EmployeeRepositoryPort repository = mock(EmployeeRepositoryPort.class);
    private final CreateEmployeeService service = new CreateEmployeeService(repository);

    @Test
    void deveCadastrarColaboradorQuandoDadosForemValidos() {
        when(repository.save(any())).thenAnswer(invocation -> {
            Employee novo = invocation.getArgument(0);
            return new Employee(1L, novo.getName(), novo.getEmail(), novo.getDepartment());
        });

        Employee salvo = service.createEmployee(
                new CreateEmployeeCommand("Ana", "ANA@empresa.com", "TI"));

        assertThat(salvo.getId()).isEqualTo(1L);
        assertThat(salvo.getName()).isEqualTo("Ana");
        assertThat(salvo.getEmail()).isEqualTo(new Email("ana@empresa.com"));
        assertThat(salvo.getDepartment()).isEqualTo("TI");
    }

    @Test
    void naoDeveSalvarQuandoEmailJaExistir() {
        when(repository.existsByEmail(new Email("ana@empresa.com"))).thenReturn(true);

        assertThatThrownBy(() -> service.createEmployee(
                new CreateEmployeeCommand("Ana", "ana@empresa.com", "TI")))
                .isInstanceOf(EmailAlreadyExistsException.class);
        verify(repository, never()).save(any());
    }
}
