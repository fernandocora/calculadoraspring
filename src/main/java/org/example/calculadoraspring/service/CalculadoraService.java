package org.example.calculadoraspring.service;

import org.example.calculadoraspring.dto.CalcularRequest;
import org.example.calculadoraspring.dto.CalcularResponse;
import org.example.calculadoraspring.enums.Operacao;
import org.example.calculadoraspring.exception.DivisaoPorZeroException;
import org.example.calculadoraspring.exception.Valor3Exception;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class CalculadoraService {

    public CalcularResponse calcular(CalcularRequest request) {

        Operacao operacao = Operacao.fromCodigo(request.getOpt());
        BigDecimal valor1 = request.getValor1();
        BigDecimal valor2 = request.getValor2();
        BigDecimal valor3 = request.getValor3();

        if ((operacao == Operacao.POTENCIACAO || operacao == Operacao.RAIZ) && valor3 != null) {
            throw new Valor3Exception("O terceiro valor não pode ser informado em operações de potência ou raiz");
        }

        if (operacao == Operacao.VALIDAR) {
            return criarResponseValidacao(operacao, valor1, valor2, valor3);
        }
        if (operacao == Operacao.DIVISAO && valor2.signum() == 0) {
            throw new DivisaoPorZeroException();
        }
        if (operacao == Operacao.DIVISAO && valor3 != null && valor3.signum() == 0) {
            throw new DivisaoPorZeroException();
        }

        BigDecimal resultado = operacao.aplicar(valor1, valor2);

        if (valor3 != null) {
            resultado = operacao.aplicar(resultado, valor3);
        }

        resultado = arredondar(resultado, request.getDecimais());

        return criarResponseResultado(operacao, valor1, valor2, valor3, resultado);
    }

    private CalcularResponse criarResponseValidacao(Operacao operacao, BigDecimal valor1, BigDecimal valor2, BigDecimal valor3) {
        String mensagem = String.format("Valores válidos: valor1 = %s, valor2 = %s.", formatar(valor1), formatar(valor2));
        return new CalcularResponse(operacao.name(), valor1, valor2, valor3, null, mensagem);
    }

    private CalcularResponse criarResponseResultado(Operacao operacao, BigDecimal valor1, BigDecimal valor2,
                                                    BigDecimal valor3, BigDecimal resultado) {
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
        return new CalcularResponse(operacao.name(), valor1, valor2, valor3, resultado, mensagem);
    }

    private String formatar(BigDecimal valor) {
        return valor.stripTrailingZeros().toPlainString();
    }

    private BigDecimal arredondar(BigDecimal resultado, Integer decimais) {
        if (decimais == null) {
            return resultado;
        }
        return resultado.setScale(decimais, RoundingMode.HALF_UP);
    }
}