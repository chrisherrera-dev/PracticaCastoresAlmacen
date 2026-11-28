package com.practica.castorespractica.repository;

import com.practica.castorespractica.model.Usuario;
import com.practica.castorespractica.repository.persistence.UsuarioJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UsuarioRepository {

    private final UsuarioJpaRepository jpaRepository;

    public UsuarioRepository(UsuarioJpaRepository jpaRepository){

        this.jpaRepository = jpaRepository;
    }

    public Usuario obtenerPorId(Integer idUsuario){

        return jpaRepository.getReferenceById(idUsuario);
    }

    public Optional<Usuario> obtenerUsuarioPorCorreo(String correo){

        return jpaRepository.findByCorreo(correo);
    }

}
