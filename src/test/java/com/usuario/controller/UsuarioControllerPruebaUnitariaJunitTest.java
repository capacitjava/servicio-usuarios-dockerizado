package com.usuario.controller;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.usuario.modelo.Usuario; // O importar PersonaDTO si corresponde
import com.usuario.service.UsuarioService;

@WebMvcTest(UsuarioController.class)
public class UsuarioControllerPruebaUnitariaJunitTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UsuarioService service;

    @Test
    @DisplayName("Debe listar personas")
    void listarPersonas() throws Exception {
        // Construimos el objeto mock con los datos esperados en las aserciones del JSON
        Usuario dto = Usuario.builder()
                .id(1)
                .username("admin")
                .password("123")
                .role("ROLE_ADMIN")
                .build();

        when(service.listaUsuario()).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/v1/usuarios/listar"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].username").value("admin"))
                .andExpect(jsonPath("$[0].password").value("123"))
                .andExpect(jsonPath("$[0].role").value("ROLE_ADMIN"));
    }
}