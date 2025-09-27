package com.joaco_orbit.registro_login.repositorios;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.joaco_orbit.registro_login.modelos.Usuario;

@Repository
public interface RepositorioUsuarios extends CrudRepository<Usuario, Long> {
    Usuario findByNombreUsuario (String nombreUsuario);
}
