package com.emnuelht.API.Delivery.Models.Response;

import com.emnuelht.API.Delivery.Models.DTOs.UserDTO;

public class RegisterResponse {
    private String accessToken;
    private String refreshToken;
    private UserDTO userDTO;

    public RegisterResponse(String accessToken, String refreshToken, UserDTO userDTO) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.userDTO = userDTO;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public UserDTO getUserDTO() {
        return userDTO;
    }

    public void setUserDTO(UserDTO userDTO) {
        this.userDTO = userDTO;
    }
}
