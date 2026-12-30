package com.github.juniorsousa53339_svg.employeeapi.adapters.out.persistence;

import com.github.juniorsousa53339_svg.employeeapi.adapters.out.persistence.mapper.EmployeePersistenceMapper;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Email;
import com.github.juniorsousa53339_svg.employeeapi.domain.model.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Testes de integração do adaptador de persistência. */
@DataJpaTest
@ActiveProfiles("test")
@Import({EmployeePersistenceAdapter.class, EmployeePersistenceMapper.class})
class EmployeePersistenceAdapterTest {

    @Autowired
    private EmployeePersistenceAdapter adapter;

    @Test
    void deveSalvarEBuscarColaboradorPorId() {
        Employee salvo = adapter.save(
                new Employee("Ana", new Email("ana@empresa.com"), "TI"));

        assertThat(salvo.getId()).isNotNull();
        assertThat(adapter.findById(salvo.getId()))
                .hasValueSatisfying(encontrado -> {
                    assertThat(encontrado.getName()).isEqualTo("Ana");
                    assertThat(encontrado.getEmail()).isEqualTo(new Email("ana@empresa.com"));
                });
    }

    @Test
    void deveRemoverColaborador() {
        Employee salvo = adapter.save(
                new Employee("Ana", new Email("ana@empresa.com"), "TI"));

        adapter.deleteById(salvo.getId());

        assertThat(adapter.findById(salvo.getId())).isEmpty();
    }

    @Test
    void deveIdentificarEmailJaCadastradoIgnorandoMaiusculas() {
        adapter.save(new Employee("Ana", new Email("ana@empresa.com"), "TI"));

        assertThat(adapter.existsByEmail(new Email("ANA@EMPRESA.COM"))).isTrue();
    }

    @Test
    void deveRejeitarEmailDuplicadoNoBanco() {
        adapter.save(new Employee("Ana", new Email("ana@empresa.com"), "TI"));

        assertThatThrownBy(() -> adapter.save(
                new Employee("Outra Ana", new Email("ana@empresa.com"), "RH")))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
