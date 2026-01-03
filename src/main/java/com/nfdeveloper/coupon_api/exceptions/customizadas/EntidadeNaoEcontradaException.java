package com.nfdeveloper.coupon_api.exceptions.customizadas;

public class EntidadeNaoEcontradaException extends RuntimeException{

    public EntidadeNaoEcontradaException(String message){
        super(message);
    }
}
