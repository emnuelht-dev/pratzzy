package com.emnuelht.API.Delivery.Models.Response;

import com.emnuelht.API.Delivery.Models.DTOs.StoreCategoriesDTO;
import com.emnuelht.API.Delivery.Models.DTOs.StoreMenuDTO;

import java.util.List;

public class ProductsResponse {
    private boolean success;
    private List<StoreMenuDTO> menus;
    private StoreCategoriesDTO categories;

    public ProductsResponse(boolean success, List<StoreMenuDTO> menus, StoreCategoriesDTO categories) {
        this.success = success;
        this.menus = menus;
        this.categories = categories;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public List<StoreMenuDTO> getMenus() {
        return menus;
    }

    public void setMenus(List<StoreMenuDTO> menus) {
        this.menus = menus;
    }

    public StoreCategoriesDTO getCategories() {
        return categories;
    }

    public void setCategories(StoreCategoriesDTO categories) {
        this.categories = categories;
    }
}
