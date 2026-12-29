package com.github.juniorsousa53339_svg.employeeapi.domain.model;

import com.github.juniorsousa53339_svg.employeeapi.domain.exception.InvalidEmployeeDataException;

/**
 * Entidade rica de domínio que representa um colaborador.
 * Contém os dados e os comportamentos que fazem parte do modelo de negócio.
 * Esta classe não depende de frameworks de persistência ou de transporte HTTP.
 */
public class Employee {

    private static final int MAX_NAME_LENGTH = 100;
    private static final int MAX_DEPARTMENT_LENGTH = 50;

    private final Long id;
    private String name;
    private Email email;
    private String department;

    /** Cria um colaborador ainda não persistido. */
    public Employee(String name, Email email, String department) {
        this(null, name, email, department);
    }

    /** Reconstrói um colaborador que já possui identidade persistida. */
    public Employee(Long id, String name, Email email, String department) {
        validateName(name);
        validateEmail(email);
        validateDepartment(department);

        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Email getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public void updateName(String name) {
        validateName(name);
        this.name = name;
    }

    public void updateEmail(Email email) {
        validateEmail(email);
        this.email = email;
    }

    public void updateDepartment(String department) {
        validateDepartment(department);
        this.department = department;
    }

    public void updateDetails(String name, Email email, String department) {
        validateName(name);
        validateEmail(email);
        validateDepartment(department);

        this.name = name;
        this.email = email;
        this.department = department;
    }

    private static void validateName(String name) {
        if (name == null || name.isBlank() || name.length() > MAX_NAME_LENGTH) {
            throw new InvalidEmployeeDataException(
                    "Nome deve ser informado e ter no máximo " + MAX_NAME_LENGTH + " caracteres");
        }
    }

    private static void validateEmail(Email email) {
        if (email == null) {
            throw new InvalidEmployeeDataException("E-mail deve ser informado");
        }
    }

    private static void validateDepartment(String department) {
        if (department == null || department.isBlank()
                || department.length() > MAX_DEPARTMENT_LENGTH) {
            throw new InvalidEmployeeDataException(
                    "Departamento deve ser informado e ter no máximo "
                            + MAX_DEPARTMENT_LENGTH + " caracteres");
        }
    }
}
