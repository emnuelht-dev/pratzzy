package com.emnuelht.API.Delivery.Models.Request;

public class MercadoPagoCallbackRequest {
    private String code;

    public MercadoPagoCallbackRequest(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
