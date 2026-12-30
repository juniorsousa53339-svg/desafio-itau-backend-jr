package com.github.juniorsousa53339_svg.employeeapi.adapters.out.persistence;

import com.github.juniorsousa53339_svg.employeeapi.application.ports.out.EmployeeRepositoryPort;
import com.github.juniorsousa53339_svg.employeeapi.adapters.out.persistence.mapper.EmployeePersistenceMapper;
import com.github.juniorsousa53339_svg.employeeapi.adapters.out.persistence.repository.SpringDataEmployeeRepository;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Email;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;

import java.util.List;
import java.util.Optional;

/** Adaptador de persistência que implementa a porta de saída por meio do Spring Data JPA. */
public abstract class EmployeePersistenceAdapter implements EmployeeRepositoryPort {

    @Override
    public Employee save(Employee employee) {
        return null;
    }

}
