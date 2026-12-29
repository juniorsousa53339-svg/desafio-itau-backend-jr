package com.github.juniorsousa53339_svg.employeeapi.application.ports.out;

import com.github.juniorsousa53339_svg.employeeapi.domain.model.Email;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;

import java.util.List;
import java.util.Optional;

/** Porta de saída para operações de persistência, independente da tecnologia utilizada. */
public interface EmployeeRepositoryPort {

    Employee save(Employee employee);

    Optional<Employee> findById(Long id);

    List<Employee> findAll();

    void deleteById(Long id);

    boolean existsByEmail(Email email);

    boolean existsByEmailAndIdNot(Email email, Long employeeId);
}
