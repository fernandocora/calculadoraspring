package org.example.calculadoraspring.service;

import org.example.calculadoraspring.dto.CalcularLetrasRequest;
import org.example.calculadoraspring.dto.CalcularLetrasResponse;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class CalculadoraLetrasService {
    public CalcularLetrasResponse calcular(CalcularLetrasRequest calcularLetrasRequest) {
        StringBuilder numeros = new StringBuilder();

        if ("Sim".equals(calcularLetrasRequest.getCifra())) {
            for (char letra : calcularLetrasRequest.getPalavra().trim().toUpperCase(Locale.ROOT).toCharArray()) {
                int posicao = letra - 'A';
                posicao = (posicao + 3) % 26;
                numeros.append(posicao + 1);
            }
        } else {
            for (char letra : calcularLetrasRequest.getPalavra().trim().toUpperCase(Locale.ROOT).toCharArray()) {
                numeros.append(letra - 'A' + 1);
            }
        }

        return new CalcularLetrasResponse(Long.parseLong(numeros.toString()));
    }
}
