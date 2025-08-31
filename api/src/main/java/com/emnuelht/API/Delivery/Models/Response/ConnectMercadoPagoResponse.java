package com.emnuelht.API.Delivery.Models.Response;

public class ConnectMercadoPagoResponse {
    private String authUrl;

    public ConnectMercadoPagoResponse(String authUrl) {
        this.authUrl = authUrl;
    }

    public String getAuthUrl() {
        return authUrl;
    }

    public void setAuthUrl(String authUrl) {
        this.authUrl = authUrl;
    }
}
