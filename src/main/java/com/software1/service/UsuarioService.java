package com.software1.service;

import com.software1.dto.response.UsuarioResponse;
import com.software1.model.Usuario;
import com.software1.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;


    // Metodo publico (USER) que poderá ser usado para buscar perfis de outros usuarios
    public UsuarioResponse buscarPorId(Long id){

        var usuario = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));

        return new UsuarioResponse(usuario);
    }

    // SOMENTE ADMIN pode listar
    @PreAuthorize("hasRole('ADMIN')")
    public List<UsuarioResponse> listarTodos(){
        return repository.findAll().stream()
                .map(UsuarioResponse::new)
                .toList();

    }
    // SOMENTE ADMIN pode excluir
    @PreAuthorize("hasRole('ADMIN')")
    public void excluirUsuario(Long id){
        repository.deleteById(id);
    }

}
