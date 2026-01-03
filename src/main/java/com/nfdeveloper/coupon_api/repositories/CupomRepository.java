package com.nfdeveloper.coupon_api.repositories;

import com.nfdeveloper.coupon_api.models.Cupom;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CupomRepository extends JpaRepository<Cupom, UUID> {
}
