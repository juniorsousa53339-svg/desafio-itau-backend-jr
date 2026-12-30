package com.github.juniorsousa53339_svg.employeeapi.infrastructure;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Verifica a documentação OpenAPI exigida pelo desafio (CA-08). */
@SpringBootTest(properties = "springdoc.api-docs.enabled=true")
@AutoConfigureMockMvc
@ActiveProfiles("test")
class EmployeeApiInfrastructureTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveDocumentarOsEndpointsObrigatorios() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/employees'].get").exists())
                .andExpect(jsonPath("$.paths['/employees'].post").exists())
                .andExpect(jsonPath("$.paths['/employees/{id}'].delete").exists())
                .andExpect(jsonPath("$.paths['/employees'].post.responses['201']").exists())
                .andExpect(jsonPath("$.paths['/employees'].post.responses['409']").exists())
                .andExpect(jsonPath("$.paths['/employees/{id}'].delete.responses['404']").exists());
    }
}
