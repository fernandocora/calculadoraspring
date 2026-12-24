package org.example.calculadoraspring.service;

import org.example.calculadoraspring.dto.CalcularRequest;
import org.example.calculadoraspring.dto.CalcularResponse;
import org.example.calculadoraspring.exception.DivisaoPorZeroException;
import org.example.calculadoraspring.exception.Valor3Exception;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculadoraServiceTest {

    private final CalculadoraService service = new CalculadoraService();

    private CalcularRequest request(String valor1, String valor2, Integer opt) {
        CalcularRequest request = new CalcularRequest();
        request.setValor1(new BigDecimal(valor1));
        request.setValor2(new BigDecimal(valor2));
        request.setOpt(opt);
        return request;
    }

    @Test
    void validarValores() {
        CalcularResponse response = service.calcular(request("10", "5", 0));

        assertEquals("VALIDAR", response.getOperacao());
        assertEquals(new BigDecimal("10"), response.getValor1());
        assertEquals(new BigDecimal("5"), response.getValor2());
        assertNull(response.getResultado());
        assertTrue(response.getMensagem().contains("válidos"));
        assertTrue(response.getMensagem().contains("valor1 = 10"));
        assertTrue(response.getMensagem().contains("valor2 = 5"));
    }

    @Test
    void soma() {
        CalcularResponse response = service.calcular(request("10", "5", 1));

        assertEquals("SOMA", response.getOperacao());
        assertEquals(new BigDecimal("15"), response.getResultado());
        assertEquals("Resultado da soma: 10 + 5 = 15.", response.getMensagem());
    }

    @Test
    void subtracao() {
        CalcularResponse response = service.calcular(request("10", "5", 2));

        assertEquals("SUBTRACAO", response.getOperacao());
        assertEquals(new BigDecimal("5"), response.getResultado());
        assertEquals("Resultado da subtração: 10 - 5 = 5.", response.getMensagem());
    }

    @Test
    void multiplicacao() {
        CalcularResponse response = service.calcular(request("10", "5", 3));

        assertEquals("MULTIPLICACAO", response.getOperacao());
        assertEquals(new BigDecimal("50"), response.getResultado());
        assertEquals("Resultado da multiplicação: 10 * 5 = 50.", response.getMensagem());
    }

    @Test
    void divisao() {
        CalcularResponse response = service.calcular(request("10", "4", 4));

        assertEquals("DIVISAO", response.getOperacao());
        assertEquals(new BigDecimal("2.5"), response.getResultado());
        assertEquals("Resultado da divisão: 10 / 4 = 2.5.", response.getMensagem());
    }

    @Test
    void divisaoPorZeroLancaExcecao() {
        assertThrows(DivisaoPorZeroException.class, () -> service.calcular(request("10", "0", 4)));
    }

    @Test
    void operacaoInvalidaLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> service.calcular(request("10", "5", 9)));
    }

    @Test
    void somaComTresValores() {
        CalcularRequest request = request("1", "2", 1);
        request.setValor3(new BigDecimal("3"));

        CalcularResponse response = service.calcular(request);

        assertEquals(new BigDecimal("6"), response.getResultado());
        assertEquals("Resultado da soma: 1 + 2 + 3 = 6.", response.getMensagem());
    }

    @Test
    void subtracaoComTresValores() {
        CalcularRequest request = request("10", "3", 2);
        request.setValor3(new BigDecimal("2"));

        CalcularResponse response = service.calcular(request);

        assertEquals(new BigDecimal("5"), response.getResultado());
        assertEquals("Resultado da subtração: 10 - 3 - 2 = 5.", response.getMensagem());
    }

    @Test
    void divisaoComTresValores() {
        CalcularRequest request = request("100", "5", 4);
        request.setValor3(new BigDecimal("2"));

        CalcularResponse response = service.calcular(request);

        assertEquals(new BigDecimal("10"), response.getResultado());
        assertEquals("Resultado da divisão: 100 / 5 / 2 = 10.", response.getMensagem());
    }

    @Test
    void divisaoComValor3ZeroLancaExcecao() {
        CalcularRequest request = request("10", "2", 4);
        request.setValor3(new BigDecimal("0"));

        assertThrows(DivisaoPorZeroException.class, () -> service.calcular(request));
    }

    @Test
    void potenciacao() {
        CalcularResponse response = service.calcular(request("2", "10", 5));

        assertEquals("POTENCIACAO", response.getOperacao());
        assertEquals(new BigDecimal("1024"), response.getResultado());
        assertEquals("Resultado da potência: 2 ^ 10 = 1024.", response.getMensagem());
    }

    @Test
    void potenciacaoComValor3LancaExcecao() {
        CalcularRequest request = request("2", "3", 5);
        request.setValor3(new BigDecimal("2"));

        assertThrows(Valor3Exception.class, () -> service.calcular(request));
    }

    @Test
    void raiz() {
        CalcularResponse response = service.calcular(request("16", "2", 6));

        assertEquals("RAIZ", response.getOperacao());
        assertEquals(0, new BigDecimal("4").compareTo(response.getResultado()));
        assertEquals("Resultado da raiz: 16 √ 2 = 4.", response.getMensagem());
    }

    @Test
    void raizCubica() {
        CalcularResponse response = service.calcular(request("27", "3", 6));

        assertEquals(0, new BigDecimal("3").compareTo(response.getResultado()));
        assertEquals("Resultado da raiz: 27 √ 3 = 3.", response.getMensagem());
    }

    @Test
    void raizComValor3LancaExcecao() {
        CalcularRequest request = request("16", "2", 6);
        request.setValor3(new BigDecimal("2"));

        assertThrows(Valor3Exception.class, () -> service.calcular(request));
    }
}