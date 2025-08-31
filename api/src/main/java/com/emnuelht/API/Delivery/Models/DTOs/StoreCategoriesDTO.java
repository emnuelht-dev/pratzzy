package com.emnuelht.API.Delivery.Models.DTOs;

import java.time.LocalDateTime;

public class StoreCategoriesDTO {
    private String categories;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public StoreCategoriesDTO(String categories, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.categories = categories;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getCategories() {
        return categories;
    }

    public void setCategories(String categories) {
        this.categories = categories;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
