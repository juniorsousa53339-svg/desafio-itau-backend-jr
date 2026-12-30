package com.github.juniorsousa53339_svg.employeeapi.adapters.out.persistence;

import com.github.juniorsousa53339_svg.employeeapi.application.ports.out.EmployeeRepositoryPort;
import com.github.juniorsousa53339_svg.employeeapi.adapters.out.persistence.mapper.EmployeePersistenceMapper;
import com.github.juniorsousa53339_svg.employeeapi.adapters.out.persistence.repository.SpringDataEmployeeRepository;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Email;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/** Adaptador de persistência que implementa a porta de saída por meio do Spring Data JPA. */
@Component
public class EmployeePersistenceAdapter implements EmployeeRepositoryPort {

    private final SpringDataEmployeeRepository repository;
    private final EmployeePersistenceMapper mapper;

    public EmployeePersistenceAdapter(SpringDataEmployeeRepository repository,
                                      EmployeePersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Employee save(Employee employee) {
        return mapper.toDomain(repository.save(mapper.toJpaEntity(employee)));
    }

    @Override
    public List<Employee> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public boolean existsByEmail(Email email) {
        return repository.existsByEmail(email.value());
    }

    @Override
    public boolean existsByEmailAndIdNot(Email email, Long employeeId) {
        return repository.existsByEmailAndIdNot(email.value(), employeeId);
    }

}
