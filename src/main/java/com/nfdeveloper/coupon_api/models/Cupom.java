package com.nfdeveloper.coupon_api.models;

import com.nfdeveloper.coupon_api.exceptions.customizadas.RegraNegocioException;
import com.nfdeveloper.coupon_api.models.enums.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Entity
@NoArgsConstructor
@Table(name = "cupom")
public class Cupom {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "code", length = 6, unique = true)
    private String code;

    @Column(name = "description", length = 300)
    private String description;

    @Column(name = "discount_value", scale = 2, precision = 16)
    private BigDecimal discountValue;

    @Column(name = "expiration_date")
    private LocalDateTime expirationDate;

    @Column(name = "published")
    private Boolean published;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "status")
    private Status status;

    @Column(name = "redeemed")
    private Boolean redeemed;

    public Cupom(UUID id, String code, String description, BigDecimal discountValue, LocalDateTime expirationDate,
                 Boolean published, Status status, Boolean redeemed) {
        this.id = id;
        this.validaCodigo(code);
        this.description = description;
        this.validaValorDesconto(discountValue);
        this.validaDataExpiracao(expirationDate);
        this.published = published;
        this.status = status;
        this.redeemed = redeemed;
    }
    
    public void validaCodigo(String code){
        if(code.matches(".*[^a-zA-Z0-9].*")){
            this.code = code.trim().replaceAll("[^a-zA-Z0-9]", "");
        }
        else {
            this.code = code;
        }
    }

    public void validaValorDesconto(BigDecimal discountValue){
        if(discountValue.compareTo(BigDecimal.valueOf(0.5)) < 0){
            throw new RegraNegocioException("Valor do desconto precisa ser de no mínimo 0.5");
        }
        else {
            this.discountValue = discountValue;
        }
    }

    public void validaDataExpiracao(LocalDateTime expirationDate){
        LocalDateTime dataAtual = LocalDateTime.now();
        if(dataAtual.isAfter(expirationDate)){
            throw new RegraNegocioException("Data expiração não pode ser anterior a data atual");
        }
        else {
            this.expirationDate = expirationDate;
        }
    }

    public void alteraStatus(Status status){
        this.status = status;
    }

    public void verificaStatusParaDelecao(){
        if(this.status.equals(Status.DELETED)){
            throw new RegraNegocioException("Cupom já está deletado");
        }
    }
}
