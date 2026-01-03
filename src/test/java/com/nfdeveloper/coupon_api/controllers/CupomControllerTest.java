package com.nfdeveloper.coupon_api.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.nfdeveloper.coupon_api.dto.CupomCreateDTO;
import com.nfdeveloper.coupon_api.dto.CupomResponseDTO;
import com.nfdeveloper.coupon_api.models.enums.Status;
import com.nfdeveloper.coupon_api.services.CupomService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class CupomControllerTest {

    private MockMvc mockMvc;

    @Mock
    private CupomService service;

    @InjectMocks
    private CupomController controller;

    private ObjectMapper objectMapper;
    private CupomCreateDTO cupomCreateDTO;
    private CupomResponseDTO cupomResponseDTO;
    private UUID cupomId;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule()); // Registra o módulo para lidar com LocalDateTime
        
        cupomId = UUID.randomUUID();

        cupomCreateDTO = new CupomCreateDTO();
        cupomCreateDTO.setCode("TEST10");
        cupomCreateDTO.setDescription("Teste de cupom");
        cupomCreateDTO.setDiscountValue(new BigDecimal("10.00"));
        cupomCreateDTO.setExpirationDate(LocalDateTime.now().plusDays(5));
        cupomCreateDTO.setPublished(true);

        cupomResponseDTO = new CupomResponseDTO(
                cupomId,
                "TEST10",
                "Teste de cupom",
                new BigDecimal("10.00"),
                LocalDateTime.now().plusDays(5),
                true,
                Status.ACTIVE,
                false
        );
    }

    @Test
    void criar_DeveRetornarCreatedEBody() throws Exception {
        when(service.criar(any(CupomCreateDTO.class))).thenReturn(cupomResponseDTO);

        mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cupomCreateDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(cupomId.toString()))
                .andExpect(jsonPath("$.code").value("TEST10"));
    }

    @Test
    void buscarPorId_DeveRetornarOkEBody() throws Exception {
        when(service.buscarPorId(cupomId)).thenReturn(cupomResponseDTO);

        mockMvc.perform(get("/coupon/{id}", cupomId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(cupomId.toString()))
                .andExpect(jsonPath("$.code").value("TEST10"));
    }

    @Test
    void deletarCupom_DeveRetornarNoContent() throws Exception {
        doNothing().when(service).deletar(cupomId);

        mockMvc.perform(delete("/coupon/{id}", cupomId))
                .andExpect(status().isNoContent());
    }
}
