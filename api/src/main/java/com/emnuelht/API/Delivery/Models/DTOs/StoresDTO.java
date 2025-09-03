package com.emnuelht.API.Delivery.Models.DTOs;

import java.time.LocalDateTime;

public class StoresDTO {
    private String id;
    private String name;
    private String description;
    private String message;
    private String urlLogo;
    private String phone;
    private String address;
    private String hoursOperation;
    private float deliveryFee;
    private String layout;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public StoresDTO(String name, String description, String message, String urlLogo, String phone, String address, String hoursOperation, float deliveryFee, String layout, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.name = name;
        this.description = description;
        this.message = message;
        this.urlLogo = urlLogo;
        this.phone = phone;
        this.address = address;
        this.hoursOperation = hoursOperation;
        this.deliveryFee = deliveryFee;
        this.layout = layout;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public StoresDTO(String id, String name, String description, String message, String urlLogo, String phone, String address, String hoursOperation, float deliveryFee, String layout, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.message = message;
        this.urlLogo = urlLogo;
        this.phone = phone;
        this.address = address;
        this.hoursOperation = hoursOperation;
        this.deliveryFee = deliveryFee;
        this.layout = layout;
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

    public float getDeliveryFee() {
        return deliveryFee;
    }

    public void setDeliveryFee(float deliveryFee) {
        this.deliveryFee = deliveryFee;
    }

    public String getLayout() {
        return layout;
    }

    public void setLayout(String layout) {
        this.layout = layout;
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
