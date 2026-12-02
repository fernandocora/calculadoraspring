package org.example.calculadoraspring.enums;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.function.BinaryOperator;

/**
 * Operações suportadas pela calculadora.
 * <p>
 * O código numérico mantém compatibilidade com o campo {@code opt} do request.
 */
public enum Operacao {

    VALIDAR(0, "validação", null, null),
    SOMA(1, "soma", "+", BigDecimal::add),
    SUBTRACAO(2, "subtração", "-", BigDecimal::subtract),
    MULTIPLICACAO(3, "multiplicação", "*", BigDecimal::multiply),
    DIVISAO(4, "divisão", "/", (a, b) -> a.divide(b, MathContext.DECIMAL128)),
    POTENCIACAO(5, "potência", "^", (a, b) -> a.pow(b.intValueExact())),
    RAIZ(6, "raiz", "√", (a, b) -> BigDecimal.valueOf(Math.pow(a.doubleValue(), 1.0 / b.doubleValue())));

    private final int codigo;
    private final String descricao;
    private final String simbolo;
    private final BinaryOperator<BigDecimal> operador;

    Operacao(int codigo, String descricao, String simbolo, BinaryOperator<BigDecimal> operador) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.simbolo = simbolo;
        this.operador = operador;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getSimbolo() {
        return simbolo;
    }

    /**
     * Executa a operação aritmética. Não deve ser chamada para {@link #VALIDAR}.
     */
    public BigDecimal aplicar(BigDecimal a, BigDecimal b) {
        return operador.apply(a, b);
    }

    /**
     * Converte o código numérico do request na operação correspondente.
     *
     * @throws IllegalArgumentException se o código for nulo ou não mapear nenhuma operação
     */
    public static Operacao fromCodigo(Integer codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("Operação não pode ser nula.");
        }
        for (Operacao operacao : values()) {
            if (operacao.codigo == codigo) {
                return operacao;
            }
        }
        throw new IllegalArgumentException("Operação inválida: " + codigo);
    }
}
