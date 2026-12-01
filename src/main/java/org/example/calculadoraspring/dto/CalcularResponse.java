package org.example.calculadoraspring.dto;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class CalcularResponse {

    private final String operacao;
    private final BigDecimal valor1;
    private final BigDecimal valor2;
    private final BigDecimal valor3;
    private final BigDecimal resultado;
    private final String mensagem;

    public CalcularResponse(String operacao, BigDecimal valor1, BigDecimal valor2, BigDecimal valor3, BigDecimal resultado, String mensagem) {
        this.operacao = operacao;
        this.valor1 = valor1;
        this.valor2 = valor2;
        this.valor3 = valor3;
        this.resultado = resultado;
        this.mensagem = mensagem;
    }

}
