package org.example.calculadoraspring.service;

import org.example.calculadoraspring.dto.CalcularRequest;
import org.example.calculadoraspring.dto.CalcularResponse;
import org.example.calculadoraspring.enums.Operacao;
import org.example.calculadoraspring.exception.DivisaoPorZeroException;
import org.springframework.stereotype.Service;

@Service
public class CalculadoraService {

    public CalcularResponse calcular(CalcularRequest request) {

        Operacao operacao = Operacao.fromCodigo(request.getOpt());
        Double valor1 = request.getValor1();
        Double valor2 = request.getValor2();
        Double valor3 = request.getValor3();

        if (operacao == Operacao.VALIDAR) {
            return criarResponseValidacao(operacao, valor1, valor2);
        }
        if (operacao == Operacao.DIVISAO && valor2 == 0.0) {
            throw new DivisaoPorZeroException();
        }
        if (operacao == Operacao.DIVISAO && valor3 != null && valor3 == 0.0) {
            throw new DivisaoPorZeroException();
        }

        Double resultado = operacao.aplicar(valor1, valor2);

        if (valor3 != null) {
            resultado = operacao.aplicar(resultado, valor3);
        }

        resultado = arredondar(resultado, request.getDecimais());

        return criarResponseResultado(operacao, valor1, valor2, valor3, resultado);
    }

    private CalcularResponse criarResponseValidacao(Operacao operacao, Double valor1, Double valor2) {
        String mensagem = String.format("Valores válidos: valor1 = %s, valor2 = %s.", formatar(valor1), formatar(valor2));
        return new CalcularResponse(operacao.name(), valor1, valor2, null, mensagem);
    }

    private CalcularResponse criarResponseResultado(Operacao operacao, Double valor1, Double valor2,
                                                    Double valor3, Double resultado) {
        String expressao = formatar(valor1) + " " + operacao.getSimbolo() + " " + formatar(valor2);
        if (valor3 != null) {
            expressao += " " + operacao.getSimbolo() + " " + formatar(valor3);
        }

        String mensagem = String.format(
                "Resultado da %s: %s = %s.",
                operacao.getDescricao(),
                expressao,
                formatar(resultado)
        );
        return new CalcularResponse(operacao.name(), valor1, valor2, resultado, mensagem);
    }

    private String formatar(Double valor) {
        if (valor.isInfinite() || valor.isNaN()) {
            return valor.toString();
        }
        if (valor == Math.floor(valor)) {
            return String.valueOf(valor.longValue());
        }
        return valor.toString();
    }
}
