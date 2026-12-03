package org.example.calculadoraspring.service;

import org.example.calculadoraspring.dto.CalcularLetrasRequest;
import org.example.calculadoraspring.dto.CalcularLetrasResponse;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class CalculadoraLetrasService {
    public CalcularLetrasResponse calcular(CalcularLetrasRequest calcularLetrasRequest) {
        StringBuilder numeros = new StringBuilder();

        for (char letra : calcularLetrasRequest.getPalavra().trim().toUpperCase(Locale.ROOT).toCharArray()) {
            numeros.append(letra - 'A' + 1);
        }

        return new CalcularLetrasResponse(Long.parseLong(numeros.toString()));
    }
}
