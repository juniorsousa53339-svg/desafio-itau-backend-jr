package com.github.juniorsousa53339_svg.employeeapi.application.service;

import com.github.juniorsousa53339_svg.employeeapi.application.ports.out.EmployeeRepositoryPort;
import com.github.juniorsousa53339_svg.employeeapi.domain.exception.EmployeeNotFoundException;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class DeleteEmployeeServiceTest {

    private final EmployeeRepositoryPort repository = mock(EmployeeRepositoryPort.class);
    private final DeleteEmployeeService service = new DeleteEmployeeService(repository);

    @Test
    void naoDeveRemoverQuandoColaboradorNaoExistir() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.deleteEmployee(99L))
                .isInstanceOf(EmployeeNotFoundException.class);
        verify(repository, never()).deleteById(any());
    }
}
