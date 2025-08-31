package com.emnuelht.API.Delivery.Models.Response;

public class StoreMenuResponse {
    private boolean success;
    private String message;
    private String method;

    public StoreMenuResponse(boolean success, String message, String method) {
        this.success = success;
        this.message = message;
        this.method = method;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }
}
