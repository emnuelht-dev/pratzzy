package com.emnuelht.API.Delivery.Models.Request;

import java.math.BigDecimal;

public class CardPaymentRequest {
    private BigDecimal transactionAmount;
    private String token;
    private String description;
    private int installments;
    private String paymentMethodId;
    private String email;
    private String firstName;
    private String lastName;
    private String type;
    private String number;

    public CardPaymentRequest(BigDecimal transactionAmount, String token, String description, int installments, String paymentMethodId, String email, String firstName, String lastName, String type, String number) {
        this.transactionAmount = transactionAmount;
        this.token = token;
        this.description = description;
        this.installments = installments;
        this.paymentMethodId = paymentMethodId;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.type = type;
        this.number = number;
    }

    public BigDecimal getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(BigDecimal transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getInstallments() {
        return installments;
    }

    public void setInstallments(int installments) {
        this.installments = installments;
    }

    public String getPaymentMethodId() {
        return paymentMethodId;
    }

    public void setPaymentMethodId(String paymentMethodId) {
        this.paymentMethodId = paymentMethodId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}
