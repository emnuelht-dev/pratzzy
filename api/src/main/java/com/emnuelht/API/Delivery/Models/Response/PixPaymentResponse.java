package com.emnuelht.API.Delivery.Models.Response;

public class PixPaymentResponse {
    private Long id;
    private String status;
    private String qr_code;
    private String qr_code_base64;

    public PixPaymentResponse(Long id, String status, String qr_code, String qr_code_base64) {
        this.id = id;
        this.status = status;
        this.qr_code = qr_code;
        this.qr_code_base64 = qr_code_base64;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getQr_code() {
        return qr_code;
    }

    public void setQr_code(String qr_code) {
        this.qr_code = qr_code;
    }

    public String getQr_code_base64() {
        return qr_code_base64;
    }

    public void setQr_code_base64(String qr_code_base64) {
        this.qr_code_base64 = qr_code_base64;
    }
}
