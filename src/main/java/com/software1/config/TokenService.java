package com.software1.config;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.software1.model.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    @Value("${api.security.token.secret}") //Puxando a senha do properties e trazendo para a variavel secret
    private String secret;

    public String gerarToken(Usuario usuario) {
        try {
            // Define o algoritmo de criptografia (HMAC256) usando sua chave secreta
            Algorithm algoritmo = Algorithm.HMAC256(secret);

            return JWT.create()
                    // Identifica qual aplicação gerou o token (ajuda na validação)
                    .withIssuer("software1-api")

                    // Define o "dono" do token, no seu caso, o email do usuário
                    .withSubject(usuario.getEmail())

                    // Adiciona uma informação personalizada (Claim). Aqui guardamos a ROLE
                    // para o frontend saber se o usuário é ADMIN ou USER sem descriptografar nada
                    .withClaim("role", usuario.getRole().name())

                    // Define até quando o token será válido (chamando o método abaixo)
                    .withExpiresAt(dataExpiracao())

                    // Assina o token com o algoritmo e a chave, gerando a String final
                    .sign(algoritmo);

        } catch (JWTCreationException exception) {
            // Caso ocorra um erro na geração (ex: erro no algoritmo), lança uma exceção
            throw new RuntimeException("Erro ao gerar token jwt", exception);
        }
    }

    public String validarToken(String token) {
        try {
            // Define o mesmo algoritmo e chave secreta usados na geração
            Algorithm algoritmo = Algorithm.HMAC256(secret);

            return JWT.require(algoritmo)
                    // Verifica se o emissor é o mesmo que definimos ("software1-api")
                    .withIssuer("software1-api")
                    // Constrói o validador
                    .build()
                    // Decodifica o token e verifica a assinatura e a expiração
                    .verify(token)
                    // Se estiver tudo OK, retorna o email (Subject) que estava dentro do token
                    .getSubject();

        } catch (JWTVerificationException exception) {
            // Se o token estiver expirado, alterado ou for inválido, retorna uma String vazia
            // Isso fará com que o Spring Security negue o acesso
            return "";
        }
    }

    private Instant dataExpiracao() {
        // Pega o horário atual da máquina, soma 2 horas de validade
        // Converte para Instant usando o fuso horário de Brasília (-03:00)
        // Isso garante que o token expire exatamente 2 horas após o login
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }

}
