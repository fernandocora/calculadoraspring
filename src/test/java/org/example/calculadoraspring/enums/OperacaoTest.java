package org.example.calculadoraspring.enums;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OperacaoTest {

    @Test
    void fromCodigoMapeiaTodasAsOperacoes() {
        assertEquals(Operacao.VALIDAR, Operacao.fromCodigo(0));
        assertEquals(Operacao.SOMA, Operacao.fromCodigo(1));
        assertEquals(Operacao.SUBTRACAO, Operacao.fromCodigo(2));
        assertEquals(Operacao.MULTIPLICACAO, Operacao.fromCodigo(3));
        assertEquals(Operacao.DIVISAO, Operacao.fromCodigo(4));
    }

    @Test
    void fromCodigoNuloLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> Operacao.fromCodigo(null));
    }

    @Test
    void fromCodigoInvalidoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> Operacao.fromCodigo(9));
        assertThrows(IllegalArgumentException.class, () -> Operacao.fromCodigo(-1));
    }

    @Test
    void aplicarCalculaOperacoesAritmeticas() {
        assertEquals(new BigDecimal("15"), Operacao.SOMA.aplicar(new BigDecimal("10"), new BigDecimal("5")));
        assertEquals(new BigDecimal("5"), Operacao.SUBTRACAO.aplicar(new BigDecimal("10"), new BigDecimal("5")));
        assertEquals(new BigDecimal("50"), Operacao.MULTIPLICACAO.aplicar(new BigDecimal("10"), new BigDecimal("5")));
        assertEquals(new BigDecimal("2.5"), Operacao.DIVISAO.aplicar(new BigDecimal("10"), new BigDecimal("4")));
    }

    @Test
    void descricaoESimbolo() {
        assertEquals("soma", Operacao.SOMA.getDescricao());
        assertEquals("+", Operacao.SOMA.getSimbolo());
        assertEquals("subtração", Operacao.SUBTRACAO.getDescricao());
        assertEquals("-", Operacao.SUBTRACAO.getSimbolo());
        assertEquals("multiplicação", Operacao.MULTIPLICACAO.getDescricao());
        assertEquals("*", Operacao.MULTIPLICACAO.getSimbolo());
        assertEquals("divisão", Operacao.DIVISAO.getDescricao());
        assertEquals("/", Operacao.DIVISAO.getSimbolo());
    }
}
