package com.nfdeveloper.coupon_api.mappers;

import com.nfdeveloper.coupon_api.dto.CupomCreateDTO;
import com.nfdeveloper.coupon_api.dto.CupomResponseDTO;
import com.nfdeveloper.coupon_api.models.Cupom;
import com.nfdeveloper.coupon_api.models.enums.Status;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class CupomMapper {

    public Cupom toEntidade(CupomCreateDTO dto){
        return new Cupom(
                null,
                dto.getCode(),
                dto.getDescription(),
                dto.getDiscountValue(),
                dto.getExpirationDate(),
                Objects.nonNull(dto.getPublished()) ? dto.getPublished() : false,
                Status.ACTIVE,
                false
                );
    }

    public CupomResponseDTO toResponse(Cupom cupom){
        return new CupomResponseDTO(
                cupom.getId(),
                cupom.getCode(),
                cupom.getDescription(),
                cupom.getDiscountValue(),
                cupom.getExpirationDate(),
                cupom.getPublished(),
                cupom.getStatus(),
                cupom.getRedeemed()
        );
    }
}
