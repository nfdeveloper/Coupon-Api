package com.nfdeveloper.coupon_api.controllers;

import com.nfdeveloper.coupon_api.dto.CupomCreateDTO;
import com.nfdeveloper.coupon_api.dto.CupomResponseDTO;
import com.nfdeveloper.coupon_api.services.CupomService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/coupon")
@AllArgsConstructor
public class CupomController {

    private final CupomService service;

    @PostMapping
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
    public ResponseEntity<CupomResponseDTO> buscarPorId(@PathVariable UUID id){
        return ResponseEntity.ok().body(service.buscarPorId(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletarCupom(@PathVariable UUID id){
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
