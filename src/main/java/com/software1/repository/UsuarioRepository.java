package com.software1.repository;

import com.software1.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository <Usuario, Long> {

    // O Spring criará um: SELECT * FROM usuarios WHERE email = ?
    Optional<Usuario> findByEmail(String email);

}
