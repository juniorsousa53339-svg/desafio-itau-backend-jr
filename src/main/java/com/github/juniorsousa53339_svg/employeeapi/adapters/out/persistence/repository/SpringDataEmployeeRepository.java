package com.github.juniorsousa53339_svg.employeeapi.adapters.out.persistence.repository;

import com.github.juniorsousa53339_svg.employeeapi.adapters.out.persistence.entity.EmployeeJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/** Repositório Spring Data limitado à entidade de persistência. */
public interface SpringDataEmployeeRepository extends JpaRepository<EmployeeJpaEntity, Long> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
}
