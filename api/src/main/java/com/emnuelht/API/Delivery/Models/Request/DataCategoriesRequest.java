package com.emnuelht.API.Delivery.Models.Request;

import jakarta.validation.constraints.NotNull;

public class DataCategoriesRequest {
    @NotNull(message = "Campo Obrigatório!")
    private String categories;

    public String getCategories() {
        return categories;
    }

    public void setCategories(String categories) {
        this.categories = categories;
    }
}
