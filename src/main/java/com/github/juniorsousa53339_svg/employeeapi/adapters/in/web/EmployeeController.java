package com.github.juniorsousa53339_svg.employeeapi.adapters.in.web;

import lombok.RequiredArgsConstructor;
import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.request.CreateEmployeeRequest;
import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.request.UpdateEmployeeRequest;
import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.response.EmployeeResponse;
import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.response.ApiErrorResponse;
import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.mapper.EmployeeWebMapper;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.CreateEmployeeUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.ListEmployeesUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.UpdateEmployeeUseCase;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.DeleteEmployeeUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;
import java.util.List;

/** Adaptador REST de colaboradores: traduz HTTP e delega para os casos de uso. */
@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final CreateEmployeeUseCase createEmployeeUseCase;
    private final ListEmployeesUseCase listEmployeesUseCase;
    private final UpdateEmployeeUseCase updateEmployeeUseCase;
    private final DeleteEmployeeUseCase deleteEmployeeUseCase;
    private final EmployeeWebMapper mapper;

    @PostMapping
    @Operation(summary = "Cadastrar colaborador")
    @ApiResponse(responseCode = "201", description = "Colaborador cadastrado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    @ApiResponse(responseCode = "409", description = "E-mail já cadastrado",
            content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody CreateEmployeeRequest request) {
        EmployeeResponse response = mapper.toResponse(
                createEmployeeUseCase.createEmployee(mapper.toCommand(request)));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping
    @Operation(summary = "Listar colaboradores")
    @ApiResponse(responseCode = "200", description = "Lista de colaboradores, vazia se não houver nenhum")
    public List<EmployeeResponse> list() {
        return listEmployeesUseCase.listEmployees().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Substituir os dados de um colaborador")
    @ApiResponse(responseCode = "200", description = "Colaborador atualizado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Colaborador não encontrado",
            content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    @ApiResponse(responseCode = "409", description = "E-mail já cadastrado",
            content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    public EmployeeResponse update(@PathVariable Long id,
                                   @Valid @RequestBody UpdateEmployeeRequest request) {
        return mapper.toResponse(updateEmployeeUseCase.updateEmployee(mapper.toCommand(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remover colaborador")
    @ApiResponse(responseCode = "204", description = "Colaborador removido")
    @ApiResponse(responseCode = "400", description = "Id inválido",
            content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Colaborador não encontrado",
            content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        deleteEmployeeUseCase.deleteEmployee(id);
    }
}
