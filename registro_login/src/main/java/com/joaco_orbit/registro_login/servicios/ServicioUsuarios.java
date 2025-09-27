package com.joaco_orbit.registro_login.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.joaco_orbit.registro_login.repositorios.RepositorioUsuarios;
import com.joaco_orbit.registro_login.modelos.Usuario;

@Service
public class ServicioUsuarios {
    @Autowired
    private final RepositorioUsuarios repositorioUsuarios;

    public ServicioUsuarios(RepositorioUsuarios repositorioUsuarios){
        this.repositorioUsuarios = repositorioUsuarios;
    }

    public Usuario obtenerUnoPorId(Long id){
        return this.repositorioUsuarios.findById(id).orElse(null);
    }

    public void guardarUsuario(Usuario usuario){
        this.repositorioUsuarios.save(usuario);
    }
}
