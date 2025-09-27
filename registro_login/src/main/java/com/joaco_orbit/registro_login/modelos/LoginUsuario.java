package com.joaco_orbit.registro_login.modelos;

import jakarta.validation.constraints.Email;

public class LoginUsuario {
    @Email (message = "Introduce un email válido")
    private String email;
    private String password;

    public LoginUsuario(){}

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
    
}
