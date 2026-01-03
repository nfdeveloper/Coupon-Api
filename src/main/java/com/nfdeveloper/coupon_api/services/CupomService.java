package com.nfdeveloper.coupon_api.services;

import com.nfdeveloper.coupon_api.dto.CupomCreateDTO;
import com.nfdeveloper.coupon_api.dto.CupomResponseDTO;
import com.nfdeveloper.coupon_api.exceptions.customizadas.EntidadeNaoEcontradaException;
import com.nfdeveloper.coupon_api.mappers.CupomMapper;
import com.nfdeveloper.coupon_api.models.Cupom;
import com.nfdeveloper.coupon_api.models.enums.Status;
import com.nfdeveloper.coupon_api.repositories.CupomRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@AllArgsConstructor
@Service
public class CupomService {

    private final CupomRepository repository;
    private final CupomMapper cupomMapper;

    private Cupom buscarCupomPorId(UUID id){
        return repository.findById(id).orElseThrow(
                () -> new EntidadeNaoEcontradaException("Cupom não encontrado.")
        );
    }

    @Transactional
    public CupomResponseDTO criar(CupomCreateDTO dto){
        Cupom cupom = cupomMapper.toEntidade(dto);
        return cupomMapper.toResponse(repository.save(cupom));
    }

    public CupomResponseDTO buscarPorId(UUID id){
        Cupom cupom = buscarCupomPorId(id);
        return cupomMapper.toResponse(cupom);
    }

    @Transactional
    public void deletar(UUID id) {
        Cupom cupom = buscarCupomPorId(id);
        cupom.verificaStatusParaDelecao();
        cupom.alteraStatus(Status.DELETED);
        repository.save(cupom);
    }
}
