package com.nfdeveloper.coupon_api.mappers;

import com.nfdeveloper.coupon_api.dto.CupomCreateDTO;
import com.nfdeveloper.coupon_api.dto.CupomResponseDTO;
import com.nfdeveloper.coupon_api.models.Cupom;
import com.nfdeveloper.coupon_api.models.enums.Status;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CupomMapperTest {

    private CupomMapper cupomMapper;

    @BeforeEach
    void setUp() {
        cupomMapper = new CupomMapper();
    }

    @Test
    void toEntidade_DeveConverterDtoParaEntidadeCorretamente() {
        CupomCreateDTO dto = new CupomCreateDTO();
        dto.setCode("TEST10");
        dto.setDescription("Teste de cupom");
        dto.setDiscountValue(new BigDecimal("10.00"));
        dto.setExpirationDate(LocalDateTime.now().plusDays(5));
        dto.setPublished(true);

        Cupom cupom = cupomMapper.toEntidade(dto);

        assertNotNull(cupom);
        assertEquals(dto.getCode(), cupom.getCode());
        assertEquals(dto.getDescription(), cupom.getDescription());
        assertEquals(dto.getDiscountValue(), cupom.getDiscountValue());
        assertEquals(dto.getExpirationDate(), cupom.getExpirationDate());
        assertEquals(dto.getPublished(), cupom.getPublished());
        assertEquals(Status.ACTIVE, cupom.getStatus());
        assertFalse(cupom.getRedeemed());
    }

    @Test
    void toEntidade_DeveDefinirPublishedComoFalseSeNulo() {
        CupomCreateDTO dto = new CupomCreateDTO();
        dto.setCode("TEST10");
        dto.setDescription("Teste de cupom");
        dto.setDiscountValue(new BigDecimal("10.00"));
        dto.setExpirationDate(LocalDateTime.now().plusDays(5));
        dto.setPublished(null);

        Cupom cupom = cupomMapper.toEntidade(dto);

        assertFalse(cupom.getPublished());
    }

    @Test
    void toResponse_DeveConverterEntidadeParaResponseCorretamente() {
        UUID id = UUID.randomUUID();
        Cupom cupom = new Cupom(
                id,
                "TEST10",
                "Teste de cupom",
                new BigDecimal("10.00"),
                LocalDateTime.now().plusDays(5),
                true,
                Status.ACTIVE,
                false
        );

        CupomResponseDTO response = cupomMapper.toResponse(cupom);

        assertNotNull(response);
        assertEquals(cupom.getId(), response.getId());
        assertEquals(cupom.getCode(), response.getCode());
        assertEquals(cupom.getDescription(), response.getDescription());
        assertEquals(cupom.getDiscountValue(), response.getDiscountValue());
        assertEquals(cupom.getExpirationDate(), response.getExpirationDate());
        assertEquals(cupom.getPublished(), response.getPublished());
        assertEquals(cupom.getStatus(), response.getStatus());
        assertEquals(cupom.getRedeemed(), response.getRedeemed());
    }
}
