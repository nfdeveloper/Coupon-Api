package com.nfdeveloper.coupon_api.repositories;

import com.nfdeveloper.coupon_api.models.Cupom;
import com.nfdeveloper.coupon_api.models.enums.Status;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class CupomRepositoryTest {

    @Autowired
    private CupomRepository repository;

    @Test
    void deveSalvarEBuscarCupom() {
        Cupom cupom = new Cupom(
                null,
                "TEST20",
                "Teste Repository",
                new BigDecimal("20.00"),
                LocalDateTime.now().plusDays(10),
                true,
                Status.ACTIVE,
                false
        );

        Cupom salvo = repository.save(cupom);

        assertNotNull(salvo.getId());
        Optional<Cupom> encontrado = repository.findById(salvo.getId());
        assertTrue(encontrado.isPresent());
        assertEquals("TEST20", encontrado.get().getCode());
    }
}
