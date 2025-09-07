package com.emnuelht.API.Delivery.Models.Request;

import jakarta.validation.constraints.NotBlank;

public class ShopMenuDetailsRequest {
    @NotBlank(message = "Id é obrigatório!")
    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
