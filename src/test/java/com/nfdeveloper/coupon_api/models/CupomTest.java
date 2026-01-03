package com.nfdeveloper.coupon_api.models;

import com.nfdeveloper.coupon_api.exceptions.customizadas.RegraNegocioException;
import com.nfdeveloper.coupon_api.models.enums.Status;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CupomTest {

    @Test
    void deveCriarCupomValido() {
        UUID id = UUID.randomUUID();
        String code = "CODE123";
        String description = "Desconto valido";
        BigDecimal discountValue = new BigDecimal("10.0");
        LocalDateTime expirationDate = LocalDateTime.now().plusDays(1);
        Boolean published = true;
        Status status = Status.ACTIVE;
        Boolean redeemed = false;

        Cupom cupom = new Cupom(id, code, description, discountValue, expirationDate, published, status, redeemed);

        assertNotNull(cupom);
        assertEquals(code, cupom.getCode());
        assertEquals(description, cupom.getDescription());
        assertEquals(discountValue, cupom.getDiscountValue());
        assertEquals(expirationDate, cupom.getExpirationDate());
        assertEquals(published, cupom.getPublished());
        assertEquals(status, cupom.getStatus());
        assertEquals(redeemed, cupom.getRedeemed());
    }

    @Test
    void deveSanitizarCodigoComCaracteresEspeciais() {
        String code = "CODE@#123";
        String expectedCode = "CODE123";
        
        Cupom cupom = new Cupom(null, code, "Desc", new BigDecimal("10.0"), LocalDateTime.now().plusDays(1), true, Status.ACTIVE, false);

        assertEquals(expectedCode, cupom.getCode());
    }

    @Test
    void deveLancarExcecaoQuandoValorDescontoMenorQueMinimo() {
        BigDecimal invalidDiscount = new BigDecimal("0.4");
        
        assertThrows(RegraNegocioException.class, () -> {
            new Cupom(null, "CODE", "Desc", invalidDiscount, LocalDateTime.now().plusDays(1), true, Status.ACTIVE, false);
        });
    }

    @Test
    void deveLancarExcecaoQuandoDataExpiracaoAnteriorADataAtual() {
        LocalDateTime pastDate = LocalDateTime.now().minusDays(1);
        
        assertThrows(RegraNegocioException.class, () -> {
            new Cupom(null, "CODE", "Desc", new BigDecimal("10.0"), pastDate, true, Status.ACTIVE, false);
        });
    }

    @Test
    void deveAlterarStatusCorretamente() {
        Cupom cupom = new Cupom(null, "CODE", "Desc", new BigDecimal("10.0"), LocalDateTime.now().plusDays(1), true, Status.ACTIVE, false);
        
        cupom.alteraStatus(Status.DELETED);
        
        assertEquals(Status.DELETED, cupom.getStatus());
    }

    @Test
    void verificaStatusParaDelecao_DeveLancarExcecaoSeJaEstiverDeletado() {
        Cupom cupom = new Cupom(null, "CODE", "Desc", new BigDecimal("10.0"), LocalDateTime.now().plusDays(1), true, Status.DELETED, false);

        assertThrows(RegraNegocioException.class, cupom::verificaStatusParaDelecao);
    }

    @Test
    void verificaStatusParaDelecao_NaoDeveLancarExcecaoSeAtivo() {
        Cupom cupom = new Cupom(null, "CODE", "Desc", new BigDecimal("10.0"), LocalDateTime.now().plusDays(1), true, Status.ACTIVE, false);

        assertDoesNotThrow(cupom::verificaStatusParaDelecao);
    }
}
