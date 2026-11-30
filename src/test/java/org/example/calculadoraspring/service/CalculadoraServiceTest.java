package org.example.calculadoraspring.service;

import org.example.calculadoraspring.dto.CalcularRequest;
import org.example.calculadoraspring.dto.CalcularResponse;
import org.example.calculadoraspring.exception.DivisaoPorZeroException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculadoraServiceTest {

    private final CalculadoraService service = new CalculadoraService();

    private CalcularRequest request(Double valor1, Double valor2, Integer opt) {
        CalcularRequest request = new CalcularRequest();
        request.setValor1(valor1);
        request.setValor2(valor2);
        request.setOpt(opt);
        return request;
    }

    @Test
    void validarValores() {
        CalcularResponse response = service.calcular(request(10.0, 5.0, 0));

        assertEquals("VALIDAR", response.getOperacao());
        assertEquals(10.0, response.getValor1(), 0.0);
        assertEquals(5.0, response.getValor2(), 0.0);
        assertNull(response.getResultado());
        assertTrue(response.getMensagem().contains("válidos"));
        assertTrue(response.getMensagem().contains("valor1 = 10"));
        assertTrue(response.getMensagem().contains("valor2 = 5"));
    }

    @Test
    void soma() {
        CalcularResponse response = service.calcular(request(10.0, 5.0, 1));

        assertEquals("SOMA", response.getOperacao());
        assertEquals(15.0, response.getResultado(), 0.0);
        assertEquals("Resultado da soma: 10 + 5 = 15.", response.getMensagem());
    }

    @Test
    void subtracao() {
        CalcularResponse response = service.calcular(request(10.0, 5.0, 2));

        assertEquals("SUBTRACAO", response.getOperacao());
        assertEquals(5.0, response.getResultado(), 0.0);
        assertEquals("Resultado da subtração: 10 - 5 = 5.", response.getMensagem());
    }

    @Test
    void multiplicacao() {
        CalcularResponse response = service.calcular(request(10.0, 5.0, 3));

        assertEquals("MULTIPLICACAO", response.getOperacao());
        assertEquals(50.0, response.getResultado(), 0.0);
        assertEquals("Resultado da multiplicação: 10 * 5 = 50.", response.getMensagem());
    }

    @Test
    void divisao() {
        CalcularResponse response = service.calcular(request(10.0, 4.0, 4));

        assertEquals("DIVISAO", response.getOperacao());
        assertEquals(2.5, response.getResultado(), 0.0);
        assertEquals("Resultado da divisão: 10 / 4 = 2.5.", response.getMensagem());
    }

    @Test
    void divisaoPorZeroLancaExcecao() {
        assertThrows(DivisaoPorZeroException.class, () -> service.calcular(request(10.0, 0.0, 4)));
    }

    @Test
    void operacaoInvalidaLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> service.calcular(request(10.0, 5.0, 9)));
    }

    @Test
    void somaComOverflowResultaInfinito() {
        CalcularResponse response = service.calcular(request(Double.MAX_VALUE, Double.MAX_VALUE, 1));

        assertEquals(Double.POSITIVE_INFINITY, response.getResultado());
        assertTrue(response.getMensagem().contains("Infinity"));
    }

    @Test
    void somaComTresValores() {
        CalcularRequest request = request(1.0, 2.0, 1);
        request.setValor3(3.0);

        CalcularResponse response = service.calcular(request);

        assertEquals(6.0, response.getResultado(), 0.0);
        assertEquals("Resultado da soma: 1 + 2 + 3 = 6.", response.getMensagem());
    }

    @Test
    void divisaoComValor3ZeroLancaExcecao() {
        CalcularRequest request = request(10.0, 2.0, 4);
        request.setValor3(0.0);

        assertThrows(DivisaoPorZeroException.class, () -> service.calcular(request));
    }

    @Test
    void somaResultadoNaN() {
        CalcularResponse response =
                service.calcular(request(Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY, 1));

        assertTrue(Double.isNaN(response.getResultado()));
        assertTrue(response.getMensagem().contains("NaN"));
    }
}
