package com.nfdeveloper.coupon_api.services;

import com.nfdeveloper.coupon_api.dto.CupomCreateDTO;
import com.nfdeveloper.coupon_api.dto.CupomResponseDTO;
import com.nfdeveloper.coupon_api.exceptions.customizadas.EntidadeNaoEcontradaException;
import com.nfdeveloper.coupon_api.exceptions.customizadas.RegraNegocioException;
import com.nfdeveloper.coupon_api.mappers.CupomMapper;
import com.nfdeveloper.coupon_api.models.Cupom;
import com.nfdeveloper.coupon_api.models.enums.Status;
import com.nfdeveloper.coupon_api.repositories.CupomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CupomServiceTest {

    @Mock
    private CupomRepository repository;

    @Mock
    private CupomMapper cupomMapper;

    @InjectMocks
    private CupomService cupomService;

    private Cupom cupom;
    private CupomCreateDTO cupomCreateDTO;
    private CupomResponseDTO cupomResponseDTO;
    private UUID cupomId;

    @BeforeEach
    void setUp() {
        cupomId = UUID.randomUUID();
        cupom = new Cupom(
                cupomId,
                "TEST10",
                "Teste de cupom",
                new BigDecimal("10.00"),
                LocalDateTime.now().plusDays(5),
                true,
                Status.ACTIVE,
                false
        );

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
    void criar_DeveSalvarERetornarCupom() {
        when(cupomMapper.toEntidade(any(CupomCreateDTO.class))).thenReturn(cupom);
        when(repository.save(any(Cupom.class))).thenReturn(cupom);
        when(cupomMapper.toResponse(any(Cupom.class))).thenReturn(cupomResponseDTO);

        CupomResponseDTO result = cupomService.criar(cupomCreateDTO);

        assertNotNull(result);
        assertEquals(cupomResponseDTO.getId(), result.getId());
        verify(repository, times(1)).save(any(Cupom.class));
    }

    @Test
    void buscarPorId_DeveRetornarCupomQuandoExistir() {
        when(repository.findById(cupomId)).thenReturn(Optional.of(cupom));
        when(cupomMapper.toResponse(cupom)).thenReturn(cupomResponseDTO);

        CupomResponseDTO result = cupomService.buscarPorId(cupomId);

        assertNotNull(result);
        assertEquals(cupomId, result.getId());
        verify(repository, times(1)).findById(cupomId);
    }

    @Test
    void buscarPorId_DeveLancarExcecaoQuandoNaoExistir() {
        when(repository.findById(cupomId)).thenReturn(Optional.empty());

        assertThrows(EntidadeNaoEcontradaException.class, () -> cupomService.buscarPorId(cupomId));
        verify(repository, times(1)).findById(cupomId);
    }

    @Test
    void deletar_DeveAlterarStatusParaDeleted() {
        when(repository.findById(cupomId)).thenReturn(Optional.of(cupom));
        when(repository.save(any(Cupom.class))).thenReturn(cupom);

        cupomService.deletar(cupomId);

        assertEquals(Status.DELETED, cupom.getStatus());
        verify(repository, times(1)).save(cupom);
    }

    @Test
    void deletar_DeveLancarExcecaoQuandoCupomNaoExistir() {
        when(repository.findById(cupomId)).thenReturn(Optional.empty());

        assertThrows(EntidadeNaoEcontradaException.class, () -> cupomService.deletar(cupomId));
        verify(repository, never()).save(any(Cupom.class));
    }

    @Test
    void deletar_DeveLancarExcecaoQuandoCupomJaEstiverDeletado() {
        cupom.alteraStatus(Status.DELETED);
        when(repository.findById(cupomId)).thenReturn(Optional.of(cupom));

        assertThrows(RegraNegocioException.class, () -> cupomService.deletar(cupomId));
        verify(repository, never()).save(any(Cupom.class));
    }
}
