package com.emnuelht.API.Delivery.Models.Request;

import jakarta.validation.constraints.NotBlank;

public class StoreRequest {
    @NotBlank(message = "Nome da loja é obrigatório!")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
