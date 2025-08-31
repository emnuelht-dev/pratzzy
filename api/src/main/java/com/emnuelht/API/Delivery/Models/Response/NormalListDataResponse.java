package com.emnuelht.API.Delivery.Models.Response;

import java.util.List;

public class NormalListDataResponse {
    private boolean success;
    private String message;
    private List<Object> datas;

    public NormalListDataResponse(boolean success, String message, List<Object> datas) {
        this.success = success;
        this.message = message;
        this.datas = datas;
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

    public List<Object> getDatas() {
        return datas;
    }

    public void setDatas(List<Object> datas) {
        this.datas = datas;
    }
}
