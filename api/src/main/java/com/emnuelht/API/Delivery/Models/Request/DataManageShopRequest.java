package com.emnuelht.API.Delivery.Models.Request;

import com.emnuelht.API.Delivery.Annotation.UniqueNameStore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@UniqueNameStore
public class DataManageShopRequest {

    @NotBlank(message = "Nome é obrigatório!")
    private String name;

    @NotBlank(message = "Descrição é Obrigatório")
    private String description;

    private String message;
    private String urlLogo;

    @NotBlank(message = "Telefone é Obrigatório")
    private String phone;

    @NotBlank(message = "Endereço é Obrigatório")
    private String address;

    @NotBlank(message = "Horário de Funcionamento é Obrigatório")
    private String hoursOperation;

    @NotNull(message = "Taxa é Obrigatório")
    private Float deliveryFee;

    private String layout;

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

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getUrlLogo() {
        return urlLogo;
    }

    public void setUrlLogo(String urlLogo) {
        this.urlLogo = urlLogo;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getHoursOperation() {
        return hoursOperation;
    }

    public void setHoursOperation(String hoursOperation) {
        this.hoursOperation = hoursOperation;
    }

    public Float getDeliveryFee() {
        return deliveryFee;
    }

    public void setDeliveryFee(Float deliveryFee) {
        this.deliveryFee = deliveryFee;
    }

    public String getLayout() {
        return layout;
    }

    public void setLayout(String layout) {
        this.layout = layout;
    }
}
