package com.nfdeveloper.coupon_api.dto;

import com.nfdeveloper.coupon_api.models.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
public class CupomResponseDTO {
    private UUID id;
    private String code;
    private String description;
    private BigDecimal discountValue;
    private LocalDateTime expirationDate;
    private Boolean published;
    private Status status;
    private Boolean redeemed;
}
