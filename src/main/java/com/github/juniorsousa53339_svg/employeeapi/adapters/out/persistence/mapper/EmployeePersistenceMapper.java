package com.github.juniorsousa53339_svg.employeeapi.adapters.out.persistence.mapper;

import com.github.juniorsousa53339_svg.employeeapi.adapters.out.persistence.entity.EmployeeJpaEntity;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Email;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;
import org.springframework.stereotype.Component;

/**
 * Converte objetos do domínio em entidades JPA e vice-versa.
 */
@Component
public class EmployeePersistenceMapper {

    public EmployeeJpaEntity toJpaEntity(Employee employee) {
        EmployeeJpaEntity entity = new EmployeeJpaEntity();

        entity.setId(employee.getId());
        entity.setName(employee.getName());
        entity.setEmail(employee.getEmail().value());
        entity.setDepartment(employee.getDepartment());

        return entity;
    }

    public Employee toDomain(EmployeeJpaEntity entity) {

        return new Employee(
                entity.getId(),
                entity.getName(),
                new Email(entity.getEmail()),
                entity.getDepartment()
        );
    }
}
