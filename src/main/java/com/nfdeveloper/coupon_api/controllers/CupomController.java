package com.nfdeveloper.coupon_api.controllers;

import com.nfdeveloper.coupon_api.dto.CupomCreateDTO;
import com.nfdeveloper.coupon_api.dto.CupomResponseDTO;
import com.nfdeveloper.coupon_api.services.CupomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/coupon")
@AllArgsConstructor
@Tag(name = "Cupom", description = "Endpoints para gerenciamento de cupons")
public class CupomController {

    private final CupomService service;

    @PostMapping
    @Operation(summary = "Criar Cupom", description = "Cria um novo cupom de desconto")
    public ResponseEntity<CupomResponseDTO> criar(@RequestBody CupomCreateDTO dto){
        CupomResponseDTO resp = service.criar(dto);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(resp.getId())
                .toUri();
        return ResponseEntity.created(location).body(resp);
    }

    @GetMapping("{id}")
    @Operation(summary = "Buscar Cupom por ID", description = "Retorna os detalhes de um cupom específico")
    public ResponseEntity<CupomResponseDTO> buscarPorId(@PathVariable UUID id){
        return ResponseEntity.ok().body(service.buscarPorId(id));
    }

    @DeleteMapping("{id}")
    @Operation(summary = "Deletar Cupom", description = "Remove um cupom do sistema (soft delete)")
    public ResponseEntity<Void> deletarCupom(@PathVariable UUID id){
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
