package com.joaco_orbit.registro_login.modelos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginUsuario {
    @NotBlank (message = "el nombre de usuario no puede estar vacio")
    private String nombreUsuario;
    @NotBlank(message = "La contraseña no puede estar vacia")
    private String password;

    public LoginUsuario(){}

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String email) {
        this.nombreUsuario = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
}
