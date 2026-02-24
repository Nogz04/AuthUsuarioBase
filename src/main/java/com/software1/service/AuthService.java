package com.software1.service;

import com.software1.config.TokenService;
import com.software1.dto.request.LoginRequest;
import com.software1.dto.request.UsuarioRequest;
import com.software1.dto.response.LoginResponse;
import com.software1.dto.response.UsuarioResponse;
import com.software1.model.Role;
import com.software1.model.Usuario;
import com.software1.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public UsuarioResponse registrar(UsuarioRequest data){

        // VERIFICANDO SE JÁ EXISTE UM USUÁRIO COM O EMAIL INFORMADO NO CADASTRO
        if (repository.findByEmail(data.email()).isPresent()){
            throw new RuntimeException("Este e-mail já está em uso.");
        }

        // CRIANDO O USUÁRIO
        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(data.nome());
        novoUsuario.setEmail(data.email());

        // criptografando a senha antes de salvar
        String senhaCriptografada = passwordEncoder.encode(data.senha());
        novoUsuario.setSenha(senhaCriptografada);

        // Regra de negócio: cadastro via tela é sempre USER
        novoUsuario.setRole(Role.ROLE_USER);

        repository.save(novoUsuario);

        return new UsuarioResponse(novoUsuario);


    }


    // METODO DE LOGIN (Gera o token e identifica a Role)
    public LoginResponse login (LoginRequest data){

        var usuario = repository.findByEmail(data.email())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!passwordEncoder.matches(data.senha(), usuario.getSenha())){
            throw new RuntimeException("Senha incorreta.");
        }

        // SE PASSAR POR TODAS ESSAS VERIFICAÇÕES, SIGNIFICA QUE EMAIL E SENHA ESTÃO CORRETOS

        // GERA O JWT CONTENDO O EMAIL E A ROLE
        String token = tokenService.gerarToken(usuario);

        // RETORNA O TOKEN E A ROLE PARA O FRONTEND SABER ONDE REDIRECIONAR

        return new LoginResponse(token, usuario.getEmail(), usuario.getRole().name());


    }
}
