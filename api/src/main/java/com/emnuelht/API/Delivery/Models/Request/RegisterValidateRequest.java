package com.emnuelht.API.Delivery.Models.Request;

import com.emnuelht.API.Delivery.Annotation.UniqueEmail;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterValidateRequest {
    @NotBlank(message = "Nome é obrigatório!")
    private String firstName;

    @NotBlank(message = "Sobrenome é obrigatório!")
    private String lastName;

    @UniqueEmail
    @Email(message = "Email inválido!")
    @NotBlank(message = "Email é obrigatório!")
    private String email;

    @Size(min = 6, message = "Senha deve ter pelo menos 6 caracteres")
    private String password;

    @NotBlank(message = "CPF é obrigatório!")
    private String cpf;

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
