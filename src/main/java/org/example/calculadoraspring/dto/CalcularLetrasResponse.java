package org.example.calculadoraspring.dto;

import lombok.Getter;

@Getter
public class CalcularLetrasResponse {
    private final long resultado;

    public CalcularLetrasResponse(long resultado) {
        this.resultado = resultado;
    }
}
