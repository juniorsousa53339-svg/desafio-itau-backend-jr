package com.github.juniorsousa53339_svg.employeeapi.application.ports.in;

/** Porta de entrada para remoção de colaboradores. */
public interface DeleteEmployeeUseCase {

    void deleteEmployee(Long id);
}
