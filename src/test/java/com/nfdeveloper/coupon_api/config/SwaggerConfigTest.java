package com.nfdeveloper.coupon_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class SwaggerConfigTest {

    @Autowired
    private ApplicationContext context;

    @Autowired
    private OpenAPI openAPI;

    @Test
    void deveCarregarBeanOpenAPI() {
        assertNotNull(openAPI, "O bean OpenAPI deve ser carregado no contexto");
        
        Info info = openAPI.getInfo();
        assertNotNull(info, "As informações da API não devem ser nulas");
        assertEquals("Coupon API", info.getTitle());
        assertEquals("1.0.0", info.getVersion());
        assertEquals("API para gerenciamento de cupons de desconto", info.getDescription());
    }

    @Test
    void deveExistirBeanSwaggerConfig() {
        SwaggerConfig swaggerConfig = context.getBean(SwaggerConfig.class);
        assertNotNull(swaggerConfig, "A classe de configuração SwaggerConfig deve estar presente no contexto");
    }
}
