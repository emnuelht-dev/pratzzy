package com.emnuelht.API.Delivery.Models.DTOs;

import java.math.BigDecimal;

public class CartDTO {
    private String id;
    private String clientId;
    private String menuId;
    private Integer quantity;
    private BigDecimal priceAtTime;
    private Boolean paid;
    private Boolean deleted;
    private String createdAt;
    private String updatedAt;

    public CartDTO(String id, String clientId, String menuId, Integer quantity, BigDecimal priceAtTime, Boolean paid, Boolean deleted, String createdAt, String updatedAt) {
        this.id = id;
        this.clientId = clientId;
        this.menuId = menuId;
        this.quantity = quantity;
        this.priceAtTime = priceAtTime;
        this.paid = paid;
        this.deleted = deleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public Boolean getPaid() {
        return paid;
    }

    public void setPaid(Boolean paid) {
        this.paid = paid;
    }

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }
}
