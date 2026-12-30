package com.github.juniorsousa53339_svg.employeeapi.adapters.in.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;
import static org.hamcrest.Matchers.endsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Testes de integração do contrato HTTP, da requisição até o H2. */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveCadastrarEListarColaborador() throws Exception {
        cadastrar("Ana", "ana@empresa.com", "TI")
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").isNumber());

        mockMvc.perform(get("/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].email").value("ana@empresa.com"));
    }

    @Test
    void deveRetornar400QuandoCamposObrigatoriosEstiveremEmBranco() throws Exception {
        cadastrar("", "", "")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details.length()").value(3));
    }

    @Test
    void deveRetornar400QuandoEmailForInvalido() throws Exception {
        cadastrar("Ana", "ana-sem-arroba", "TI")
                .andExpect(status().isBadRequest());
    }

    @Test
    void deveRetornar409QuandoEmailJaEstiverCadastrado() throws Exception {
        cadastrar("Ana", "ana@empresa.com", "TI");

        cadastrar("Outra Ana", "ANA@empresa.com", "RH")
                .andExpect(status().isConflict());
    }

    @Test
    void deveRemoverColaboradorERetornar404NaSegundaTentativa() throws Exception {
        String location = localizacaoDeNovoColaborador();

        mockMvc.perform(delete(location)).andExpect(status().isNoContent());
        mockMvc.perform(delete(location))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.path").value(endsWith(location.substring(location.lastIndexOf('/')))));
    }

    @Test
    void deveSubstituirDadosComPut() throws Exception {
        mockMvc.perform(put(localizacaoDeNovoColaborador())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Bia","email":"bia@empresa.com","department":"RH"}"""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Bia"))
                .andExpect(jsonPath("$.department").value("RH"));
    }

    @Test
    void deveRetornar409QuandoPutUsarEmailDeOutroColaborador() throws Exception {
        String location = localizacaoDeNovoColaborador();
        cadastrar("Bia", "bia@empresa.com", "RH");

        mockMvc.perform(put(location)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Ana","email":"bia@empresa.com","department":"TI"}"""))
                .andExpect(status().isConflict());
    }

    @Test
    void deveAtualizarColaboradorMantendoOProprioEmail() throws Exception {
        mockMvc.perform(put(localizacaoDeNovoColaborador())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Ana","email":"ana@empresa.com","department":"RH"}"""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("ana@empresa.com"))
                .andExpect(jsonPath("$.department").value("RH"));
    }

    @Test
    void deveRetornar404QuandoPutUsarIdInexistente() throws Exception {
        mockMvc.perform(put("/employees/999999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Ana","email":"ana@empresa.com","department":"TI"}"""))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Colaborador não encontrado"));
    }

    @Test
    void deveRetornar400QuandoPutTiverCamposEmBranco() throws Exception {
        atualizar(localizacaoDeNovoColaborador(), """
                {"name":"","email":"","department":""}""")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details.length()").value(3));
    }

    @Test
    void deveRetornar400EManterDadosQuandoPutUsarEmailSemDominioCompleto() throws Exception {
        atualizar(localizacaoDeNovoColaborador(), """
                {"name":"Bia","email":"bia@empresa","department":"RH"}""")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("E-mail inválido"));

        mockMvc.perform(get("/employees"))
                .andExpect(jsonPath("$[0].name").value("Ana"))
                .andExpect(jsonPath("$[0].email").value("ana@empresa.com"))
                .andExpect(jsonPath("$[0].department").value("TI"));
    }

    @Test
    void deveRetornar400QuandoPutExcederTamanhoMaximo() throws Exception {
        atualizar(localizacaoDeNovoColaborador(), """
                {"name":"%s","email":"ana@empresa.com","department":"%s"}"""
                .formatted("a".repeat(101), "b".repeat(51)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details.length()").value(2));
    }

    @Test
    void deveRetornar400QuandoPutReceberJsonMalformado() throws Exception {
        atualizar(localizacaoDeNovoColaborador(), "{\"name\":")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Requisição malformada"));
    }

    private ResultActions atualizar(String location, String body) throws Exception {
        return mockMvc.perform(put(location)
                .contentType(MediaType.APPLICATION_JSON)
                .content(body));
    }

    private String localizacaoDeNovoColaborador() throws Exception {
        return cadastrar("Ana", "ana@empresa.com", "TI")
                .andReturn().getResponse().getHeader("Location");
    }

    private ResultActions cadastrar(String name, String email, String department) throws Exception {
        String body = """
                {"name":"%s","email":"%s","department":"%s"}""".formatted(name, email, department);
        return mockMvc.perform(post("/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body));
    }
}
