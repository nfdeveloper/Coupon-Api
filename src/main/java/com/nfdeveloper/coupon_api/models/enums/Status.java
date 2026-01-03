package com.nfdeveloper.coupon_api.models.enums;

public enum Status {

    ACTIVE("Ativo"),
    INACTIVE("Inativo"),
    DELETED("Deletado");

    private String valor;

    private Status(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
