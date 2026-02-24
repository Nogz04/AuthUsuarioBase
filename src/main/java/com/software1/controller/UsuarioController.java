package com.software1.controller;

import com.software1.dto.response.UsuarioResponse;
import com.software1.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios") // Todas as rotas aqui começarão com /usuarios
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    // Rota: GET /usuarios/{id}
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> buscarPorId(@PathVariable Long id) {
        var response = usuarioService.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    // Rota: GET /usuarios
    // A proteção @PreAuthorize na Service impedirá que USER acesse aqui
    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listarTodos() {
        var lista = usuarioService.listarTodos();
        return ResponseEntity.ok(lista);
    }

    // Rota: DELETE /usuarios/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        usuarioService.excluirUsuario(id);
        // Retornamos 204 No Content porque o recurso foi deletado com sucesso
        return ResponseEntity.noContent().build();
    }
}