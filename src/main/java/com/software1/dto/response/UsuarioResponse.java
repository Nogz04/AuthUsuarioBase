package com.software1.dto.response;

import com.software1.model.Role;
import com.software1.model.Usuario;

import java.time.LocalDateTime;

public record UsuarioResponse(Long id, String nome, String email, Role role, LocalDateTime dataCriacao) {

    public UsuarioResponse(Usuario usuario) {
        this(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getRole(),
                usuario.getDataCriacao()
        );
    }

}