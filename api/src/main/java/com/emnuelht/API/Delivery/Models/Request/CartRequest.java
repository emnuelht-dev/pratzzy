package com.emnuelht.API.Delivery.Models.Request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class CartRequest {
    @NotBlank(message = "ClientId é obrigatório!")
    private String clientId;

    @NotBlank(message = "MenuId é obrigatório!")
    private String menuId;

    @NotNull(message = "Quantidade é obrigatório!")
    @Min(value = 1, message = "Quantidade deve ser no mínimo 1!")
    private Integer quantity;

    @NotNull(message = "Valor é obrigatório!")
    private BigDecimal priceAtTime;

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getMenuId() {
        return menuId;
    }

    public void setMenuId(String menuId) {
        this.menuId = menuId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPriceAtTime() {
        return priceAtTime;
    }

    public void setPriceAtTime(BigDecimal priceAtTime) {
        this.priceAtTime = priceAtTime;
    }
}
