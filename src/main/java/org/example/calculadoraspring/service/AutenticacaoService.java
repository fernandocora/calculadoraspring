package org.example.calculadoraspring.service;

import org.example.calculadoraspring.dto.AutenticarRequest;
import org.example.calculadoraspring.dto.AutenticarResponse;
import org.example.calculadoraspring.security.JwtUtil;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class AutenticacaoService {

    private final JwtUtil jwtUtil;

    public AutenticacaoService(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    public AutenticarResponse autenticar(AutenticarRequest request) {
        boolean lembrar = "Sim".equals(request.getLembrar());

        String token = jwtUtil.generateToken(request.getUsuario(), request.getSenha(), lembrar);

        long minutos = jwtUtil.getExpiracaoMinutos();
        if (lembrar) {
            minutos = 24 * 60;
        }

        String expiraEm = Instant.now()
                .plus(minutos, ChronoUnit.MINUTES)
                .toString();

        return new AutenticarResponse(token, "Bearer", expiraEm);
    }
}
