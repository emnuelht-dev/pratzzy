package com.emnuelht.API.Delivery.Models.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ShopMenuRequest {
    private String id;

    @NotBlank(message = "O nome é obrigatório!")
    private String name;

    @NotBlank(message = "A descrição é obrigatória!")
    private String description;

    @NotNull(message = "O valor é obrigatório!")
    private Float amount;

    @NotBlank(message = "A categoria é obrigatória!")
    private String category;

    private String urlOrder;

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

    public Float getAmount() {
        return amount;
    }

    public void setAmount(Float amount) {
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
}
