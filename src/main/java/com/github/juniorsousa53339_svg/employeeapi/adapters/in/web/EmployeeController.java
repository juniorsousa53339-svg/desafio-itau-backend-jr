package com.github.juniorsousa53339_svg.employeeapi.adapters.in.web;

import lombok.RequiredArgsConstructor;
import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.request.CreateEmployeeRequest;
import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.response.EmployeeResponse;
import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.mapper.EmployeeWebMapper;
import com.github.juniorsousa53339_svg.employeeapi.application.ports.in.CreateEmployeeUseCase;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;

/** Adaptador REST de colaboradores: traduz HTTP e delega para os casos de uso. */
@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final CreateEmployeeUseCase createEmployeeUseCase;
    private final EmployeeWebMapper mapper;

    @PostMapping
    public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody CreateEmployeeRequest request) {
        EmployeeResponse response = mapper.toResponse(
                createEmployeeUseCase.createEmployee(mapper.toCommand(request)));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }
}
