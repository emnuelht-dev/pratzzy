package com.emnuelht.API.Delivery.Models.DTOs;

public class StoreMenuDTO {
    private String id;
    private String name;
    private String description;
    private float amount;
    private String category;
    private String urlOrder;
    private String createdAt;
    private String updatedAt;

    public StoreMenuDTO(String name, String description, float amount, String category, String urlOrder, String createdAt, String updatedAt) {
        this.name = name;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.urlOrder = urlOrder;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public StoreMenuDTO(String id, String name, String description, float amount, String category, String urlOrder, String createdAt, String updatedAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.urlOrder = urlOrder;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getUrlOrder() {
        return urlOrder;
    }

    public void setUrlOrder(String urlOrder) {
        this.urlOrder = urlOrder;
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
